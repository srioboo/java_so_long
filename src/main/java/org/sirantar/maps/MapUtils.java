package org.sirantar.maps;

import java.util.ArrayDeque;
import java.util.Queue;

/** Map counting/copy/flood-fill helpers corresponding to so_map_utils.c. */
public final class MapUtils {
    private MapUtils() { }

    public record DataCount(int players, int exits, int fish, int ocean, int wrong) { }

    public static char[][] duplicateMap(GameMap map) { return map.copyTiles(); }

    public static DataCount dataCount(char[][] content) {
        int players = 0, exits = 0, fish = 0, ocean = 0, wrong = 0;
        for (char[] row : content) for (char tile : row) {
            switch (tile) {
                case 'P' -> players++;
                case 'E' -> exits++;
                case 'C' -> fish++;
                case '0' -> ocean++;
                case '1' -> { }
                default -> wrong++;
            }
        }
        return new DataCount(players, exits, fish, ocean, wrong);
    }

    /** Floods every traversable tile from the given coordinate, marking it X. */
    public static void fill(char[][] tiles, char target, int startX, int startY) {
        if (tiles.length == 0 || startY < 0 || startY >= tiles.length
                || startX < 0 || startX >= tiles[startY].length) return;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startX, startY});
        while (!queue.isEmpty()) {
            int[] point = queue.remove();
            int x = point[0], y = point[1];
            if (y < 0 || y >= tiles.length || x < 0 || x >= tiles[y].length) continue;
            char tile = tiles[y][x];
            if (tile == 'X' || (tile != target && tile != '0' && tile != 'C' && tile != 'E' && tile != 'P')) continue;
            tiles[y][x] = 'X';
            queue.add(new int[]{x - 1, y});
            queue.add(new int[]{x + 1, y});
            queue.add(new int[]{x, y - 1});
            queue.add(new int[]{x, y + 1});
        }
    }
}
