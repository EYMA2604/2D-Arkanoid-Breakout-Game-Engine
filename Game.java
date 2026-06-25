package gameUtils;

import geometry.Point;
import geometry.Velocity;
import interfaces.Collidable;
import interfaces.Sprite;
import gameObjects.Block;
import gameObjects.Ball;
import gameObjects.ScoreIndicator;
import gameObjects.Paddle;
import utils.Counter;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import biuoop.Sleeper;
import java.awt.Color;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Game {

    private final SpriteCollection sprites = new SpriteCollection();
    private final GameEnvironment environment = new GameEnvironment();
    private Counter blocksCounter = null;
    private Counter ballsCounter = null;
    private Counter scoreCounter = null;
    private BlockRemover blockRemover = null;
    private BallRemover ballsRemover = null;
    private ScoreTrackingListener scoreListener = null;
    private GUI gui = null;

    private static final Velocity PADDLE_VELOCITY = new Velocity(10, 0);
    private static final int FRAMES_PER_SECOND = 60;
    private static final int MILLISECONDS_PER_FRAME = 1000 / FRAMES_PER_SECOND;
    private static final int BLOCK_WIDTH = 50;
    private static final int BLOCKS_HEIGHT = 20;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BOUNDARY_SIZE = 15;
    private static final int STARTING_HEIGHT = 70;
    private static final int NUM_ROWS = 6;
    private static final int BLOCKS_IN_FIRST_ROW = 12;
    private static final int BALL_SIZE = 5;
    private static final Point BOARD_CENTER = new Point((double) WIDTH / 2, (double) HEIGHT / 2);
    private static final Color[] COLORS_ARRAY = new Color[]{Color.RED, Color.GREEN, Color.PINK,
            Color.DARK_GRAY, Color.CYAN, Color.MAGENTA, Color.yellow, Color.orange, Color.white};
    private static final int WIN_SCORE = 100;

    /**
     * Add collidable to the GameUtils.Game Environment.
     * @param c Interfaces.Collidable
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * Add sprite to the Interfaces.Sprite Collection.
     * @param s Interfaces.Sprite
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Remove collidable from the GameUtils.Game Environment.
     * @param c Interfaces.Collidable
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    /**
     * Remove sprite from the Interfaces.Sprite Collection.
     * @param s Interfaces.Sprite
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }


    /**
     * Initialize a new game: create the Blocks, the ball and the GameObjects.Paddle - and add them to the game.
     */
    public void initialize() {
        gui = new GUI("Arkanoid GameUtils.Game", WIDTH, HEIGHT);
        initializeCounters();
        initializeListeners();
        KeyboardSensor keyboard = gui.getKeyboardSensor();
        //creates the paddles
        this.paddlesCreator(keyboard);
        //creates the blocks - organized in rows
        blocksRowsCreator();
        //add 4 blocks as boundaries
        bordersToBlocks();
        //add the balls
        ballCreator(BOARD_CENTER, BALL_SIZE,
                new Velocity(0, -6), this.environment);
        ballCreator(new Point(BOARD_CENTER.getX() + 10, BOARD_CENTER.getY() - 20),
                BALL_SIZE, new Velocity(5, -3), this.environment);
        ScoreIndicator scoreIndicator = new ScoreIndicator(WIDTH, BOUNDARY_SIZE, scoreCounter);
        scoreIndicator.addToGame(this);
    }

    /**
     * Run the game -- start the animation loop.
     */
    public void run() {
        Sleeper sleeper = new Sleeper();
                while (!ballsCounter.isEmpty() && !blocksCounter.isEmpty()) {
            long startTime = System.currentTimeMillis(); // timing

            DrawSurface d = gui.getDrawSurface();

            drawBackground(d, WIDTH, HEIGHT, Color.BLUE);
            this.sprites.drawAllOn(d);
            gui.show(d);

            this.sprites.notifyAllTimePassed();

            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = MILLISECONDS_PER_FRAME - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
        gameEnd();
        gui.close();
    }
    /**
     * Creates GameObjects.Block for every boundary of the game and add them.
     */
    public void bordersToBlocks() {
        Block b1 = new Block(new Point(0, BOUNDARY_SIZE), Game.WIDTH, BOUNDARY_SIZE);
        Block b2 = new Block(new Point(0, Game.HEIGHT - BOUNDARY_SIZE), Game.WIDTH, BOUNDARY_SIZE);
        b2.addHitListener(this.ballsRemover);
        Block b3 = new Block(new Point(Game.WIDTH - BOUNDARY_SIZE, BOUNDARY_SIZE * 2),
                BOUNDARY_SIZE, Game.HEIGHT - BOUNDARY_SIZE);
        Block b4 = new Block(new Point(0, BOUNDARY_SIZE * 2), BOUNDARY_SIZE, Game.HEIGHT - BOUNDARY_SIZE);
        Block[] bounds = new Block[] {b1, b2, b3, b4};
        for (Block b : bounds) {
            b.setColor(Color.gray);
        }
        for (Block block : bounds) {
            block.addToGame(this);
        }
    }
    /**
     * Creates two matching paddles (their co-responded movement make a circular movement effect).
     * @param keyboard KeyBoardSensor
     */
    public void paddlesCreator(KeyboardSensor keyboard) {
        int actualGameWidth = WIDTH - (BOUNDARY_SIZE * 2);
        double pX1 = (double) WIDTH / 2 - BLOCK_WIDTH;
        Paddle paddle1 = new Paddle(new Point(pX1, (double) HEIGHT - (BOUNDARY_SIZE + BLOCKS_HEIGHT)),
                BLOCK_WIDTH * 2, BLOCKS_HEIGHT, actualGameWidth, keyboard, new Velocity(10, 0));
        paddle1.setColor(Color.ORANGE);
        paddle1.addToGame(this);
        Paddle paddle2 = new Paddle(new Point(pX1 - actualGameWidth,
                (double) HEIGHT - (BOUNDARY_SIZE + BLOCKS_HEIGHT)), BLOCK_WIDTH * 2,
                BLOCKS_HEIGHT, actualGameWidth, keyboard, PADDLE_VELOCITY);
        paddle2.setColor(Color.ORANGE);
        paddle2.addToGame(this);
    }

    /**
     * Creates a Block and add it to the game.
     * @param x double
     * @param y double
     * @param width int
     * @param height ont
     * @param color Color
     */
    private void blockCreator(double x, double y, int width, int height, Color color) {
        blocksCounter.increase(1);
        Block b = new Block(new Point(x, y), width, height);
        b.setColor(color);
        b.setBlockRemover(blockRemover);
        b.addHitListener(scoreListener);
        b.addToGame(this);
    }

    /**
     * Creates a Ball and add it to the game.
     * @param p point
     * @param radius int
     * @param v Velocity
     * @param env GameEnvironment
     */
    private void ballCreator(Point p, int radius, Velocity v, GameEnvironment env) {
        ballsCounter.increase(1);
        Ball b = new Ball(p, radius, Color.white, env);
        b.setVelocity(v);
        b.addToGame(this);
    }

    private void blocksRowsCreator() {
        for (int i = 0; i < NUM_ROWS; i++) {
            Color rowColor = COLORS_ARRAY[i % (COLORS_ARRAY.length - 1)];
            int blocksInCurrentRow = BLOCKS_IN_FIRST_ROW - i;
            for (int j = 0; j < blocksInCurrentRow; j++) {
                blockCreator(WIDTH - BOUNDARY_SIZE - (j + 1) * BLOCK_WIDTH,
                        STARTING_HEIGHT + (i * BLOCKS_HEIGHT), BLOCK_WIDTH,
                        BLOCKS_HEIGHT, rowColor);
            }
        }
    }

    private void drawBackground(DrawSurface d, int width, int height, Color color) {
        d.setColor(color);
        d.fillRectangle(0, 0, width, height);
    }

    private void initializeCounters() {
        blocksCounter = new Counter();
        ballsCounter = new Counter();
        scoreCounter = new Counter();
    }

    /**
     * must come after initializeCounters.
     */
    private void initializeListeners() {
        blockRemover = new BlockRemover(this, blocksCounter);
        ballsRemover = new BallRemover(this, ballsCounter);
        scoreListener = new ScoreTrackingListener(scoreCounter);
    }

    private void gameEnd() {
        if (blocksCounter.isEmpty()) {
            scoreCounter.increase(WIN_SCORE);
            System.out.println("You Win!\nYour score is: " + scoreCounter.getValue());
        }
        if (ballsCounter.isEmpty()) {
            System.out.println("Game over!\nYour score is: " + scoreCounter.getValue());
        }
    }
}
