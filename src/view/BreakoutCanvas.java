package view;

import acm.graphics.GCanvas;
import acm.graphics.GOval;
import acm.graphics.GRect;
import config.GameConstants;
import model.Ball;
import model.Paddle;
import java.awt.Color;
import java.util.Objects;
public class BreakoutCanvas {
    private static final Color bgcol = new Color(15, 23, 42);
    private static final Color padcol = new Color(56, 189, 248);
    private static final Color padedge = new Color(186, 230, 253);
    private static final Color ballcol = new Color(248, 250, 252);
    private final GCanvas canvas;
    private GRect padview;
    private GOval ballview;
    private boolean ready;
    public BreakoutCanvas(GCanvas canvas) {
        this.canvas = Objects.requireNonNull(canvas, "GCanvas must not be null.");
        this.ready = false;
    }
    public void initializeScene() {
        if (ready) {
            return;
        }
        canvas.setAutoRepaintFlag(false);
        canvas.removeAll();
        GRect bg = new GRect(0, 0, GameConstants.w, GameConstants.h);
        bg.setFilled(true);
        bg.setFillColor(bgcol);
        bg.setColor(bgcol);
        canvas.add(bg);

        padview = new GRect(
                GameConstants.padx,
                GameConstants.pady,
                GameConstants.padw,
                GameConstants.padh
        );
        padview.setFilled(true);
        padview.setFillColor(padcol);
        padview.setColor(padedge);
        canvas.add(padview);
        ballview = new GOval(0, 0, GameConstants.balld, GameConstants.balld);
        ballview.setFilled(true);
        ballview.setFillColor(ballcol);
        ballview.setColor(ballcol);
        canvas.add(ballview);
        ready = true;
    }
    public void render(Paddle pad, Ball b) {
        if (!ready) {
            return;
        }
        padview.setLocation(pad.getX(), pad.getY());
        ballview.setLocation(b.getX(), b.getY());
        canvas.repaint();
    }
}