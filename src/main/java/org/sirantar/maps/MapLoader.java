package org.sirantar.maps;

import org.sirantar.validations.MapValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Loads and performs initial map checks corresponding to so_map.c. */
public final class MapLoader {
    public GameMap getMap(Path mapPath) throws IOException {
        if (mapPath == null || !MapValidator.isValidExtension(mapPath.toString())) {
            throw new IllegalArgumentException("Map extension not valid");
        }
        List<String> rows = Files.readAllLines(mapPath);
        if (rows.size() < 3 || rows.getFirst().length() < 3) {
            throw new IllegalArgumentException("Map is null, too short or too narrow");
        }
        if (!MapValidator.isValidMapShape(rows)) throw new IllegalArgumentException("Map is not a rectangle");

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
        if (count.players() != 1) throw new IllegalArgumentException("Exactly one player is required");
        MapValidator.isValidData(map);
        return map;
    }

    /** Compatibility helper for callers that already have a filename. */
    public GameMap getMap(String mapPath) throws IOException { return getMap(Path.of(mapPath)); }
}
