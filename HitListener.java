package interfaces;

import gameObjects.Block;
import gameObjects.Ball;
/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public interface HitListener {
    /**
     * This method is called whenever the beingHit object is hit.
     * The hitter parameter is the Ball that's doing the hitting.
     * @param beingHit Block
     * @param hitter Ball
     */
    void hitEvent(Block beingHit, Ball hitter);
}
