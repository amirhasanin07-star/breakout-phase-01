package controller;

import config.GameConstants;
import model.Ball;
import model.Brick;
import model.Paddle;
import storage.HighScoreStorage;
import view.BreakoutCanvas;
import javax.swing.Timer;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class GameEngine implements KeyListener {
    private final BreakoutCanvas view;
    private final CollisionHandler collider;
    private HighScoreStorage store;
    private final Paddle pad;
    private final Ball ball;
    private final List<Brick> bricks;
    private final Timer timer;
    private final Random rng;
    private int lives;
    private int score;
    private int best;
    private int rem;
    private boolean launched;
    private boolean left;
    private boolean right;
    public GameEngine(BreakoutCanvas view, HighScoreStorage store) {
        this.view = Objects.requireNonNull(view, "BreakoutCanvas must not be null.");
        this.store = Objects.requireNonNull(store, "HighScoreStorage must not be null.");
        this.collider = new CollisionHandler();
        this.rng = new Random();
        this.pad = new Paddle();
        this.ball = new Ball();
        this.bricks = createBrickMatrix();
        this.rem = this.bricks.size();
        this.lives = GameConstants.lives;
        this.score = 0;
        this.best = Math.max(0, this.store.loadHighScore());
        this.ball.attachToPaddle(this.pad);
        this.launched = false;
        this.view.initializeScene(this.bricks);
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
    public void setScoreStorage(HighScoreStorage next) {
        Objects.requireNonNull(next, "HighScoreStorage must not be null.");
        this.store = next;
        this.best = Math.max(this.best, this.store.loadHighScore());
        this.store.saveHighScore(this.best);
    }

    private List<Brick> createBrickMatrix() {
        List<Brick> grid = new ArrayList<>(GameConstants.total);
        int dx = GameConstants.bw + GameConstants.gap;
        int dy = GameConstants.bh + GameConstants.gap;

        for (int r = 0; r < GameConstants.rows; r++) {
            for (int c = 0; c < GameConstants.cols; c++) {
                double x = GameConstants.leftm + c * dx;
                double y = GameConstants.topm + r * dy;
                grid.add(new Brick(r, c, x, y, GameConstants.bw, GameConstants.bh, GameConstants.pts));
            }
        }
        return grid;
    }
    private void tick() {
        if (lives <= 0 || rem <= 0) {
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
        Brick hit = collider.handleBrickCollisions(ball, bricks);
        if (hit != null) {
            score += hit.getPoints();
            rem--;
            syncHighScore();
        }
    }
    private void handleLifeLost() {
        lives--;
        if (lives <= 0) {
            lives = 0;
            syncHighScore();
        } else {
            ball.attachToPaddle(pad);
        }
        launched = false;
    }
    private void handleLaunch() {
        if (launched || lives <= 0 || rem <= 0) {
            return;
        }
        double max = GameConstants.startang;
        double deg = rng.nextDouble(-max, max);
        ball.launch(Math.toRadians(deg));
        launched = true;
    }
    private void syncHighScore() {
        if (score > best) {
            best = score;
            store.saveHighScore(best);
        }
    }
    private void renderCurrentState() {
        view.render(pad, ball, bricks, lives, score, best);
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