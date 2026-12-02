package com.multithreading.thread;


public class UseThread {
	
	public static void main( String[] args ) {

		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		
		t1.start();
		t2.start();
		
	}

}
