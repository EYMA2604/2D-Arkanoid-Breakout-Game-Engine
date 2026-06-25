package geometry;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Line {
    /**Class fields.*/
    private final Point start;
    private final Point end;
    /*Constructors.*/
    /**Constructor 1.
     * @param start Geometry.Point
     * @param end point
     */
    public Line(Point start, Point end) {
            this.start = new Point(start.getX(), start.getY());
            this.end = new Point(end.getX(), end.getY());
    }
    /**
     * Constructor 2.
     * @param x1 double
     * @param y1 double
     * @param x2 double
     * @param y2 double
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }
    /**
     * Return the length of the line.
     * @return double
     */
    public double length() {
        return this.start.distance(this.end);
    }
    /**
     * Return is a given point could be on the line.
     * @param p Geometry.Point
     * @return boolean
     */
    public boolean isOnLine(Point p) {
        return (!(p.getX() < Math.min(this.start().getX(), this.end().getX()) - Point.COMPARISON_THRESHOLD)
                && !(p.getX() > Math.max(this.start().getX(), this.end().getX()) + Point.COMPARISON_THRESHOLD)
                && !(p.getY() < Math.min(this.start().getY(), this.end().getY()) - Point.COMPARISON_THRESHOLD)
                && (!(p.getY() > Math.max(this.start().getY(), this.end().getY()) + Point.COMPARISON_THRESHOLD)));
    }
    /**
     * Returns the start point of the line.
     * @return Geometry.Point
     */
    public Point start() {
        return new Point(this.start.getX(), this.start.getY());
    }

    /** Returns the end point of the line.
     * @return Geometry.Point
     */
    public Point end() {
        return new Point(this.end.getX(), this.end.getY());
    }

    /** Returns the intersection point if the lines intersect, and null otherwise.
     * @param other Geometry.Line
     * @return Geometry.Point
     */
    public Point intersectionWith(Line other) {
        Point intersectionP = LineFormula.intresectionPoint(this, other);
        if (intersectionP != null) {
            if (this.isOnLine(intersectionP) && other.isOnLine(intersectionP)) {
                return intersectionP;
            } else {
                return null;
            }
        } else {
            if (this.start.equals(other.end)) {
                return this.start;
            } else if (this.end.equals(other.start)) {
              return this.end;
            } else {
                return null;
            }
        }
    }
    /**
     * Returns true if The Geometry.Line is equal to a given object - false otherwise.
     * @param other Object
     * @return boolean
     */
    @Override
    public boolean equals(Object other) {
        if (other.getClass() != this.getClass()) {
            return false;
        }
        return ((this.start.equals(((Line) other).start) && this.end.equals(((Line) other).end))
                || (this.start.equals(((Line) other).end) && this.end.equals(((Line) other).start)));
    }
    /**
     * If this line does not intersect with the rectangle, return null.
     * Otherwise, return the closest intersection point to the start of the line.
     * @param rect Geometry.Rectangle
     * @return Geometry.Point
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        double distance = this.length();
        Point closestPoint = null;
        for (Point point : rect.intersectionPoints(this)) {
            if (this.start.distance(point) <= distance) {
                closestPoint = point;
            }
        }
        return closestPoint;
    }
}
