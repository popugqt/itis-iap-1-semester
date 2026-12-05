public class Vector2D {
    private double x;
    private double y;

    
    public Vector2D() {
        x = 0.0;
        y = 0.0;
    }

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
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

    
    public Vector2D add(Vector2D vector) {
        return new Vector2D(getX()+vector.getX(), getY()+vector.getY());
    }

    public void add2(Vector2D vector) {
        x += vector.getX();
        y += vector.getY();
    }

    public Vector2D sub(Vector2D vector) {
        return new Vector2D(getX()-vector.getX(), y-vector.getY());
    }

    public void sub2(Vector2D vector) {
        x -= vector.getX();
        y -= vector.getY();
    }

    public Vector2D mult(double c) {
        return new Vector2D(getX()*c, getY()*c);
    }

    public void mult2(double c) {
        x *= c;
        y *= c;
    }

    public double length() {
        return MyMath.sqrt(MyMath.pow(getX(), 2) + MyMath.pow(getY(), 2));
    }

    public double scalarProduct(Vector2D vector) {
        return getX()*vector.getX()+getY()*vector.getY();
    }

    public double cos(Vector2D vector) {
        return scalarProduct(vector)/(length() * vector.length());
    }

    public boolean equals(Vector2D vector) {
        return getX() == vector.getX() && getY() == vector.getY();
    }

    public String toString() {
        return String.format("Vector2D(x=%.4f, y=%.4f)", getX(), getY());
    }
}
