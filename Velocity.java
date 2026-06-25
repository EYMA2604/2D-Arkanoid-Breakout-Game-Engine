package geometry;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Velocity {
    private final double dx;
    private final double dy;

    /**
     * @param dx double
     * @param dy double
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Return dx and dy values for given angle and speed.
     * @param angle int
     * @param speed int
     * @return Geometry.Velocity
     */
    public static Velocity fromAngleAndSpeed(int angle, int speed) {
        double radianAngle = Math.toRadians(angle) - Math.PI / 2;
        double dx = speed * Math.cos(radianAngle);
        double dy = speed * Math.sin(radianAngle);
        return new Velocity(dx, dy);
    }

    /**
     * Return the total speed based on the Dx & Dy.
     * @param velocity Geometry.Velocity
     * @return int
     */
    public static int toSpeed(Velocity velocity) {
        return (int) Math.sqrt(Math.pow(velocity.getDx(), 2) + Math.pow(velocity.getDy(), 2));
    }

    /**
     * Take a point with position (x,y) and return a new point with position (x+dx, y+dy).
     * @param p Geometry.Point
     * @return Geometry.Point
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + this.dx, p.getY() + this.dy);
    }

    /**
     * Return the Dx value of the Geometry.Velocity.
     * @return double
     */
    public double getDx() {
        return dx;
    }
    /**
     * Return the Dy value of the Geometry.Velocity.
     * @return double
     */
    public double getDy() {
        return dy;
    }
    /**
     * Returns true if The Geometry.Velocity is equal to a given object - false otherwise.
     * @param other Object
     * @return boolean
     */
    @Override
    public boolean equals(Object other) {
        if (!(this.getClass() == other.getClass())) {
            return false;
        }
        return (this.dx == ((Velocity) other).getDx() && this.dy == ((Velocity) other).getDy());
    }
}
