package model;

import config.GameConstants;
public class Ball {
    private double x;
    private double y;
    private double vx;
    private double vy;
    private final int d;
    private final double r;
    public Ball() {
        this.d = GameConstants.balld;
        this.r = GameConstants.ballr;
        this.vx = 0.0;
        this.vy = 0.0;
    }
    public void attachToPaddle(Paddle pad) {
        this.x = pad.getX() + (pad.getWidth() - this.d) / 2.0;
        this.y = pad.getY() - this.d;
        this.vx = 0.0;
        this.vy = 0.0;
    }
    public void launch(double ang) {
        this.vx = GameConstants.ballspd * Math.sin(ang);
        this.vy = -Math.abs(GameConstants.ballspd * Math.cos(ang));
    }
    public void move() {
        this.x += this.vx;
        this.y += this.vy;
    }
    public void reverseX() {
        this.vx = -this.vx;
    }
    public void reverseY() {
        this.vy = -this.vy;
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public double getVx() {
        return vx;
    }
    public void setVx(double vx) {
        this.vx = vx;
    }
    public double getVy() {
        return vy;
    }
    public void setVy(double vy) {
        this.vy = vy;
    }
    public int getDiameter() {
        return d;
    }
    public double getRadius() {
        return r;
    }
    public double getCenterX() {
        return x + r;
    }
    public double getCenterY() {
        return y + r;
    }
    public double getSpeed() {
        return Math.hypot(vx, vy);
    }
}