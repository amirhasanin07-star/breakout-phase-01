package app;

import acm.program.GraphicsProgram;
import config.GameConstants;
import controller.GameEngine;
import view.BreakoutCanvas;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
@SuppressWarnings("removal")
public class BreakoutApp extends GraphicsProgram {
    public static final int APPLICATION_WIDTH = GameConstants.w;
    public static final int APPLICATION_HEIGHT = GameConstants.h;
    private GameEngine engine;
    public static void main(String[] args) {
        new BreakoutApp().start(args);
    }
    @Override
    public void init() {
        setTitle("Breakout — Phase 1");
        getGCanvas().setPreferredSize(new Dimension(GameConstants.w, GameConstants.h));
    }
    @Override
    public void run() {
        SwingUtilities.invokeLater(() -> {
            try {
                BreakoutCanvas view = new BreakoutCanvas(getGCanvas());
                engine = new GameEngine(view);

                addKeyListeners(engine);
                getGCanvas().setFocusable(true);
                getGCanvas().requestFocusInWindow();
                engine.start();
            } catch (Exception ex) {
                System.err.println("Failed to initialize Breakout: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }
}
