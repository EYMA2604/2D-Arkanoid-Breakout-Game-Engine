package geometry;

import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Rectangle {
    private Point upperLeft;
    private Point bottomRight;
    private final double width;
    private final double height;
    private Color color;

    /**
     * @param upperLeft Geometry.Point
     * @param width double
     * @param height double
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.bottomRight = new Point(this.upperLeft.getX() + width,
                this.upperLeft.getY() + height);
        this.height = height;
        this.width = width;
        this.color = Color.BLACK;
    }

   /**
     * Return the width of the rectangle.
     * @return double
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Return the height of the rectangle.
     * @return double
     */
    public double getHeight() {
        return  this.height;
    }

    /**
     * Return the upper left point.
     * @return Geometry.Point
     */
    public Point getUpperLeft() {
        return new Point(upperLeft.getX(), upperLeft.getY());
    }

    /**
     * Return the bottom right point.
     * @return Geometry.Point
     */
    public Point getBottomRight() {
        return new Point(bottomRight.getX(), bottomRight.getY());
    }

    /**
     * Return maximal x value among all the points of the Geometry.Rectangle.
     * @return double
     */
    public double getMaxX() {
        return Math.max(getUpperLeft().getX(), getBottomRight().getX());
    }

    /**
     * Return maximal y value among all the points of the Geometry.Rectangle.
     * @return double
     */
    public double getMaxY() {
        return Math.max(getUpperLeft().getY(), getBottomRight().getY());
    }

    /**
     * Return minimal x value among all the points of the Geometry.Rectangle.
     * @return double
     */
    public double getMinX() {
        return Math.min(getUpperLeft().getX(), getBottomRight().getX());
    }

    /**
     * Return minimal y value among all the points of the Geometry.Rectangle.
     * @return double
     */
    public double getMinY() {
        return Math.min(getUpperLeft().getY(), getBottomRight().getY());
    }

    /**
     * Return the color of the Geometry.Rectangle.
     * @return Color
     */
    public Color getColor() {
        if (this.color != null) {
            return new Color(this.color.getRGB());
        } else {
            return null;
        }
    }

    /**
     * Draw the Geometry.Rectangle on the given DrawSurface.
     * @param surface DrawSurface
     */
    public void drawOn(DrawSurface surface) {
        if (this.color != null) {
            surface.setColor(this.getColor());
            surface.fillRectangle((int) this.getMinX(), (int) this.getMinY(),
                    (int) (this.getMaxX() - this.getMinX()), (int) (this.getMaxY() - this.getMinY()));
            surface.setColor(Color.BLACK);
            surface.drawRectangle((int) this.getMinX(), (int) this.getMinY(),
                    (int) (this.getMaxX() - this.getMinX()), (int) (this.getMaxY() - this.getMinY()));
        }
    }

    /**
     * Return a (possibly empty) List of intersection points with the specified line.
     * @param line Geometry.Line
     * @return List<Geometry.Point/>
     */

    public List<Point> intersectionPoints(Line line) {
        List<Point> points = new ArrayList<>();
        Point upperRight = new Point(this.upperLeft.getX() + width, this.upperLeft.getY());
        Point bottomLeft = new Point(this.upperLeft.getX(), this.upperLeft.getY() + height);
        Line[] lines = new Line[] {new Line(upperLeft, upperRight),
                new Line(upperRight, bottomRight), new Line(upperLeft,
                bottomLeft), new Line(bottomLeft, bottomRight)};
        for (Line l : lines) {
            if (line.intersectionWith(l) != null) {
                points.add(line.intersectionWith(l));
            }
        }
        return points;
    }
    /**
     * Checks if two Rectangles are equal.
     * @param other Geometry.Rectangle
     * @return boolean
     */
    @Override
    public boolean equals(Object other) {
        if (!(this.getClass() == other.getClass())) {
            return false;
        }
        return (this.upperLeft.equals(((Rectangle) other).upperLeft)
                && this.height == ((Rectangle) other).height
                && this.width == ((Rectangle) other).width);
    }
    /**
     * Find on which axis of the triangle a point is.
     * @param point point
     * @return int 0: X axis ; 1: y axis ; -1: on no axis
     */
    public int axisIntersection(Point point) {
        Line l1 = new Line(this.upperLeft.getX(), this.upperLeft.getY(),
                this.upperLeft.getX() + width, this.upperLeft.getY());
        Line l2 = new Line(this.bottomRight.getX() + width, this.upperLeft.getY(),
                this.bottomRight.getX(), this.bottomRight.getY());
        Line l3 = new Line(this.bottomRight.getX(), this.bottomRight.getY(),
                this.upperLeft.getX(), this.bottomRight.getY());
        Line l4 = new Line(this.upperLeft.getX(), this.upperLeft.getY(),
                this.upperLeft.getX(), this.upperLeft.getY() + height);
        Line[] lines = new Line[]{l1, l2, l3, l4};
        for (Line l : lines) {
            if (l.isOnLine(point)) {
                if (l.equals(l1) || l.equals(l3)) {
                    return 0;
                } else {
                    return 1;
                }
            }
        }
        return -1;
    }

    /**
     * Set a color to the Geometry.Rectangle.
     * @param color Color
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Setter for the Geometry.Rectangle's position.
     * @param p point
     */
    protected void setUpperLeft(Point p) {
        this.upperLeft = new Point(p.getX(), p.getY());
        this.bottomRight = new Point(p.getX() + this.width, p.getY() + this.height);
    }
}