package org.sirantar.maps;

import java.nio.file.Path;
import java.util.Objects;

/** Mutable game-map model corresponding to the C t_map structure. */
public final class GameMap {
    private final char[][] tiles;
    private final Path path;
    private final int playerX;
    private final int playerY;
    private final int exits;
    private final int fish;
    private final int ocean;
    private final int wrongTiles;
    private boolean playerBlocked;

    public GameMap(char[][] tiles, Path path, int playerX, int playerY,
                   int exits, int fish, int ocean, int wrongTiles) {
        this.tiles = Objects.requireNonNull(tiles, "tiles");
        this.path = path;
        this.playerX = playerX;
        this.playerY = playerY;
        this.exits = exits;
        this.fish = fish;
        this.ocean = ocean;
        this.wrongTiles = wrongTiles;
    }

    public char[][] getTiles() { return tiles; }
    public Path getPath() { return path; }
    public int getWidth() { return tiles.length == 0 ? 0 : tiles[0].length; }
    public int getHeight() { return tiles.length; }
    public int getPlayerX() { return playerX; }
    public int getPlayerY() { return playerY; }
    public int getExitCount() { return count('E'); }
    public int getFishCount() { return count('C'); }
    public int getOceanCount() { return count('0'); }
    public int getPlayerCount() { return count('P'); }
    public int getWrongTileCount() { return wrongTiles; }
    public boolean isPlayerBlocked() { return playerBlocked; }
    public void setPlayerBlocked(boolean playerBlocked) { this.playerBlocked = playerBlocked; }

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
