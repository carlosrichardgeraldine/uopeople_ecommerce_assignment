package com.clock;

public class Main {

    static void main() {

        Clock clock = new Clock();

        // Background thread that updates time
        TimeUpdater updater = new TimeUpdater(clock);
        updater.setPriority(Thread.MIN_PRIORITY); // Lower priority

        // Foreground thread that displays time
        TimeDisplay display = new TimeDisplay(clock);
        display.setPriority(Thread.MAX_PRIORITY); // Higher priority

        // Start both threads
        updater.start();
        display.start();

        // Pause
        clock.pause();
    }
}
