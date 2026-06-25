package gameUtils;

import gameObjects.Ball;
import gameObjects.Block;
import interfaces.HitListener;
import utils.Counter;
/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class ScoreTrackingListener implements HitListener {
    private final Counter currentScore;
    private static final int BLOCK_HIT_SCORE = 5;
    private static final int WIN_SCORE = 100;

    /**
     * Constructor.
     * @param scoreCounter Counter
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }
    /**{@inheritDoc}*/
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(BLOCK_HIT_SCORE);
    }
}
