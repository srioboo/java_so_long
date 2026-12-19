package org.sirantar.logic;

import org.sirantar.graphics.Player;
import org.sirantar.maps.GameMap;

import java.util.Objects;

/** Runtime game state corresponding to the C t_game_data structure. */
public final class GameData {
    private final GameMap map;
    private final Player player;
    private int moves;
    private boolean redraw;
    private boolean gameRunning = true;
    private boolean won;

    public GameData(GameMap map) {
        this.map = Objects.requireNonNull(map, "map");
        this.player = new Player(map.getPlayerX(), map.getPlayerY());
        map.setTile(map.getPlayerX(), map.getPlayerY(), '0');
    }

    public GameMap getMap() { return map; }
    public Player getPlayer() { return player; }
    public int getMoves() { return moves; }
    public void incrementMoves() { moves++; }
    public boolean isRedraw() { return redraw; }
    public void setRedraw(boolean redraw) { this.redraw = redraw; }
    public boolean isGameRunning() { return gameRunning; }
    public void setGameRunning(boolean gameRunning) { this.gameRunning = gameRunning; }
    public boolean isWon() { return won; }
    public void setWon(boolean won) { this.won = won; }
}
