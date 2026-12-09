public class Ball {
    private int x, y, size, direction;

    public Ball() {
        x = 10;
        y = 10;
        size = 1;
        direction = 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSize() {
        return size;
    }

    public int getDirection() {
        return direction;
    }

    public void addSize() {
        size += 1;
    }

    public void moveUp() {
        y -= 10;
        direction = 1;
    }

    public void moveDown() {
        y += 10;
        direction = 1;
    }

    public void moveLeft() {
        x -= 10;
        direction = 0;
    }

    public void moveRight() {
        x += 10;
        direction = 0;
    }
}
