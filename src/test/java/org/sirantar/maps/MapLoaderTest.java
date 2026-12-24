package org.sirantar.maps;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Validation of every map in maps/, with the same messages as the C version. */
class MapLoaderTest {
    private static final Path MAPS = Path.of("maps");
    private final MapLoader loader = new MapLoader();

    @ParameterizedTest
    @ValueSource(strings = {
            "map.ber", "map0.ber", "map1.ber", "map2.ber", "map-test.ber", "map.is_correct.ber",
            "maze.ber", "islands.ber", "ocean-big.ber",
            // The exit can be crossed while fish remain: it only ends the game once all are eaten.
            "fish-next-to-player.ber", "fish-behind-exit.ber"
    })
    void loadsValidMaps(String file) throws IOException {
        GameMap map = loader.getMap(MAPS.resolve(file));
        assertEquals(1, map.getPlayerCount());
        assertEquals(1, map.getExitCount());
        assertTrue(map.getFishCount() > 0);
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
            error-border-1.ber              | Map is not surrounded by walls
            error-border-2.ber              | Map is not surrounded by walls
            error-border-3.ber              | Map is not surrounded by walls
            error-border-4.ber              | Map is not surrounded by walls
            error-cant-exit.ber             | Exit route not found or game not playable
            error-exit-blocked-1.ber        | Exit route not found or game not playable
            error-fish-blocked-1.ber        | Exit route not found or game not playable
            error-fish-blocked-2.ber        | Exit route not found or game not playable
            error-fish-unreachable.ber      | Exit route not found or game not playable
            error-ocean-unreachable.ber     | Exit route not found or game not playable
            error-no-exit.ber               | No exit or more than one exit
            error-no-fish.ber               | No fish found
            error-no-player.ber             | No player found
            error-only-walls.ber            | No player found
            error-no-rectangle.ber          | Map is not a rectangle or do not end in empty line
            error-player-blocked.ber        | PLAYER BLOCKED!!
            error-too-empty.ber             | Map is null, too short or too narrow
            error-too-narrow.ber            | Map is null, too short or too narrow
            error-too-short.ber             | Map is null, too short or too narrow
            error-two-players.ber           | More than one player is not allowed
            error-two-players-same-row.ber  | More than one player is not allowed
            error-wrong-char-1.ber          | Items not allowed found in the map
            error-wrong-char-2.ber          | Items not allowed found in the map
            map.ber.wrong                   | Map extension not valid
            map.ger                         | Map extension not valid
            """)
    void rejectsInvalidMaps(String file, String message) {
        var error = assertThrows(IllegalArgumentException.class, () -> loader.getMap(MAPS.resolve(file)));
        assertEquals(message, error.getMessage());
    }

    @Test
    void everyMapFileIsCovered() throws IOException {
        try (Stream<Path> files = Files.list(MAPS)) {
            assertEquals(36, files.count(), "a map was added or removed: update this test");
        }
    }

    @Test
    void rejectsMissingFile(@TempDir Path dir) {
        var error = assertThrows(IllegalArgumentException.class, () -> loader.getMap(dir.resolve("missing.ber")));
        assertEquals("Map path not valid", error.getMessage());
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', textBlock = """
            no final newline   | '1111111\\n1P000C1\\n1111101\\n1E000C1\\n1111111'
            blank line at end  | '111\\n1P1\\n1C1\\n1E1\\n111\\n\\n'
            ragged rows        | '11111\\n1PCE1\\n1111\\n'
            """)
    void rejectsBadShape(String name, String content, @TempDir Path dir) throws IOException {
        Path file = Files.writeString(dir.resolve("shape.ber"), content.translateEscapes());
        var error = assertThrows(IllegalArgumentException.class, () -> loader.getMap(file), name);
        assertEquals("Map is not a rectangle or do not end in empty line", error.getMessage());
    }

    @Test
    void readsPlayerPositionAndTiles() throws IOException {
        GameMap map = loader.getMap(MAPS.resolve("map2.ber"));
        assertEquals(5, map.getWidth());
        assertEquals(5, map.getHeight());
        assertEquals(1, map.getPlayerX());
        assertEquals(3, map.getPlayerY());
        assertEquals('C', map.getTile(3, 1));
    }
}
