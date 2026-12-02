package app;

import acm.program.GraphicsProgram;
import config.GameConstants;
import controller.GameEngine;
import storage.HighScoreStorage;
import storage.InMemoryScoreStorage;
import view.BreakoutCanvas;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BreakoutApp extends GraphicsProgram {
    public static final int APPLICATION_WIDTH = GameConstants.w;
    public static final int APPLICATION_HEIGHT = GameConstants.h;
    private GameEngine engine;
    public static void main(String[] args) {
        new BreakoutApp().start(args);
    }
    @Override
    public void init() {
        setTitle("Breakout");
        getGCanvas().setPreferredSize(new Dimension(GameConstants.w, GameConstants.h));
    }
    @Override
    public void run() {
        SwingUtilities.invokeLater(() -> {
            try {
                HighScoreStorage store = new InMemoryScoreStorage();
                BreakoutCanvas view = new BreakoutCanvas(getGCanvas());
                engine = new GameEngine(view, store);
                addKeyListeners(engine);
                getGCanvas().setFocusable(true);
                getGCanvas().addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        getGCanvas().requestFocusInWindow();
                    }
                });
                getGCanvas().requestFocusInWindow();
                engine.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}