package model;

public class Brick {
    private final int row;
    private final int col;
    private final double x;
    private final double y;
    private final int w;
    private final int h;
    private final int pts;
    private boolean dead;
    public Brick(int row, int col, double x, double y, int w, int h, int pts) {
        this.row = row;
        this.col = col;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.pts = pts;
        this.dead = false;
    }
    public void destroy() {
        this.dead = true;
    }
    public void reset() {
        this.dead = false;
    }
    public boolean isDestroyed() {
        return dead;
    }
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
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
    public int getPoints() {
        return pts;
    }
}