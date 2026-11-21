import java.util.ArrayList;

public class Player {
    private Point position;
    private String nickname;
    private Circle nearby;
    private ArrayList<Target> targets = new ArrayList<>();

    public Player(String nickname) {
        this(new Point(), nickname, 5);
    }

    public Player(Point position, String nickname) {
        this(position, nickname, 5);
    }

    public Player(String nickname, double radius) {
        this(new Point(), nickname, radius);
    }

    public Player(Point position, String nickname, double radius) {
        this.position = position;
        this.nickname = nickname;

        nearby = new Circle(position, radius);
    }

    public Point getPosition() {
        return position;
    }

    public String getNickname() {
        return nickname;
    }

    public double getDetectionRadius() {
        return nearby.getRadius();
    }

    public void addTarget(Target target) {
        targets.add(target);
    }

    public void removeTarget(Target target) {
        targets.remove(target);
    }

    public void removeTarget(int index) {
        targets.remove(index);
    }

    public ArrayList<Target> getTargets() {
        return targets;
    }

    public ArrayList<Target> getDetectedTargets() {
        ArrayList<Target> detectedTargets = new ArrayList<>();

        for (Target target : targets) {
            if (nearby.contains(target.getPosition())) {
                detectedTargets.add(target);
            }
        }

        return detectedTargets;
    }

    public Target getNearestTarget() {
        Target resultTarget = null;
        double minLength = Double.MAX_VALUE;

        for (Target target : targets) {
            double length = position.distanceTo(target.getPosition());

            if (length < minLength) {
                resultTarget = target;
                minLength = length;
            }
        }

        return resultTarget;
    }

    public void move(double dx, double dy) {
        position.move(dx, dy);
    }
}
