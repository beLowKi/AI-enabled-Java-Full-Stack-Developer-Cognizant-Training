package com.multithreading.runnable;


public class UseRunnable {
	
	public static void main( String[] args ) {

		Thread t1 = new Thread(new MyRunnable(), "Task 1");
		Thread t2 = new Thread(new MyRunnable(), "Task 2");
		
		t1.start();
		
		
		// Wait until the thread enters TIMED_WAITING
        while (t1.getState() != Thread.State.TIMED_WAITING) {
            try {
				Thread.sleep(10);
			} catch ( InterruptedException e ) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }


        // TIMED_WAITING state
        System.out.println("While thread is sleeping: "
                + t1.getState());
		
		
//		try {
//			t1.join();
//		} catch ( InterruptedException e ) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		t2.start();
		
	}
	
}
