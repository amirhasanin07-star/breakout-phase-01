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
    private boolean left;
    private boolean right;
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
        updatePaddleMovement();
        renderCurrentState();
    }
    private void updatePaddleMovement() {
        if (left && !right) {
            pad.moveLeft();
        } else if (right && !left) {
            pad.moveRight();
        }
    }
    private void renderCurrentState() {
        view.render(pad);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> left = true;
            case KeyEvent.VK_RIGHT -> right = true;
            default -> {
            }
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> left = false;
            case KeyEvent.VK_RIGHT -> right = false;
            default -> {
            }
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }
}