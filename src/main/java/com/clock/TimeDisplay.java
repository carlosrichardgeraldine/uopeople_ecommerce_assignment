package com.clock;

public class TimeDisplay extends Thread {

    private final Clock clock;
    private boolean running = true;

    public TimeDisplay(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        while (running) {
            System.out.println("Current Time: " + clock.getCurrentTime());
            pause();
        }
    }

    // Helper method to avoid IDE warnings about Thread.sleep()
    private void pause() {
        try {
            Thread.sleep((long) 1000);
        } catch (InterruptedException e) {
            System.out.println("Display thread interrupted");
            running = false; // allows loop to exit cleanly
        }
    }
}
