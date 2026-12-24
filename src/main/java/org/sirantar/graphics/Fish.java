package org.sirantar.graphics;

import org.sirantar.logic.AssetManager;
import org.sirantar.logic.GameData;

import java.awt.Graphics2D;

/** Rendering and collection behavior for map fish (so_fish.c). */
public final class Fish {
    private Fish() { }

    public static int drawFish(Graphics2D graphics, AssetManager assets, int x, int y) {
        return GameObjects.drawImage(graphics, assets, AssetManager.FISH, x, y);
    }

    public static void deleteFishInstance(GameData data, int x, int y) {
        if (data.getMap().getTile(x, y) == 'C') data.getMap().setTile(x, y, '0');
    }
}
