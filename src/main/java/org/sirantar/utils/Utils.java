package org.sirantar.utils;

import org.sirantar.logic.GameData;

import javax.swing.JComponent;
import javax.swing.KeyStroke;
import java.awt.event.ActionEvent;

/** Console, keyboard and character utilities corresponding to so_utils.c. */
public final class Utils {
    private Utils() { }

    public static void printMap(char[][] mapLines) {
        for (char[] row : mapLines) System.out.println(row);
    }

    public static void error(String message) {
        System.err.println("Error");
        System.err.println(message == null ? "Unknown error" : message);
        System.exit(1);
    }

    public static boolean isCharAllowed(char value) { return "10EPC".indexOf(value) >= 0; }

    public static void showMoves(int type, GameData data) {
        if (type == 0 || type == 2) System.out.println("move: " + data.getMoves());
    }

    public static void processMoves(GameData data, String key, Runnable afterMove, Runnable close) {
        int dx = 0, dy = 0;
        switch (key) {
            case "D", "RIGHT" -> dx = 1;
            case "A", "LEFT" -> dx = -1;
            case "W", "UP" -> dy = -1;
            case "S", "DOWN" -> dy = 1;
            case "ESCAPE" -> { close.run(); return; }
            default -> { return; }
        }
        if (data.getPlayer().movePlayer(data, dx, dy)) {
            showMoves(0, data);
            afterMove.run();
        }
    }

    public static void bindMovement(JComponent component, GameData data,
                                    Runnable afterMove, Runnable close) {
        bind(component, data, afterMove, close, "RIGHT", "D");
        bind(component, data, afterMove, close, "LEFT", "A");
        bind(component, data, afterMove, close, "UP", "W");
        bind(component, data, afterMove, close, "DOWN", "S");
        bind(component, data, afterMove, close, "ESCAPE");
    }

    private static void bind(JComponent component, GameData data, Runnable afterMove,
                             Runnable close, String... keys) {
        for (String key : keys) {
            String actionName = "move-" + key;
            component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                    .put(KeyStroke.getKeyStroke(key), actionName);
            component.getActionMap().put(actionName, new javax.swing.AbstractAction() {
                @Override public void actionPerformed(ActionEvent event) {
                    processMoves(data, key, afterMove, close);
                }
            });
        }
    }
}
