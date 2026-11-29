package controller;

import config.GameConstants;
import model.Paddle;
import view.BreakoutCanvas;
import javax.swing.Timer;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Objects;

public class GameEngine implements KeyListener {
    private final BreakoutCanvas view;
    private final Paddle pad;
    private final Timer timer;

    public GameEngine(BreakoutCanvas view) {
        this.view = Objects.requireNonNull(view, "BreakoutCanvas must not be null.");
        this.pad = new Paddle();
        this.view.initializeScene();
        this.timer = new Timer(GameConstants.delay, e -> tick());
    }
    public void start() {
        renderCurrentState();
        if (!timer.isRunning()) {
            timer.start();
        }
    }
    public void stop() {
        if (timer.isRunning()) {
            timer.stop();
        }
    }
    private void tick() {
        renderCurrentState();
    }
    private void renderCurrentState() {
        view.render(pad);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> pad.moveLeft();
            case KeyEvent.VK_RIGHT -> pad.moveRight();
            default -> {
            }
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }
}