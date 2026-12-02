package model;

import config.GameConstants;

public class Paddle {
    private double x;
    private final double y;
    private final int w;
    private final int h;
    private final double spd;
    public Paddle() {
        this.w = GameConstants.padw;
        this.h = GameConstants.padh;
        this.y = GameConstants.pady;
        this.spd = GameConstants.padspd;
        this.x = GameConstants.padx;
    }
    public void moveLeft() {
        x = Math.clamp(x - spd, GameConstants.padmin, GameConstants.padmax);
    }
    public void moveRight() {
        x = Math.clamp(x + spd, GameConstants.padmin, GameConstants.padmax);
    }
    public void reset() {
        x = GameConstants.padx;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public int getWidth() {
        return w;
    }
    public int getHeight() {
        return h;
    }
    public double getCenterX() {
        return x + w / 2.0;
    }
}