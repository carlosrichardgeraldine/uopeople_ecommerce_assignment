package com.clock;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Clock {

    private String currentTime;

    // Formatter for readable date and time
    private final SimpleDateFormat formatter =
            new SimpleDateFormat("HH:mm:ss dd-MM-yyyy");

    //Continuously updates the current time every second.
    public void updateTime() {
        while (true) {
            synchronized (this) {
                currentTime = formatter.format(new Date());
            }

            try {
                Thread.sleep(1000); // Update every second
            } catch (InterruptedException e) {
                System.out.println("Time update thread interrupted");
            }
        }
    }

    //Returns the most recently updated time.
    public synchronized String getCurrentTime() {
        return currentTime;
    }

}
