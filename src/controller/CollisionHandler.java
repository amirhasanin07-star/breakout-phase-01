package controller;

import config.GameConstants;
import model.Ball;
import model.Brick;
import model.Paddle;
import java.util.List;
public class CollisionHandler {
    public boolean handleWallCollisions(Ball b) {
        double d = b.getDiameter();
        if (b.getX() <= 0.0) {
            b.setX(0.0);
            b.setVx(Math.abs(b.getVx()));
        } else if (b.getX() + d >= GameConstants.w) {
            b.setX(GameConstants.w - d);
            b.setVx(-Math.abs(b.getVx()));
        }
        if (b.getY() <= GameConstants.topy) {
            b.setY(GameConstants.topy);
            b.setVy(Math.abs(b.getVy()));
        }
        return (b.getY() + d) > GameConstants.h;
    }
    public boolean handlePaddleCollision(Ball b, Paddle pad) {
        if (b.getVy() <= 0.0) {
            return false;
        }
        double d = b.getDiameter();
        boolean hit = intersects(
                b.getX(), b.getY(), d, d,
                pad.getX(), pad.getY(), pad.getWidth(), pad.getHeight());
        if (!hit) {
            return false;
        }
        double px = pad.getCenterX();
        double bx = b.getCenterX();
        double hw = pad.getWidth() / 2.0;
        double off = Math.clamp((bx - px) / hw, -1.0, 1.0);
        double ang = off * Math.toRadians(GameConstants.maxang);
        double spd = b.getSpeed();
        if (spd <= 0.0) {
            spd = GameConstants.ballspd;
        }
        b.setVx(spd * Math.sin(ang));
        b.setVy(-Math.abs(spd * Math.cos(ang)));
        b.setY(pad.getY() - d);
        return true;
    }
    public Brick handleBrickCollisions(Ball b, List<Brick> bricks) {
        double bx = b.getX();
        double by = b.getY();
        double bw = b.getDiameter();
        double bh = b.getDiameter();
        for (Brick br : bricks) {
            if (br.isDestroyed()) {
                continue;
            }
            double rx = br.getX();
            double ry = br.getY();
            double rw = br.getWidth();
            double rh = br.getHeight();
            if (intersects(bx, by, bw, bh, rx, ry, rw, rh)) {
                double oleft = (bx + bw) - rx;
                double oright = (rx + rw) - bx;
                double otop = (by + bh) - ry;
                double obot = (ry + rh) - by;
                double ox = Math.min(oleft, oright);
                double oy = Math.min(otop, obot);
                if (ox < oy) {
                    b.reverseX();
                    if (oleft < oright) {
                        b.setX(rx - bw);
                    } else {
                        b.setX(rx + rw);
                    }
                } else {
                    b.reverseY();
                    if (otop < obot) {
                        b.setY(ry - bh);
                    } else {
                        b.setY(ry + rh);
                    }
                }
                br.destroy();
                return br;
            }
        }
        return null;
    }
    private boolean intersects(
            double ax, double ay, double aw, double ah,
            double bx, double by, double bw, double bh
    ) {
        return ax < bx + bw
                && ax + aw > bx
                && ay < by + bh
                && ay + ah > by;
    }
}