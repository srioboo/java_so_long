package org.sirantar.logic;

import org.sirantar.graphics.GameObjects;
import org.sirantar.graphics.SceneRenderer;
import org.sirantar.maps.GameMap;
import org.sirantar.utils.Utils;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.Objects;

/** Window lifecycle, input setup and shutdown corresponding to so_manage_game.c and so_long.c. */
public final class GameSession {
    private final GameData data;
    private final AssetManager assets;
    private final SceneRenderer renderer;
    private JFrame window;
    private JPanel canvas;

    private GameSession(GameMap map, AssetManager assets) {
        data = new GameData(map);
        this.assets = assets;
        renderer = new SceneRenderer(assets);
    }

    public static void launch(GameMap map) {
        Objects.requireNonNull(map, "map");
        if (java.awt.GraphicsEnvironment.isHeadless()) {
            Utils.printMap(map.getTiles());
            return;
        }
        AssetManager assets;
        try {
            assets = new AssetManager().getObjectsImages();
        } catch (IOException exception) {
            Utils.error(exception.getMessage());
            return;
        }
        SwingUtilities.invokeLater(() -> new GameSession(map, assets).createWindow());
    }

    private void createWindow() {
        int tile = GameObjects.TILE_SIZE;
        window = new JFrame("So long");
        canvas = new JPanel() {
            @Override protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                renderer.drawScene(data, (Graphics2D) graphics);
            }
        };
        canvas.setPreferredSize(new Dimension(data.getMap().getWidth() * tile,
                data.getMap().getHeight() * tile));
        canvas.setFocusable(true);
        Utils.bindMovement(canvas, data, () -> {
            if (!data.isGameRunning()) closeGame(data.isWon());
            canvas.repaint();
        }, () -> closeGame(false));
        window.setContentPane(canvas);
        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent event) { closeGame(false); }
        });
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        canvas.requestFocusInWindow();
    }

    public void closeGame(boolean won) {
        data.setGameRunning(false);
        if (window != null) window.dispose();
        assets.close();
        System.out.println(won ? "YOU WIN!!!" : "You didn't complete the game, hope see you later!");
    }

    public static void closeMap(GameMap map, String message) {
        if (message != null) Utils.error(message);
    }

    public static void freeMapLines(char[][] lines) { /* Garbage-collected in Java. */ }
}
