package org.example;

public class RunableObjectMulti  implements Runnable {

    /**
     * Runnable run call
     * this will be the logic that will be run once the thread starts
     */
    @Override
    public void run() {
        System.out.println("Starting thread");

        // For loop for 10
        for (int i = 10; i > 0; i--) {
            // Try catch due to unsafe code use with Thread.sleep()
            try {
                // Countdown that will be ran 10 times
                System.out.println("Countdown: " + i);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Upon loop run print out time is up and exit the program with code 0
            if (i == 1) {
                System.out.println("Time is up!");
                System.exit(0);
            }
        }
    }
}
