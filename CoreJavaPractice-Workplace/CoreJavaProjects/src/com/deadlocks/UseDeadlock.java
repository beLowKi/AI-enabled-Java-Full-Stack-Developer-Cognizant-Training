package com.deadlocks;

/**
 * AI-generated Deadlock demonstration.
 * 
 * Prompt Use:
 * 
 * Create a simple project to demonstrate a deadlock between 2 
 * Threads based on these requirements:
 * 
 * 		1) Create 2 Thread classes/instances that use print statements to 
 * 		display the progress of their task
 * 		
 * 		2) Create a driver class named UseDeadlock.java to create and start 
 * 		these Threads. Have a print statement after joining both threads to 
 * 		demonstrate that it's never reached because of the deadlock 
 * 		
 * 		3) Include descriptions of what is causing the deadlock and why the program hangs
 * 
 * 		4) You must only use basic Java concepts
 * 
 * 		5) Only create files inside of com.deadlocks
 * 
 * [Copilot output the following comment]
 *
 * Thread One locks Lock One and waits for Lock Two.
 * Thread Two locks Lock Two and waits for Lock One.
 * Neither thread can release its first lock because it is waiting for the
 * lock held by the other thread. This creates a circular wait, so both
 * threads remain blocked and the calls to join() never return.
 */
public class UseDeadlock {
    public static void main(String[] args) {
        Object lockOne = new Object();
        Object lockTwo = new Object();

        LockThreadOne threadOne = new LockThreadOne(lockOne, lockTwo);
        LockThreadTwo threadTwo = new LockThreadTwo(lockOne, lockTwo);

        System.out.println("Starting both threads...");
        threadOne.start();
        threadTwo.start();

        try {
            threadOne.join();
            threadTwo.join();
        } catch (InterruptedException e) {
            System.out.println("The main thread was interrupted");
        }

        // This statement is never reached because join() waits forever
        // while Thread One and Thread Two remain in the deadlock.
        System.out.println("Both threads joined successfully. Deadlock was avoided.");
    }
}
