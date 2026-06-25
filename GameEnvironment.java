package gameUtils;

import geometry.Line;
import geometry.Point;
import interfaces.Collidable;

import java.util.ArrayList;
import java.util.List;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class GameEnvironment {
    private final List<Collidable> collidableCollection;

    /**
     * @param collidables List<Interfaces.Collidable/>
     */
    public GameEnvironment(List<Collidable> collidables) {
        this.collidableCollection = new ArrayList<>(collidables);
    }

    /**
     * Constructor.
     */
    public GameEnvironment() {
        this.collidableCollection = new ArrayList<>();
    }
    /**
     * add the given collidable to the environment.
     * @param c Interfaces.Collidable
     */
    public void addCollidable(Collidable c) {
        this.collidableCollection.add((c));
    }

    /**
     * remove the given collidable from the environment.
     * @param c Interfaces.Collidable
     */
    public void removeCollidable(Collidable c) {
        this.collidableCollection.remove(c);
    }

    /**
     * If an object is about to collide with one of the collidables,
     * it will return the information about the closest collision point.
     * Otherwise, it will return null.
     * @param trajectory Geometry.Line
     * @return GameUtils.CollisionInfo
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        double distance = trajectory.length();
        boolean isCollide = false;
        int axis = -1;
        Point cP = null;
        Collidable c = null;
        List<Collidable> collidableList = new ArrayList<>(this.collidableCollection);
        for (Collidable collidable : collidableList) {
            Point p = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            if (p != null && trajectory.start().distance(p) <= distance) {
                distance = trajectory.start().distance(p);
                isCollide = true;
                c = collidable;
                cP = p;
                axis = collidable.getCollisionRectangle().axisIntersection(p);
            }
        }
        if (isCollide) {
            return new CollisionInfo(cP, c, axis);
        }
        return null;
    }

    /**
     * Returns a list of all the Collidables in the Collidables Collection.
     * @return List<Collidables/>
     */
    public List<Collidable> getCollidableCollection() {
        return new ArrayList<>(this.collidableCollection);
    }
}
