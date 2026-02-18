package com.clock;

public class TimeDisplay extends Thread{

    private final Clock clock;

    public TimeDisplay(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Current Time: " + clock.getCurrentTime());

            try {
                Thread.sleep(1000); // Print every second
            } catch (InterruptedException e) {
                System.out.println("Display thread interrupted");
            }
        }
    }
}
