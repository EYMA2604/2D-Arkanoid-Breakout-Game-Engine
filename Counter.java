package utils;

/**
 * @author EYAL MALCI
 * @version 1.6
 * @since 2026-05-14
 */
public class Counter {
    private int counter;

    /**
     * Constructor - sets a starting value of 0.
     */
    public Counter() {
        this.counter = 0;
    }
    /**
     * Constructor - sets a specific starting value.
     * @param amount int
     */
    public Counter(int amount) {
        this.counter = amount;
    }
    /**
     * Add number to current count.
     * @param number int
     */
    public void increase(int number) {
        this.counter += number;
    }

    /**
     * Subtract number from current count.
     * @param number int
     */
    public void decrease(int number) {
        this.counter -= number;
    }

    /**
     * Get current count.
     * @return int
     */
    public int getValue() {
        return this.counter;
    }

    /**
     * Return true if the counter value is 0 - false otherwise.
     * @return boolean
     */
    public boolean isEmpty() {
        return (getValue() == 0);
    }
}
