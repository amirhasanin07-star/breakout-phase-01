package controller;

import config.GameConstants;
import model.Ball;
import model.Paddle;
import view.BreakoutCanvas;
import javax.swing.Timer;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Objects;
import java.util.Random;
public class GameEngine implements KeyListener {
    private final BreakoutCanvas view;
    private final CollisionHandler collider;
    private final Paddle pad;
    private final Ball ball;
    private final Timer timer;
    private final Random rng;
    private int lives;
    private boolean launched;
    private boolean left;
    private boolean right;
    public GameEngine(BreakoutCanvas view) {
        this.view = Objects.requireNonNull(view, "BreakoutCanvas must not be null.");
        this.collider = new CollisionHandler();
        this.rng = new Random();
        this.pad = new Paddle();
        this.ball = new Ball();
        this.lives = GameConstants.lives;
        this.ball.attachToPaddle(this.pad);
        this.launched = false;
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
        if (lives <= 0) {
            renderCurrentState();
            return;
        }
        updatePaddleMovement();
        if (!launched) {
            ball.attachToPaddle(pad);
        } else {
            updatePhysics();
        }
        renderCurrentState();
    }
    private void updatePaddleMovement() {
        if (left && !right) {
            pad.moveLeft();
        } else if (right && !left) {
            pad.moveRight();
        }
    }
    private void updatePhysics() {
        ball.move();

        boolean miss = collider.handleWallCollisions(ball);
        if (miss) {
            handleLifeLost();
            return;
        }
        collider.handlePaddleCollision(ball, pad);
    }
    private void handleLifeLost() {
        lives--;
        if (lives <= 0) {
            lives = 0;
        } else {
            ball.attachToPaddle(pad);
        }
        launched = false;
    }
    private void handleLaunch() {
        if (launched || lives <= 0) {
            return;
        }
        double max = GameConstants.startang;
        double deg = rng.nextDouble(-max, max);
        ball.launch(Math.toRadians(deg));
        launched = true;
    }
    private void renderCurrentState() {
        view.render(pad, ball, lives);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> left = true;
            case KeyEvent.VK_RIGHT -> right = true;
            case KeyEvent.VK_SPACE -> handleLaunch();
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