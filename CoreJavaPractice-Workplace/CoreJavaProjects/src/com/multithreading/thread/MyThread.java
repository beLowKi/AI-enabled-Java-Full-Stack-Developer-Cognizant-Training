package com.multithreading.thread;

public class MyThread extends Thread {

	// Run method contains the business logic to be executed by thread
	@Override
	public void run() {

		for ( int i = 1; i <= 5; i++ ) {
			System.out.println( Thread.currentThread().getName() + ": " + i );

			try {
				Thread.sleep( 500 );
			} catch ( InterruptedException e ) {
				System.err.println( Thread.currentThread().getName() + " interrupted" );
				return;
			}

		}

	}

}
