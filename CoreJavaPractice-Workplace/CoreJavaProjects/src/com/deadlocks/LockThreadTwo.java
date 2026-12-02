package com.deadlocks;

/**
 * Demonstrates the second half of a circular lock dependency.
 * This thread holds lockTwo and then waits for lockOne.
 */
public class LockThreadTwo extends Thread {
    private Object lockOne;
    private Object lockTwo;

    public LockThreadTwo(Object lockOne, Object lockTwo) {
        this.lockOne = lockOne;
        this.lockTwo = lockTwo;
    }

    @Override
    public void run() {
        synchronized (lockTwo) {
            System.out.println("Thread Two acquired Lock Two");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Thread Two was interrupted");
            }

            System.out.println("Thread Two waiting for Lock One");
            synchronized (lockOne) {
                System.out.println("Thread Two acquired Lock One");
            }
        }

        System.out.println("Thread Two finished");
    }
}
