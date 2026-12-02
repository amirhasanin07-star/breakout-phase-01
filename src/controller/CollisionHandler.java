package controller;

import config.GameConstants;
import model.Ba
import model.Paddle;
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
        double d = b.getDiameter();
        boolean hit = intersects(
                b.getX(), b.getY(), d, d,
                pad.getX(), pad.getY(), pad.getWidth(), pad.getHeight()
        );
        if (!hit) {
            return false;
        }
        double px = pad.getCenterX();
        double bx = b.getCenterX();
        double hw = pad.getWidth() / 2.0;
        double off = Math.clamp((bx - px) / hw, -1.0, 1.0);
        double ang = off * GameConstants.maxang;
        double spd = b.getSpeed();
        if (spd <= 0.0) {
            spd = GameConstants.ballspd;
        }
        b.setVx(spd * Math.sin(ang));
        b.setVy(-Math.abs(spd * Math.cos(ang)));
        return true;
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