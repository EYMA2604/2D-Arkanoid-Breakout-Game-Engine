package gameObjects;

import java.awt.Color;

import gameUtils.CollisionInfo;
import gameUtils.Game;
import gameUtils.GameEnvironment;
import geometry.Velocity;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;
import biuoop.DrawSurface;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-04-26
 */
public class Ball implements Sprite {
    private static final int MAX_RADIUS = 100;
    static final double EPSILON = 0.0001;
    private Color color;
    private Point center;
    private final int radius;
    private Velocity velocity;
    private final GameEnvironment environment;

    /**
     * @param center Geometry.Point
     * @param r int (radius)
     * @param color  Color
     * @param environment GameUtils.GameEnvironment
     */
    public Ball(Point center, int r, Color color, GameEnvironment environment) {
        this.center = new Point(center.getX(), center.getY());
        this.radius = Math.min(r, MAX_RADIUS);
        this.color = color;
        this.environment = environment;
    }
    /**
     * @return Geometry.Point
     */
    public Point getCenter() {
        return new Point(this.center.getX(), this.center.getY());
    }

    /**
     * @param x double
     * @param y double
     */
    private void setCenter(double x, double y) {
        this.center = new Point(x, y);
    }

    /**
     * return the radius.
     *
     * @return int
     */
    public int getSize() {
        return this.radius;
    }

    /**
     * @return Color
     */
    public Color getColor() {
        return new Color(this.color.getRGB());
    }

    /**
     * draw the ball on the given DrawSurface.
     * @param surface DrawSurface
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.getColor());
        int x = (int) Math.round(this.center.getX());
        int y = (int) Math.round(this.center.getY());
        surface.fillCircle(x, y, this.getSize());
        surface.setColor(Color.BLACK);
        surface.drawCircle(x, y, this.getSize());
    }

    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * @param v Geometry.Velocity
     */
    public void setVelocity(Velocity v) {
        this.velocity = new Velocity(v.getDx(), v.getDy());
    }

    /**
     * @param dx double
     * @param dy double
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * @return velocity
     */
    public Velocity getVelocity() {
        return new Velocity(this.velocity.getDx(), this.velocity.getDy());
    }

    /**
     * Move the ball according to his Geometry.Velocity.
     */
    public void moveOneStep() {
        getBallOutOfBlocks();
        Line trajectory = new Line(this.center, this.velocity.applyToPoint(this.center));
        CollisionInfo collision = this.environment.getClosestCollision(trajectory);
        if (collision == null) {
            this.setCenter(this.velocity.applyToPoint(this.center).getX(),
                    this.velocity.applyToPoint(this.center).getY());
        } else {
            int thresholdYSign = 0;
            int thresholdXSign = 0;
            if (collision.getAxis() == 0) {
                if (this.velocity.getDy() > 0) {
                    thresholdYSign = -1;
                } else {
                    thresholdYSign = 1;
                }
            } else if (collision.getAxis() == 1) {
                if (this.velocity.getDx() > 0) {
                    thresholdXSign = -1;
                } else {
                    thresholdXSign = 1;
                }
            }
            this.setCenter(collision.collisionPoint().getX()
                    + (EPSILON * thresholdXSign), collision.collisionPoint()
                    .getY() + (EPSILON * thresholdYSign));
            this.setVelocity(collision.getCollisionObject().
                    hit(this, collision.collisionPoint(), this.velocity));
        }
    }
    /**
     * If for some reason the ball get into GameObjects.Block ot paddle - we get him out of it manually.
     */
    public void getBallOutOfBlocks() {
        for (Collidable c : this.environment.getCollidableCollection()) {
            Rectangle rect = c.getCollisionRectangle();
            if (this.center.getX() >= rect.getMinX() && this.center.getX() <= rect.getMaxX()
                    && this.center.getY() >= rect.getMinY() && this.center.getY() <= rect.getMaxY()) {
                Point newC = getPointManually(rect);
                this.setCenter(newC.getX(), newC.getY());
            }
        }
    }
    /**
     * Return the point that the ball should be
     * if it gets stuck in side of a given rectangle.
     * @param rect Geometry.Rectangle
     * @return point
     */
    private Point getPointManually(Rectangle rect) {
        double x = this.center.getX();
        double y = this.center.getY();
        if (rect.getClass() == Paddle.class) {
            y = rect.getMinY() - radius - EPSILON;
        }
        if (rect.getClass() == Block.class) {
            if (this.velocity.getDy() > 0) {
                y = rect.getMinY() - this.radius - EPSILON;
            } else if (this.velocity.getDy() < 0) {
                y = rect.getMaxY() + this.radius + EPSILON;
            }
        }
        return new Point(x, y);
    }

    /**
     * Add collidable to the ball's game environment.
     * @param c Interfaces.Collidable
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * @return GameUtils.GameEnvironment
     */
    public GameEnvironment getEnvironment() {
        return new GameEnvironment(this.environment.getCollidableCollection());
    }

    /**
     * Add bal to a game as a sprite and connect it with the game environment.
     * @param game game
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }

    /**
     * Set a color to the Ball.
     * @param color Color
     */
    public void setColor(Color color) {
        if (color != null) {
            this.color = color;
        }
    }

    /**
     * Remove the ball from the game.
     * @param g Game
     */
    public void removeFromGame(Game g) {
        g.removeSprite(this);
    }
}


