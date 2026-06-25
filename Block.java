package gameObjects;

import gameUtils.BlockRemover;
import gameUtils.Game;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.HitListener;
import interfaces.HitNotifier;
import interfaces.Sprite;
import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Block extends Rectangle implements Collidable, Sprite, HitNotifier {
    private final List<HitListener> hitListeners;
    private BlockRemover blockRemover = null;
    /**
     * @param upperLeft Geometry.Point
     * @param width double
     * @param height double
     */
    public Block(Point upperLeft, double width, double height) {
        super(upperLeft, width, height);
        this.hitListeners = new ArrayList<>();
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this;
    }
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double newDx = currentVelocity.getDx();
        double newDy = currentVelocity.getDy();
        if (Math.abs(collisionPoint.getY() - this.getMinY()) < Point.COMPARISON_THRESHOLD
                || Math.abs(collisionPoint.getY() - this.getMaxY()) < Point.COMPARISON_THRESHOLD) {
            newDy = -newDy;
        }
        if (Math.abs(collisionPoint.getX() - this.getMinX()) < Point.COMPARISON_THRESHOLD
                || Math.abs(collisionPoint.getX() - this.getMaxX()) < Point.COMPARISON_THRESHOLD) {
            newDx = -newDx;
        }
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        return new Velocity(newDx, newDy);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void drawOn(DrawSurface surface) {
        super.drawOn(surface);
    }

    /**
     * Notify the GameObjects.Block that a certain time has passed (the frame time).
     */
    @Override
    public void timePassed() {
    }

    /**
     * Add the block to a game - as Interfaces.Sprite and as an Interfaces.Collidable.
     * @param game GameUtils.Game
     */
    public void addToGame(Game game) {
        game.addSprite(this);
        game.addCollidable(this);
    }

    /**
     * return true if the ball's color isn't the same as the block color.
     * @param ball Ball
     * @return Boolean
     */
    public boolean ballColorMatch(Ball ball) {
        return this.getColor().equals(ball.getColor());
    }

    /**
     * remove the block from a given Game.
     * @param game Game
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }

    @Override
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }

    @Override
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }

    /**
     * Notify all the hit listeners that a Hit happend.
     * @param hitter Ball
     */
    public void notifyHit(Ball hitter) {
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * Set and match a BlockRemover to the block.
     * @param blockRemover BlockRemover
     */
    public void setBlockRemover(BlockRemover blockRemover) {
        this.blockRemover = blockRemover;
        this.addHitListener(blockRemover);
    }
}
