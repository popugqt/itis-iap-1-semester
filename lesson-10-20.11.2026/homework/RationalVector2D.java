public class RationalVector2D {
    private RationalFraction x;
    private RationalFraction y;

    
    public RationalVector2D() {
        x = 0.0;
        y = 0.0;
    }

    public RationalVector2D(RationalFraction x, RationalFraction y) {
        this.x = x;
        this.y = y;
    }

    
    public RationalFraction getX() {
        return x;
    }

    public void setX(RationalFraction x) {
        this.x = x;
    }
    
    public RationalFraction getY() {
        return y;
    }
    
    public void setY(RationalFraction y) {
        this.y = y;
    }

    
    public RationalVector2D add(RationalVector2D vector) {
        return new RationalVector2D(getX().add(vector.getX()), getY().add(vector.getY()));
    }

    public void add2(RationalVector2D vector) {
        x += vector.getX();
        y += vector.getY();
    }

    public RationalVector2D sub(RationalVector2D vector) {
        return new RationalVector2D(getX().sub(vector.getX()), getY().sub(vector.getY()));
    }

    public void sub2(RationalVector2D vector) {
        x -= vector.getX();
        y -= vector.getY();
    }

    public RationalVector2D mult(RationalFraction frac) {

        
        return ;
    }

    public void mult2(RationalFraction frac) {

    }

    public RationalFraction length() {
        
    }

    public RationalFraction scalarProduct(RationalVector2D vector) {
        
    }

    public RationalFraction cos(RationalVector2D vector) {
        return scalarProduct(vector)/(length() * vector.length());
    }

    public boolean equals(RationalVector2D vector) {
        return getX().equals(vector.getX()) && getY().equals(vector.getY());
    }

    public String toString() {
        return String.format("RationalVector2D(x=%.4f, y=%.4f)", getX().toString(), getY().toString());
    }
}
