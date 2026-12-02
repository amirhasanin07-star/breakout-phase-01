package controller;

import config.GameConstants;
import model.Ball;
import model.Brick;
import model.GameState;
import model.Paddle;
import storage.HighScoreStorage;
import view.BreakoutCanvas;
import javax.swing.Timer;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class GameEngine implements KeyListener {
    private final BreakoutCanvas view;
    private final CollisionHandler collider = new CollisionHandler();
    private final HighScoreStorage store;
    private final Random rng = new Random();
    private final Paddle pad = new Paddle();
    private final Ball ball = new Ball();
    private final List<Brick> bricks;
    private final Timer timer;
    private GameState state;
    private int lives;
    private int score;
    private int best;
    private int rem;

    private boolean left;
    private boolean right;
    public GameEngine(BreakoutCanvas view, HighScoreStorage store) {
        this.view = view;
        this.store = store;
        this.bricks = createBricks();
        this.best = store.loadHighScore();

        view.initializeScene(bricks);
        resetGame();
        timer = new Timer(GameConstants.delay, e -> tick());
    }
    public void start() {
        view.render(pad, ball, bricks, lives, score, best, state);
        timer.start();
    }
    private List<Brick> createBricks() {
        List<Brick> list = new ArrayList<>();
        int dx = GameConstants.bw + GameConstants.gap;
        int dy = GameConstants.bh + GameConstants.gap;

        for (int r = 0; r < GameConstants.rows; r++) {
            for (int c = 0; c < GameConstants.cols; c++) {
                double x = GameConstants.leftm + c * dx;
                double y = GameConstants.topm + r * dy;
                list.add(new Brick(r, x, y, GameConstants.bw, GameConstants.bh, GameConstants.pts));
            }
        }
        return list;
    }
    private void tick() {
        if (state == GameState.READY || state == GameState.RUNNING) {
            if (left && !right) {
                pad.moveLeft();
            } else if (right && !left) {
                pad.moveRight();
            }
        }
        if (state == GameState.READY) {
            ball.attachToPaddle(pad);
        } else if (state == GameState.RUNNING) {
            updateGame();
        }

        view.render(pad, ball, bricks, lives, score, best, state);
    }
    private void updateGame() {
        ball.move();

        if (collider.handleWallCollisions(ball)) {
            lives--;
            if (lives <= 0) {
                lives = 0;
                state = GameState.GAME_OVER;
            } else {
                ball.attachToPaddle(pad);
                state = GameState.READY;
            }
            return;
        }
        collider.handlePaddleCollision(ball, pad);
        Brick hit = collider.handleBrickCollisions(ball, bricks);
        if (hit != null) {
            score += hit.getPoints();
            rem--;
            if (score > best) {
                best = score;
                store.saveHighScore(best);
            }
            if (rem == 0) {
                state = GameState.VICTORY;
            }
        }
    }
    public void resetGame() {
        for (Brick br : bricks) {
            br.reset();
        }
        rem = bricks.size();
        lives = GameConstants.lives;
        score = 0;
        pad.reset();
        ball.attachToPaddle(pad);
        state = GameState.READY;
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_LEFT) {
            left = true;
        } else if (k == KeyEvent.VK_RIGHT) {
            right = true;
        } else if (k == KeyEvent.VK_SPACE && state == GameState.READY) {
            double deg = rng.nextDouble(-GameConstants.startang, GameConstants.startang);
            ball.launch(Math.toRadians(deg));
            state = GameState.RUNNING;
        } else if (k == KeyEvent.VK_P) {
            if (state == GameState.RUNNING) {
                state = GameState.PAUSED;
            } else if (state == GameState.PAUSED) {
                state = GameState.RUNNING;
            }
        } else if (k == KeyEvent.VK_R) {
            resetGame();
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_LEFT) {
            left = false;
        } else if (k == KeyEvent.VK_RIGHT) {
            right = false;
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }
}