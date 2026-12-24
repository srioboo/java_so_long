package org.sirantar.maps;

import org.sirantar.validations.MapValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/** Loads and performs initial map checks corresponding to so_map.c. */
public final class MapLoader {
    public GameMap getMap(Path mapPath) throws IOException {
        if (mapPath == null || !MapValidator.isValidExtension(mapPath.toString())) {
            throw new IllegalArgumentException("Map extension not valid");
        }
        if (!Files.isRegularFile(mapPath) || !Files.isReadable(mapPath)) {
            throw new IllegalArgumentException("Map path not valid");
        }
        String content = Files.readString(mapPath);
        List<String> rows = splitLines(content);
        if (rows.size() < 3 || rows.getFirst().length() < 3) {
            throw new IllegalArgumentException("Map is null, too short or too narrow");
        }
        // Like get_next_line in C, every row (the last one too) must end with '\n'.
        if (!content.endsWith("\n") || !MapValidator.isValidMapShape(rows)) {
            throw new IllegalArgumentException("Map is not a rectangle or do not end in empty line");
        }

        char[][] tiles = new char[rows.size()][];
        int playerX = -1, playerY = -1;
        for (int y = 0; y < rows.size(); y++) {
            tiles[y] = rows.get(y).toCharArray();
            for (int x = 0; x < tiles[y].length; x++) {
                if (tiles[y][x] == 'P') { playerX = x; playerY = y; }
            }
        }
        MapUtils.DataCount count = MapUtils.dataCount(tiles);
        GameMap map = new GameMap(tiles, mapPath, playerX, playerY,
                count.exits(), count.fish(), count.ocean(), count.wrong());
        if (!MapValidator.isValidMapBorders(map)) {
            throw new IllegalArgumentException("Map is not surrounded by walls");
        }
        MapValidator.isValidData(map);
        return map;
    }

    /** Compatibility helper for callers that already have a filename. */
    public GameMap getMap(String mapPath) throws IOException { return getMap(Path.of(mapPath)); }

    /** Splits like get_next_line: a trailing '\n' does not start a new row. */
    private static List<String> splitLines(String content) {
        if (content.isEmpty()) return List.of();
        String body = content.endsWith("\n") ? content.substring(0, content.length() - 1) : content;
        return Arrays.asList(body.split("\n", -1));
    }
}
