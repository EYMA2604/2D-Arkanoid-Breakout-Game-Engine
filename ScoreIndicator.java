package gameObjects;

import gameUtils.Game;
import geometry.Point;
import geometry.Rectangle;
import interfaces.Sprite;
import utils.Counter;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class ScoreIndicator implements Sprite {
    private final Rectangle rectangle;
    private final Counter scoreCounter;
    private static final int TEXT_SIZE = 15;
    private static final String TEXT = "Score: ";

    /**
     * Constructor.
     * @param width int
     * @param height int
     * @param scoreCounter Counter
     */
    public ScoreIndicator(int width, int height, Counter scoreCounter) {
        this.rectangle = new Rectangle(new Point(0, 0), width, height);
        this.scoreCounter = scoreCounter;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.lightGray);
        d.fillRectangle(0, 0, (int) rectangle.getWidth(), (int) rectangle.getHeight());
        d.setColor(Color.BLACK);
        d.drawText((int) rectangle.getWidth() / 2 - 30,
                13, TEXT + scoreCounter.getValue(), TEXT_SIZE);
    }
    /**{@inheritDoc}*/
    @Override
    public void timePassed() {

    }

    /**
     * Add the ScoreIndicator to the game.
     * @param game Game
     */
    public void addToGame(Game game) {
        game.addSprite(this);
    }
}
