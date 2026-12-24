package org.sirantar.validations;

import org.sirantar.maps.GameMap;

import java.util.List;

/** Map structure/content checks corresponding to so_validate_maps.c. */
public final class MapValidator {
    public static final String ALLOWED = "10EPC";

    private MapValidator() { }

    public static boolean isValidMapShape(List<String> rows) {
        if (rows == null || rows.isEmpty()) return false;
        int width = rows.getFirst().length();
        return width > 0 && rows.stream().allMatch(row -> row.length() == width);
    }

    public static boolean isValidMapBorders(GameMap map) {
        int width = map.getWidth(), height = map.getHeight();
        if (width < 3 || height < 3) return false;
        for (int x = 0; x < width; x++) {
            if (map.getTile(x, 0) != '1' || map.getTile(x, height - 1) != '1') return false;
        }
        for (int y = 1; y < height - 1; y++) {
            if (map.getTile(0, y) != '1' || map.getTile(width - 1, y) != '1') return false;
        }
        return true;
    }

    public static boolean isValidData(GameMap map) {
        if (map.getPlayerX() <= 0 || map.getPlayerY() <= 0) {
            throw new IllegalArgumentException("No player found");
        }
        if (map.getPlayerCount() != 1) throw new IllegalArgumentException("More than one player is not allowed");
        if (map.getFishCount() == 0) throw new IllegalArgumentException("No fish found");
        if (map.getExitCount() != 1) throw new IllegalArgumentException("No exit or more than one exit");
        if (map.getWrongTileCount() > 0) throw new IllegalArgumentException("Items not allowed found in the map");
        if (BlockedValidator.isPlayerBlocked(map, map.getPlayerY(), map.getPlayerX())) {
            throw new IllegalArgumentException("PLAYER BLOCKED!!");
        }
        if (BlockedValidator.isExitRouteBlocked(map, map.copyTiles())) {
            throw new IllegalArgumentException("Exit route not found or game not playable");
        }
        return true;
    }

    public static boolean isValidExtension(String fileName) {
        return fileName != null && fileName.endsWith(".ber") && fileName.length() > 4;
    }
}
