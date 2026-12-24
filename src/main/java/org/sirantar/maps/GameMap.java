package org.sirantar.maps;

import java.util.Objects;

/** Mutable game-map model corresponding to the C t_map structure. */
public final class GameMap {
    /** Characters allowed in a map, as in is_char_allowed (so_utils.c). */
    public static final String ALLOWED = "10EPC";

    private final char[][] tiles;
    private final int playerX;
    private final int playerY;

    public GameMap(char[][] tiles, int playerX, int playerY) {
        this.tiles = Objects.requireNonNull(tiles, "tiles");
        this.playerX = playerX;
        this.playerY = playerY;
    }

    public char[][] getTiles() { return tiles; }
    public int getWidth() { return tiles.length == 0 ? 0 : tiles[0].length; }
    public int getHeight() { return tiles.length; }
    public int getPlayerX() { return playerX; }
    public int getPlayerY() { return playerY; }
    public int getExitCount() { return count('E'); }
    public int getFishCount() { return count('C'); }
    public int getPlayerCount() { return count('P'); }

    public int getWrongTileCount() {
        int result = 0;
        for (char[] row : tiles) for (char tile : row) if (ALLOWED.indexOf(tile) < 0) result++;
        return result;
    }

    public boolean isInside(int x, int y) {
        return y >= 0 && y < tiles.length && x >= 0 && x < tiles[y].length;
    }

    public char getTile(int x, int y) {
        if (!isInside(x, y)) throw new IndexOutOfBoundsException("Tile outside map: " + x + "," + y);
        return tiles[y][x];
    }

    public void setTile(int x, int y, char value) {
        if (!isInside(x, y)) throw new IndexOutOfBoundsException("Tile outside map: " + x + "," + y);
        tiles[y][x] = value;
    }

    public char[][] copyTiles() {
        char[][] copy = new char[tiles.length][];
        for (int y = 0; y < tiles.length; y++) copy[y] = tiles[y].clone();
        return copy;
    }

    private int count(char target) {
        int result = 0;
        for (char[] row : tiles) for (char tile : row) if (tile == target) result++;
        return result;
    }
}
