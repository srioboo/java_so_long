package org.sirantar.graphics;

import org.sirantar.logic.AssetManager;
import org.sirantar.logic.GameData;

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

    public int drawFish(Graphics2D graphics, AssetManager assets) {
        if (collected) return 0;
        return GameObjects.drawImage(graphics, assets, AssetManager.FISH, x, y);
    }

    public static void deleteFishInstance(GameData data, int x, int y) {
        if (data.getMap().getTile(x, y) == 'C') data.getMap().setTile(x, y, '0');
    }
}