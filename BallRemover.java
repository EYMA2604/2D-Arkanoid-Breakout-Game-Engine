package gameUtils;

import gameObjects.Ball;
import gameObjects.Block;
import interfaces.HitListener;
import utils.Counter;

/**
 * a BlockRemover is in charge of removing balls from the game, as well as keeping count
 * of the number of balls that remain.
 */

public class BallRemover implements HitListener {
    private final Game game;
    private final Counter remainingBalls;

    /**
     * Contructor.
     * @param game Game
     * @param remainingBlocks Counter
     */
    public BallRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBalls = remainingBlocks;
    }

    /**
     * Balls that touck the "floor" are being removed from the game.
     * @param beingHit Block
     * @param hitter Ball
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        remainingBalls.decrease(1);
    }
}
