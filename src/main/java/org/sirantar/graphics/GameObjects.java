package org.sirantar.graphics;

import org.sirantar.logic.AssetManager;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

/** Tile drawing helpers corresponding to so_objects.c. */
public final class GameObjects {
    public static final int TILE_SIZE = 64;
    private GameObjects() { }

    public static int drawWall(Graphics2D g, AssetManager assets, char type, int x, int y) {
        return type == '1' ? drawImage(g, assets, AssetManager.WALL, x, y) : 0;
    }

    /** Ocean is the background of free tiles, fish and the player, as in the C version. */
    public static int drawOcean(Graphics2D g, AssetManager assets, char type, int x, int y) {
        return "0CPX".indexOf(type) >= 0 ? drawImage(g, assets, AssetManager.OCEAN, x, y) : 0;
    }

    public static int drawExit(Graphics2D g, AssetManager assets, char type, int x, int y) {
        return type == 'E' ? drawImage(g, assets, AssetManager.EXIT, x, y) : 0;
    }

    static int drawImage(Graphics2D g, AssetManager assets, String texture, int x, int y) {
        BufferedImage image;
        try {
            image = assets.getImage(texture);
        } catch (IOException exception) {
            throw new IllegalStateException(exception.getMessage(), exception);
        }
        g.drawImage(image, x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
        return 1;
    }
}
