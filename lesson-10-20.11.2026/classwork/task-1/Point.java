public class Point {
    private double x;
    private double y;

    public Point() {
        x = 0;
        y = 0;
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public double distanceTo(Point other) {
        return MyMath.sqrt(MyMath.pow(other.x - x, 2) + MyMath.pow(other.y - y, 2));
    }

    public boolean isOrigin() {
        return x == 0 && y == 0;
    }

    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
