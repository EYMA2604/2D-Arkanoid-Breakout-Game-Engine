package geometry;

import java.util.Objects;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */

public class LineFormula {
    private final Double m;
    private final Double b;
    private final boolean isVertical;

    /**
     * Constructor.
     * @param l1 Geometry.Line
     */
    LineFormula(Line l1) {
        if (l1.start().getX() == l1.end().getX()) {
            this.m = null;
            this.b = null;
            isVertical = true;
        } else {
            double steep = ((l1.end().getY() - l1.start().getY()) / (l1.end().getX() - l1.start().getX()));
            this.m = steep;
            this.b = (l1.start().getY()) - (steep * l1.start().getX());
            this.isVertical = false;
        }
    }
    /**
     * Return the intersection point between two lines.
     * Return null if no intersection was found or if the lines are equal.
     *
     * @param l1 Geometry.Line
     * @param l2 Geometry.Line
     * @return Geometry.Point
     */
    public static Point intresectionPoint(Line l1, Line l2) {
        LineFormula f1 = new LineFormula(l1);
        LineFormula f2 = new LineFormula(l2);
        double iX;
        double iY;
        if (f1.isVertical && f2.isVertical) {
            return null;
        } else if (!f1.isVertical && !f2.isVertical) {
            if (f1.m.equals(f2.m)) {
                return null;
            }
            iX = (f2.b - f1.b) / (f1.m - f2.m);
            iY = (f1.m * iX) + f1.b;
        } else if (f1.isVertical) {
            iX = l1.start().getX();
            iY = f2.m * iX + f2.b;
        } else {
            iX = l2.start().getX();
            iY = f1.m * iX + f1.b;
        }
        return new Point(iX, iY);
    }
    /**
     * Returns true if The Geometry.Line Formula is equal to a given object - false otherwise.
     * @param other Object
     * @return boolean
     */
    @Override
    public boolean equals(Object other) {
        if (!(this.getClass() == other.getClass())) {
            return false;
        }
        return (this.isVertical == ((LineFormula) other).isVertical
        && Objects.equals(this.m, ((LineFormula) other).m)
        && Objects.equals(this.b, ((LineFormula) other).b));
    }
}
