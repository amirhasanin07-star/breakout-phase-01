package view;

import acm.graphics.GCanvas;
import acm.graphics.GLabel;
import acm.graphics.GLine;
import acm.graphics.GOval;
import acm.graphics.GRect;
import config.GameConstants;
import model.Ball;
import model.Paddle;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public class BreakoutCanvas {
    private static final Color bgcol = new Color(15, 23, 42);
    private static final Color hudbg = new Color(30, 41, 59);
    private static final Color hudline = new Color(71, 85, 105);
    private static final Color txtcol = new Color(241, 245, 249);
    private static final Color padcol = new Color(56, 189, 248);
    private static final Color padedge = new Color(186, 230, 253);
    private static final Color ballcol = new Color(248, 250, 252);
    private static final Color lifeon = new Color(244, 63, 94);
    private static final Color lifeoff = new Color(71, 85, 105);
    private static final Font hudfont = new Font("SansSerif", Font.BOLD, 15);
    private final GCanvas canvas;
    private final List<GOval> orbs;
    private GRect padview;
    private GOval ballview;
    private boolean ready;
    public BreakoutCanvas(GCanvas canvas) {
        this.canvas = Objects.requireNonNull(canvas, "GCanvas must not be null.");
        this.orbs = new ArrayList<>(GameConstants.lives);
        this.ready = false;
    }
    public void initializeScene() {
        if (ready) {
            return;
        }
        canvas.setAutoRepaintFlag(false);
        canvas.removeAll();
        orbs.clear();
        GRect bg = new GRect(0, 0, GameConstants.w, GameConstants.h);
        bg.setFilled(true);
        bg.setFillColor(bgcol);
        bg.setColor(bgcol);
        canvas.add(bg);

        buildHudLayer();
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
    public void render(Paddle pad, Ball b, int lives) {
        if (!ready) {
            return;
        }
        padview.setLocation(pad.getX(), pad.getY());
        ballview.setLocation(b.getX(), b.getY());
        updateHud(lives);
        canvas.repaint();
    }
    private void buildHudLayer() {
        GRect bar = new GRect(0, 0, GameConstants.w, GameConstants.hudh);
        bar.setFilled(true);
        bar.setFillColor(hudbg);
        bar.setColor(hudbg);
        canvas.add(bar);
        GLine line = new GLine(0, GameConstants.hudh, GameConstants.w, GameConstants.hudh);
        line.setColor(hudline);
        canvas.add(line);
        GLabel lbl = new GLabel("LIVES:");
        lbl.setFont(hudfont);
        lbl.setColor(txtcol);
        double ty = (GameConstants.hudh + lbl.getAscent()) / 2.0 - 1.0;
        lbl.setLocation(GameConstants.hudpad, ty);
        canvas.add(lbl);

        double ox = GameConstants.hudpad + lbl.getWidth() + 10.0;
        double oy = (GameConstants.hudh - GameConstants.orbd) / 2.0;
        for (int i = 0; i < GameConstants.lives; i++) {
            double x = ox + i * (GameConstants.orbd + GameConstants.orbgap);
            GOval orb = new GOval(x, oy, GameConstants.orbd, GameConstants.orbd);
            orb.setFilled(true);
            orb.setFillColor(lifeon);
            orb.setColor(lifeon);
            canvas.add(orb);
            orbs.add(orb);
        }
    }
    private void updateHud(int lives) {
        for (int i = 0; i < orbs.size(); i++) {
            Color col = (i < lives) ? lifeon : lifeoff;
            GOval orb = orbs.get(i);
            orb.setFillColor(col);
            orb.setColor(col);
        }
    }
}