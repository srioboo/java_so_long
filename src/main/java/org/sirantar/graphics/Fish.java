package org.sirantar.graphics;

import org.sirantar.logic.GameData;

import java.awt.Color;
import java.awt.Graphics2D;

/** Rendering and collection behavior for map fish (so_fish.c). */
public class Fish {
    private final int x;
    private final int y;
    private boolean collected;

    public Fish(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isCollected() { return collected; }
    public void deleteFish() { collected = true; }

    public int drawFish(Graphics2D graphics, int tileSize) {
        if (collected) return 0;
        graphics.setColor(new Color(255, 190, 45));
        graphics.fillOval(x * tileSize + tileSize / 4, y * tileSize + tileSize / 4,
                tileSize / 2, tileSize / 2);
        graphics.setColor(Color.BLACK);
        graphics.fillOval(x * tileSize + tileSize / 2, y * tileSize + tileSize / 3,
                Math.max(2, tileSize / 10), Math.max(2, tileSize / 10));
        return 1;
    }

    public static void deleteFishInstance(GameData data, int x, int y) {
        if (data.getMap().getTile(x, y) == 'C') data.getMap().setTile(x, y, '0');
    }
}