package com.clock;
import com.clock.Clock;
import com.clock.TimeDisplay;
import com.clock.TimeUpdater;

public class Main {

    public static void main(String[] args) {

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
    }
}
