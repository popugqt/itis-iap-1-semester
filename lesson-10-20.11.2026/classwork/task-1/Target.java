public class Target {
    private Point position;
    private String name;

    public Target(Point position, String name) {
        this.position = position;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Point getPosition() {
        return position;
    }

    public String toString() {
        return String.format(
            "%s %s",
            name,
            position.toString()
        );
    }
}
