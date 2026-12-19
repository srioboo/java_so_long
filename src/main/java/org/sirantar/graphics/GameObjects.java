package org.sirantar.graphics;

import java.awt.Color;
import java.awt.Graphics2D;

/** Tile drawing helpers corresponding to so_objects.c. */
public final class GameObjects {
    public static final int TILE_SIZE = 64;
    private GameObjects() { }

    public static int drawWall(Graphics2D g, char type, int x, int y) {
        return type == '1' ? drawTile(g, x, y, new Color(46, 61, 79), "#") : 0;
    }

    public static int drawOcean(Graphics2D g, char type, int x, int y) {
        return "0CP".indexOf(type) >= 0
                ? drawTile(g, x, y, new Color(32, 139, 173), "~") : 0;
    }

    public static int drawExit(Graphics2D g, char type, int x, int y) {
        return type == 'E' ? drawTile(g, x, y, new Color(116, 87, 155), "E") : 0;
    }

    private static int drawTile(Graphics2D g, int x, int y, Color color, String label) {
        int px = x * TILE_SIZE, py = y * TILE_SIZE;
        g.setColor(color);
        g.fillRect(px, py, TILE_SIZE, TILE_SIZE);
        g.setColor(new Color(255, 255, 255, 70));
        g.drawRect(px, py, TILE_SIZE - 1, TILE_SIZE - 1);
        g.setColor(Color.WHITE);
        g.setFont(g.getFont().deriveFont(20f));
        g.drawString(label, px + TILE_SIZE / 2 - 7, py + TILE_SIZE / 2 + 7);
        return 1;
    }
}

