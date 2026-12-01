package controller;

import config.GameConstants;
import model.Ball;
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
}