package storage;

public class InMemoryScoreStorage implements HighScoreStorage {
    private int best;
    public InMemoryScoreStorage() {
        this.best = 0;
    }
    @Override
    public int loadHighScore() {
        return best;
    }
    @Override
    public void saveHighScore(int score) {
        if (score > this.best) {
            this.best = score;
        }
    }
}