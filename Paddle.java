package gameObjects;

import gameUtils.Game;
import geometry.Velocity;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Collidable;
import interfaces.Sprite;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Paddle extends Rectangle implements Sprite, Collidable {
    private final int paddleWidth;
    private final int paddleHeight;
    private final int gameWidth;
    private final biuoop.KeyboardSensor keyboard;
    private final Velocity velocity;

    /**
     * Constructor.
     * @param p Geometry.Point (where the GameObjects.Paddle will create)
     * @param width int (the width of the paddle)
     * @param height int (the height of the paddle)
     * @param gameWidth int (the width of the game surface)
     * @param keyboard KeyBoardSensor
     * @param v Geometry.Velocity
     */
    public Paddle(Point p, int width, int height, int gameWidth,
                  KeyboardSensor keyboard, Velocity v) {
        super(p, width, height);
        this.paddleWidth = width;
        this.paddleHeight = height;
        this.gameWidth = gameWidth;
        this.keyboard = keyboard;
        this.velocity = new Velocity(Math.abs(v.getDx()), -(Math.abs(v.getDy())));
    }

    /**
     * Constructor 2 - Use when I care only about its Rectangular characteristics.
     * @param p Geometry.Point
     * @param width int
     * @param height int
     */
    public Paddle(Point p, int width, int height) {
        super(p, width, height);
        this.paddleWidth = width;
        this.paddleHeight = height;
        this.gameWidth = 0;
        this.keyboard = null;
        this.velocity = null;
    }
    /**
     * move the paddle right (if cross the boundary - pop in the other side).
     */
    public void moveLeft() {
            this.setUpperLeft(new Point(this.getUpperLeft().getX() - velocity.getDx(),
                    this.getUpperLeft().getY()));
    }
    /**
     * move the paddle left (if cross the boundary - pop in the other side).
     */
    public void moveRight() {
            this.setUpperLeft(new Point(this.getUpperLeft().getX() + this.velocity.getDx(),
                    this.getUpperLeft().getY()));
    }
    // Interfaces.Sprite
    /**
     * When the time is passed if Left or Right key is pressed - move in that direction.
     */
    public void timePassed() {
        if (this.keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            this.moveLeft();
        } else if (this.keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            this.moveRight();
        }
        double x = this.getUpperLeft().getX();
        if (x > (gameWidth * 2) - paddleWidth) {
            this.setUpperLeft(new Point(x - (gameWidth * 2), this.getUpperLeft().getY()));
        } else if (x < -paddleWidth) {
            this.setUpperLeft(new Point((gameWidth * 2) + x, this.getUpperLeft().getY()));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void drawOn(DrawSurface surface) {
        super.drawOn(surface);
    }

    // Interfaces.Collidable
    /**
     * Return the Geometry.Rectangle Shape of the GameObjects.Paddle.
     * @return Geometry.Rectangle
     */
    public Rectangle getCollisionRectangle() {
        return new Paddle(this.getUpperLeft(), this.paddleWidth, this.paddleHeight);
    }

    /**
     * Calculate the new velocity after a collision with a ball.
     * @param hitter Ball
     * @param collisionPoint point
     * @param currentVelocity Geometry.Velocity
     * @return Geometry.Velocity
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (this.axisIntersection(collisionPoint) == 0) {
            if (collisionPoint.getY() <= this.getMaxY() - Point.COMPARISON_THRESHOLD) {
                int speed = Velocity.toSpeed(currentVelocity);
                int angle = getAngle(collisionPoint);
                return Velocity.fromAngleAndSpeed(angle, speed);
            } else {
                return new Velocity(currentVelocity.getDx(), (currentVelocity.getDy()) * -1);
            }
        } else if (this.axisIntersection(collisionPoint) == 1) {
            return new Velocity(currentVelocity.getDx() * -1, currentVelocity.getDy());
        } else {
            return new Velocity(currentVelocity.getDx(), currentVelocity.getDy());
        }
    }

    private int getAngle(Point collisionPoint) {
        int angle;
        if ((collisionPoint.getX() - this.getMinX()) < (double) this.paddleWidth / 5) {
            angle = 300;
        } else if ((collisionPoint.getX() - this.getMinX()) < 2 * ((double) this.paddleWidth / 5)) {
            angle = 330;
        } else if ((collisionPoint.getX() - this.getMinX()) < 3 * ((double) this.paddleWidth / 5)) {
            angle = 0;
        } else if ((collisionPoint.getX() - this.getMinX()) < 4 * ((double) this.paddleWidth / 5)) {
            angle = 30;
        } else {
            angle = 60;
        }
        return angle;
    }

    /**
     * Add the paddle to a game.
     * @param g GameUtils.Game
     */
    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }
}