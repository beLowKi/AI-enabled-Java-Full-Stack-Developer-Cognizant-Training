package com.multithreading.synchronization;

public class BankAccount {

	private int balance = 10_000;


	synchronized public void deposit( int amount ) {

		System.out.println( Thread.currentThread().getName() + " is depositing " + amount );

		int newBalance = balance + amount;

		try {
			Thread.sleep( 1000 );
		} catch ( InterruptedException e ) {
			e.printStackTrace();
		}

		balance = newBalance;
		System.out.println( "Balance is equal to: " + balance );

	}
	
	
	synchronized public void withdraw(int amount) {
		System.out.println( Thread.currentThread().getName() + " is withdrawing " + amount );
		
		int newBalance = balance - amount;
		
		try {
			Thread.sleep(1000);
		} catch ( InterruptedException e ) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		balance = newBalance;
		System.out.println( "Balance is equal to: " + balance );
		
	}
	
	
	synchronized public void checkBalance() {
		System.out.println( "Final account balance is: " + balance );
	}

}
