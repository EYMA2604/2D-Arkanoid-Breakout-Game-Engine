package gameUtils;

import interfaces.Sprite;
import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class SpriteCollection {
    private final List<Sprite> spritesCollection = new ArrayList<>();
    /**
     * Add sprite to the Interfaces.Sprite Collection.
     * @param s Interfaces.Sprite
     */
    public void addSprite(Sprite s) {
        this.spritesCollection.add(s);
    }

    /**
     * Remove sprite from the Interfaces.Sprite Collection.
     * @param s Interfaces.Sprite
     */
    public void removeSprite(Sprite s) {
        this.spritesCollection.remove(s);
    }

    /**
     * call timePassed() on all sprites.
     */
    public void notifyAllTimePassed() {
        List<Sprite> spriteList = new ArrayList<>(this.spritesCollection);
        for (Sprite s : spriteList) {
            s.timePassed();
        }
    }

    /**
     * Call drawOn() on all sprites.
     * @param d DrawSurface
     */
    public void drawAllOn(DrawSurface d) {
        List<Sprite> spriteList = new ArrayList<>(this.spritesCollection);
        for (Sprite s : spriteList) {
            s.drawOn(d);
        }
    }
}