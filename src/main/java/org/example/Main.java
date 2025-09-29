package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Starting Threads");

        //  Additional Threads for multi threading behavior
        //  Thread-1 set for thread 0
        //  Thread-2 set for thread 1
        Thread thread = new Thread(new RunableObjectMulti());
        Thread thread2 = new Thread(new RunableObjectMulti());

        // call to start threads
        thread.start();
        thread2.start();

        scanner.close();
    }
}