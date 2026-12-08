public class Particle {
    private int x, y;
    int tile = 10;

    public Particle() {
        x = 10;
        y = 10;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void move() {
        if (x > 500) {
            x = 10;
            y += tile;
        } else
            x += tile;
    }
}
