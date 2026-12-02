package com.deadlocks;

/**
 * Demonstrates the first half of a circular lock dependency.
 * This thread holds lockOne and then waits for lockTwo.
 */
public class LockThreadOne extends Thread {
    private Object lockOne;
    private Object lockTwo;

    public LockThreadOne(Object lockOne, Object lockTwo) {
        this.lockOne = lockOne;
        this.lockTwo = lockTwo;
    }

    @Override
    public void run() {
        synchronized (lockOne) {
            System.out.println("Thread One acquired Lock One");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Thread One was interrupted");
            }

            System.out.println("Thread One waiting for Lock Two");
            synchronized (lockTwo) {
                System.out.println("Thread One acquired Lock Two");
            }
        }

        System.out.println("Thread One finished");
    }
}
