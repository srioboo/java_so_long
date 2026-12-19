package org.sirantar.graphics;

import org.sirantar.logic.GameData;

import java.awt.Color;
import java.awt.Graphics2D;

/** Full-map rendering and layering corresponding to so_scene.c. */
public final class SceneRenderer {
    public int drawScene(GameData gameData, Graphics2D graphics) {
        var map = gameData.getMap();
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                char type = map.getTile(x, y);
                GameObjects.drawOcean(graphics, type, x, y);
                GameObjects.drawWall(graphics, type, x, y);
                GameObjects.drawExit(graphics, type, x, y);
                if (type == 'C') new Fish(x, y).drawFish(graphics, GameObjects.TILE_SIZE);
            }
        }
        gameData.getPlayer().drawPlayer(graphics);
        graphics.setColor(Color.WHITE);
        graphics.drawString("Moves: " + gameData.getMoves(), 10, 18);
        if (gameData.isWon()) graphics.drawString("YOU WIN!", 10, 40);
        return 0;
    }
}
