package geometry;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Point {
    private final double x;
    private final  double y;
    public static final double COMPARISON_THRESHOLD = 1e-6;

    /**
     * @param x double
     * @param y double
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    /**
     * Return the distance of this point to the other point.
     * @param other Geometry.Point
     * @return double
     */
    public double distance(Point other) {
        double x1 = this.x;
        double y1 = this.y;
        double x2 = other.getX();
        double y2 = other.getY();
        return Math.sqrt(((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1)));
    }
    /**
     * Returns true if The point is equal to a given object - false otherwise.
     * @param other Object
     * @return boolean
     */
    public boolean equals(Object other) {
        if (!(this.getClass() == other.getClass())) {
            return false;
        }
        return  (Math.abs(this.x - ((Point) other).getX()) <= COMPARISON_THRESHOLD
                && Math.abs(this.y - ((Point) other).getY()) <= COMPARISON_THRESHOLD);
    }

    /** Return the x value of this point.
     * @return double
     */
    public double getX() {
        return this.x; }
    /** Return the y value of this point.
     * @return double
     */
    public double getY() {
        return this.y; }

    /** Print the point.*/
    public void printPoint() {
        System.out.println("The point is (" + this.x + "," + this.y + ").");
    }
}
