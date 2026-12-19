package org.sirantar.graphics;

import org.sirantar.logic.GameData;

import java.awt.Color;
import java.awt.Graphics2D;

/** Player state, drawing and movement corresponding to so_player.c. */
public class Player {
    private int x;
    private int y;

    public Player(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public void drawPlayer(Graphics2D graphics) {
        int size = GameObjects.TILE_SIZE;
        graphics.setColor(new Color(235, 244, 250));
        graphics.fillOval(x * size + size / 5, y * size + size / 5,
                size * 3 / 5, size * 3 / 5);
        graphics.setColor(new Color(35, 75, 120));
        graphics.fillOval(x * size + size / 2, y * size + size / 3,
                Math.max(3, size / 12), Math.max(3, size / 12));
    }

    public boolean movePlayer(GameData data, int stepsX, int stepsY) {
        if (!data.isGameRunning()) return false;
        int nextX = x + stepsX, nextY = y + stepsY;
        if (!data.getMap().isInside(nextX, nextY)
                || data.getMap().getTile(nextX, nextY) == '1') return false;

        char destination = data.getMap().getTile(nextX, nextY);
        x = nextX;
        y = nextY;
        if (destination == 'C') {
            Fish.deleteFishInstance(data, nextX, nextY);
            data.setRedraw(true);
        }
        data.incrementMoves();
        if (destination == 'E' && data.getMap().getFishCount() == 0) {
            data.setWon(true);
            data.setGameRunning(false);
        }
        return true;
    }
}