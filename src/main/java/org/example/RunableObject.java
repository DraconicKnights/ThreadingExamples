package org.example;

public class RunableObject implements Runnable{

    @Override
    public void run() {
        System.out.println("Starting thread");
        for (int i = 10; i > 0; i--) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (i == 1) {
                System.out.println("Time is up!");
                System.exit(0);
            }
        }
    }
}
