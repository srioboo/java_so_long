package org.sirantar.graphics;

import org.junit.jupiter.api.Test;
import org.sirantar.logic.GameData;
import org.sirantar.maps.GameMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Movement, fish collection and winning, as in so_player.c. */
class PlayerTest {
    //  11111
    //  1PCE1
    //  11111
    private static GameData game() {
        char[][] tiles = {"11111".toCharArray(), "1PCE1".toCharArray(), "11111".toCharArray()};
        return new GameData(new GameMap(tiles, 1, 1));
    }

    @Test
    void wallsBlockMovementAndDoNotCountAsMoves() {
        GameData data = game();
        assertFalse(data.getPlayer().movePlayer(data, 0, -1));
        assertFalse(data.getPlayer().movePlayer(data, -1, 0));
        assertEquals(0, data.getMoves());
        assertEquals(1, data.getPlayer().getX());
    }

    @Test
    void eatsFishAndWinsOnExit() {
        GameData data = game();
        assertTrue(data.getPlayer().movePlayer(data, 1, 0));
        assertEquals(0, data.getMap().getFishCount());
        assertEquals('0', data.getMap().getTile(2, 1));
        assertTrue(data.getPlayer().movePlayer(data, 1, 0));
        assertTrue(data.isWon());
        assertFalse(data.isGameRunning());
        assertEquals(2, data.getMoves());
    }

    @Test
    void exitDoesNotWinWhileFishRemain() {
        char[][] tiles = {"111111".toCharArray(), "1PEC01".toCharArray(), "111111".toCharArray()};
        GameData data = new GameData(new GameMap(tiles, 1, 1));
        assertTrue(data.getPlayer().movePlayer(data, 1, 0));
        assertFalse(data.isWon());
        assertTrue(data.isGameRunning());
    }

    @Test
    void noMovesAfterTheGameEnds() {
        GameData data = game();
        data.getPlayer().movePlayer(data, 1, 0);
        data.getPlayer().movePlayer(data, 1, 0);
        assertFalse(data.getPlayer().movePlayer(data, -1, 0));
        assertEquals(2, data.getMoves());
    }
}
