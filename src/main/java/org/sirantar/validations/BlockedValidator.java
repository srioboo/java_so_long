package org.sirantar.validations;

import org.sirantar.maps.GameMap;
import org.sirantar.maps.MapUtils;

/** Reachability and blocked-player checks corresponding to so_validate_blocked.c. */
public final class BlockedValidator {
    private BlockedValidator() { }

    public static boolean isExitRouteBlocked(GameMap map, char[][] mapContent) {
        char[][] reachable = copy(mapContent);
        MapUtils.fill(reachable, reachable[map.getPlayerY()][map.getPlayerX()], map.getPlayerX(), map.getPlayerY());
        for (char[] row : reachable) for (char tile : row) {
            if (tile == 'C' || tile == 'E') return true;
        }
        return false;
    }

    public static boolean isPlayerBlocked(GameMap map, int y, int x) {
        boolean blocked = map.getTile(x, y - 1) == '1' && map.getTile(x, y + 1) == '1'
                && map.getTile(x - 1, y) == '1' && map.getTile(x + 1, y) == '1';
        map.setPlayerBlocked(blocked);
        return blocked;
    }

    private static char[][] copy(char[][] source) {
        char[][] result = new char[source.length][];
        for (int i = 0; i < source.length; i++) result[i] = source[i].clone();
        return result;
    }
}
