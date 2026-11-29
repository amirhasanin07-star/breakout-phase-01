package view;
import acm.graphics.GCanvas;
import acm.graphics.GRect;
import config.GameConstants;
import model.Paddle;
import java.awt.Color;
import java.util.Objects;

public class BreakoutCanvas {
    private static final Color bgcol = new Color(15, 23, 42);
    private static final Color padcol = new Color(56, 189, 248);
    private static final Color padedge = new Color(186, 230, 253);
    private final GCanvas canvas;
    private GRect padview;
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

        ready = true;
    }
    public void render(Paddle pad) {
        if (!ready) {
            return;
        }
        padview.setLocation(pad.getX(), pad.getY());
        canvas.repaint();
    }
}