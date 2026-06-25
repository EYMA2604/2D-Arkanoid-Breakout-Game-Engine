package interfaces;

import gameObjects.Ball;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;


/**
 * Every collidable object should implement this interface.
 */
public interface Collidable {

    /**
     * Return the "collision shape" of the object.
     * @return Geometry.Rectangle
     */
    Rectangle getCollisionRectangle();

    /**
     * Notify the object that we collided with it at collisionPoint with a given velocity.
     * The return is the new velocity expected after the hit (based on
     * the force the object inflicted on us).
     * @param hitter Ball
     * @param collisionPoint point
     * @param currentVelocity Geometry.Velocity
     * @return Geometry.Velocity
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}