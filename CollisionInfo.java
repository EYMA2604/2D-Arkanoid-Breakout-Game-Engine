package gameUtils;

import geometry.Point;
import interfaces.Collidable;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 * Contains information about specific collision.
 */
public class CollisionInfo {
    private final Point collisionPoint;
    private final Collidable collisionObject;
    private final int axis;

    /**
     * @param p Geometry.Point
     * @param c collidable
     * @param axis int
     */
    public CollisionInfo(Point p, Collidable c, int axis) {
        this.collisionPoint = new Point(p.getX(), p.getY());
        this.collisionObject = (Collidable) c.getCollisionRectangle();
        if (axis == 0 || axis == 1) {
            this.axis = axis;
        } else {
            this.axis = -1;
        }
    }

    /**
     * @return Geometry.Point
     */
    public Point collisionPoint() {
        return new Point(this.collisionPoint.getX(), this.collisionPoint.getY());
    }

    /**
     * @return Interfaces.Collidable
     */
    public Collidable getCollisionObject() {
        return (Collidable) this.collisionObject.getCollisionRectangle();
    }

    /**
     * 0 : X axis collision; 1 : Y axis collision.
     * @return int
     */
    public int getAxis() {
        return axis;
    }
}
