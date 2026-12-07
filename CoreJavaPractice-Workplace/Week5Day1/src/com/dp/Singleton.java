package com.dp;


public class Singleton {
	
	private static Singleton instance;
	
	public String message;
	
	private Singleton(String msg) {
		this.message = msg;
	}
	
	public static Singleton getInstance() {
		if (instance == null) {
			instance = new Singleton("This is the only instance");
		}
		
		return instance;
	}
	
	
	public void display() {
		System.out.println( this.message );
	}
	
}
