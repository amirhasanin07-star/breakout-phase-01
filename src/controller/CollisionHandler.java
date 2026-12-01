package controller;

import config.GameConstants;
import model.Ball;
public class CollisionHandler {
    public boolean handleWallCollisions(Ball b) {
        if (b.getX() <= 0.0) {
            b.setX(0.0);
            b.reverseX();
        } else if (b.getX() >= GameConstants.w) {
            b.setX(GameConstants.w);
            b.reverseX();
        }
        if (b.getY() <= 0.0) {
            b.setY(0.0);
            b.reverseY();
        }
        return b.getY() > GameConstants.h;
    }
}