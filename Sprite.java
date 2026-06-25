package interfaces;

import biuoop.DrawSurface;
/**
 * Every sprite should implement this interface.
 */
public interface Sprite {
    /**
     * draw the sprite to the screen.
     * @param d DrawSurface
     */
    void drawOn(DrawSurface d);
    /**
     * notify the sprite that time has passed.
     */
    void timePassed();
}