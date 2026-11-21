public class Circle {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        this.radius = radius > 0 ? radius : 1;
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public double area() {
        return Math.PI * MyMath.pow(radius, 2);
    }

    public double circumference() {
        return 2 * Math.PI * radius;
    }

    public boolean contains(Point point) {
        return center.distanceTo(point) <= radius;
    }

    public void move(double dx, double dy) {
        center.move(dx, dy);
    }
}
