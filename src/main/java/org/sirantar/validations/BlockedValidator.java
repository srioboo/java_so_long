package org.sirantar.validations;

import org.sirantar.maps.GameMap;
import org.sirantar.maps.MapUtils;

/** Reachability and blocked-player checks corresponding to so_validate_blocked.c. */
public final class BlockedValidator {
    private BlockedValidator() { }

    /**
     * Floods from the player and, as in the C version, fails if any ocean, fish or exit tile
     * is left unreached: every free tile of the map must be reachable.
     * {@code reachable} must be a copy of the map: the fill overwrites it.
     */
    public static boolean isExitRouteBlocked(GameMap map, char[][] reachable) {
        MapUtils.fill(reachable, reachable[map.getPlayerY()][map.getPlayerX()], map.getPlayerX(), map.getPlayerY());
        for (char[] row : reachable) for (char tile : row) {
            if (tile == '0' || tile == 'C' || tile == 'E') return true;
        }
        return false;
    }

    public static boolean isPlayerBlocked(GameMap map, int y, int x) {
        return map.getTile(x, y - 1) == '1' && map.getTile(x, y + 1) == '1'
                && map.getTile(x - 1, y) == '1' && map.getTile(x + 1, y) == '1';
    }
}
