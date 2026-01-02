package uk.ac.mmu.efficiency.util;

public class Timer {

    private long startTime;

    /**
     * Starts the timer.
     */
    public void start() {
        startTime = System.nanoTime();
    }

    /**
     * Stops time and returns time.
     */
    public long stop() {
        return System.nanoTime() - startTime;
    }
}
