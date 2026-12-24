package org.sirantar.graphics;

import org.junit.jupiter.api.Test;
import org.sirantar.logic.AssetManager;
import org.sirantar.logic.GameData;
import org.sirantar.maps.GameMap;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Draws a scene off screen and checks each tile shows its textures, layered as in so_scene.c. */
class SceneRendererTest {
    private static final int TILE = GameObjects.TILE_SIZE;

    @Test
    void drawsEachTileWithItsTextures() throws IOException {
        AssetManager assets = new AssetManager().getObjectsImages();
        //  11111
        //  1PC01
        //  1E001
        //  11111
        char[][] tiles = {"11111".toCharArray(), "1PC01".toCharArray(), "1E001".toCharArray(), "11111".toCharArray()};
        GameData data = new GameData(new GameMap(tiles, 1, 1));
        BufferedImage frame = new BufferedImage(5 * TILE, 4 * TILE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = frame.createGraphics();
        new SceneRenderer(assets).drawScene(data, graphics);
        graphics.dispose();

        assertTile(frame, 4, 3, assets.getImage(AssetManager.WALL));
        assertTile(frame, 3, 1, assets.getImage(AssetManager.OCEAN));
        assertTile(frame, 1, 2, assets.getImage(AssetManager.EXIT));
        assertTile(frame, 2, 1, assets.getImage(AssetManager.OCEAN), assets.getImage(AssetManager.FISH));
        assertTile(frame, 1, 1, assets.getImage(AssetManager.OCEAN), assets.getImage(AssetManager.PLAYER));
    }

    /** Compares a tile with the given layers drawn in the same order on an empty tile. */
    private static void assertTile(BufferedImage frame, int tx, int ty, BufferedImage... layers) {
        BufferedImage expected = new BufferedImage(TILE, TILE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = expected.createGraphics();
        for (BufferedImage layer : layers) graphics.drawImage(layer, 0, 0, TILE, TILE, null);
        graphics.dispose();
        for (int y = 0; y < TILE; y++) for (int x = 0; x < TILE; x++) {
            assertEquals(expected.getRGB(x, y), frame.getRGB(tx * TILE + x, ty * TILE + y),
                    "tile " + tx + "," + ty + " pixel " + x + "," + y);
        }
    }
}
