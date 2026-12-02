package view;

import acm.graphics.GCanvas;
import acm.graphics.GLabel;
import acm.graphics.GLine;
import acm.graphics.GOval;
import acm.graphics.GRect;
import config.GameConstants;
import model.Ball;
import model.Brick;
import model.GameState;
import model.Paddle;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

public class BreakoutCanvas {
    private static final Color bgcol = Color.BLACK;
    private static final Color hudbg = Color.DARK_GRAY;
    private static final Color hudline = Color.GRAY;
    private static final Color txtcol = Color.WHITE;
    private static final Color padcol = Color.CYAN;
    private static final Color padedge = Color.WHITE;
    private static final Color ballcol = Color.WHITE;
    private static final Color lifeon = Color.RED;
    private static final Color lifeoff = Color.GRAY;
    private static final Color[] rowcols = {
            Color.RED,
            Color.ORANGE,
            Color.YELLOW,
            Color.GREEN,
            Color.BLUE
    };
    private static final Font hudfont = new Font("SansSerif", Font.BOLD, 15);
    private static final Font msgfont = new Font("SansSerif", Font.BOLD, 24);
    private static final Font subfont = new Font("SansSerif", Font.PLAIN, 15);
    private final GCanvas canvas;
    private final List<GRect> bviews;
    private final List<GOval> orbs;
    private GRect padview;
    private GOval ballview;
    private GLabel scorelbl;
    private GLabel bestlbl;
    private GRect msgbox;
    private GLabel msglbl;
    private GLabel sublbl;
    private boolean ready;
    public BreakoutCanvas(GCanvas canvas) {
        this.canvas = canvas;
        this.bviews = new ArrayList<>();
        this.orbs = new ArrayList<>();
        this.ready = false;
    }
    public void initializeScene(List<Brick> bricks) {
        if (ready) {
            return;
        }
        canvas.setAutoRepaintFlag(false);
        canvas.removeAll();
        bviews.clear();
        orbs.clear();
        GRect bg = new GRect(0, 0, GameConstants.w, GameConstants.h);
        bg.setFilled(true);
        bg.setFillColor(bgcol);
        bg.setColor(bgcol);
        canvas.add(bg);
        buildHudLayer();

        for (Brick br : bricks) {
            GRect rect = new GRect(br.getX(), br.getY(), br.getWidth(), br.getHeight());
            Color col = rowcols[br.getRow() % rowcols.length];
            rect.setFilled(true);
            rect.setFillColor(col);
            rect.setColor(bgcol);
            canvas.add(rect);
            bviews.add(rect);
        }
        padview = new GRect(GameConstants.padx, GameConstants.pady, GameConstants.padw, GameConstants.padh);
        padview.setFilled(true);
        padview.setFillColor(padcol);
        padview.setColor(padedge);
        canvas.add(padview);
        ballview = new GOval(0, 0, GameConstants.balld, GameConstants.balld);
        ballview.setFilled(true);
        ballview.setFillColor(ballcol);
        ballview.setColor(ballcol);
        canvas.add(ballview);
        double bx = (GameConstants.w - GameConstants.boxw) / 2.0;
        double by = 290;
        msgbox = new GRect(bx, by, GameConstants.boxw, GameConstants.boxh);
        msgbox.setFilled(true);
        msgbox.setFillColor(hudbg);
        msgbox.setColor(txtcol);
        canvas.add(msgbox);
        msglbl = new GLabel("");
        msglbl.setFont(msgfont);
        msglbl.setColor(txtcol);
        canvas.add(msglbl);
        sublbl = new GLabel("");
        sublbl.setFont(subfont);
        sublbl.setColor(Color.LIGHT_GRAY);
        canvas.add(sublbl);

        ready = true;
    }
    public void render(Paddle pad, Ball b, List<Brick> bricks, int lives, int score, int best, GameState state) {
        if (!ready) {
            return;
        }
        padview.setLocation(pad.getX(), pad.getY());
        ballview.setLocation(b.getX(), b.getY());
        for (int i = 0; i < bricks.size(); i++) {
            bviews.get(i).setVisible(!bricks.get(i).isDestroyed());
        }
        updateHud(lives, score, best);
        updateMsg(state);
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
        double ty = (GameConstants.hudh + lbl.getAscent()) / 2.0;
        lbl.setLocation(GameConstants.hudpad, ty);
        canvas.add(lbl);
        double ox = GameConstants.hudpad + lbl.getWidth() + 10;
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
        scorelbl = new GLabel("SCORE: 0");
        scorelbl.setFont(hudfont);
        scorelbl.setColor(txtcol);
        canvas.add(scorelbl);

        bestlbl = new GLabel("HIGH SCORE: 0");
        bestlbl.setFont(hudfont);
        bestlbl.setColor(txtcol);
        canvas.add(bestlbl);
    }
    private void updateHud(int lives, int score, int best) {
        for (int i = 0; i < orbs.size(); i++) {
            Color col = (i < lives) ? lifeon : lifeoff;
            GOval orb = orbs.get(i);
            orb.setFillColor(col);
            orb.setColor(col);
        }
        scorelbl.setLabel("SCORE: " + score);
        double ty = (GameConstants.hudh + scorelbl.getAscent()) / 2.0;
        scorelbl.setLocation((GameConstants.w - scorelbl.getWidth()) / 2.0, ty);

        bestlbl.setLabel("HIGH SCORE: " + best);
        bestlbl.setLocation(GameConstants.w - GameConstants.hudpad - bestlbl.getWidth(), ty);
    }
    private void updateMsg(GameState state) {
        if (state == GameState.RUNNING) {
            msgbox.setVisible(false);
            msglbl.setVisible(false);
            sublbl.setVisible(false);
            return;
        }
        if (state == GameState.READY) {
            msglbl.setLabel("READY");
            sublbl.setLabel("Press SPACE to start");
        } else if (state == GameState.PAUSED) {
            msglbl.setLabel("PAUSED");
            sublbl.setLabel("Press P to resume");
        } else if (state == GameState.GAME_OVER) {
            msglbl.setLabel("GAME OVER");
            sublbl.setLabel("Press R to restart");
        } else if (state == GameState.VICTORY) {
            msglbl.setLabel("YOU WIN!");
            sublbl.setLabel("Press R to play again");
        }
        msglbl.setLocation((GameConstants.w - msglbl.getWidth()) / 2.0, 345);
        sublbl.setLocation((GameConstants.w - sublbl.getWidth()) / 2.0, 385);
        msgbox.setVisible(true);
        msglbl.setVisible(true);
        sublbl.setVisible(true);
    }
}