public class Player {
    public double px;
    public double py;
    public int lives = 3;

    public Player(double x, double y) {
        this.px = x;
        this.py = y;
    }

    public void reset(double x, double y) {
        this.px = x;
        this.py = y;
        this.lives = 3;
    }
}