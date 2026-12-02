package com.multithreading.synchronization;

public class UseBank {

	public static void main( String[] args ) {

		BankAccount ba = new BankAccount();

		Thread t1 = new Thread( () -> ba.deposit( 5000 ), "Customer-1" );
		Thread t2 = new Thread( () -> ba.deposit( 2500 ), "Customer-2" );
		Thread t3 = new Thread( () -> ba.withdraw( 3000 ), "Customer-3" );

		t1.start();
		t2.start();
		t3.start();

		try {

			t1.join();
			t2.join();
			t3.join();

		} catch ( InterruptedException e ) {
			// TODO: handle exception
			e.printStackTrace();
		}

		ba.checkBalance();

	}

}
