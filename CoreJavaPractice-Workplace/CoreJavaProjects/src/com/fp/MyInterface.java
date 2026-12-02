package com.fp;

@FunctionalInterface
public interface MyInterface {
	
	// implicitly public static final
	int count = 10;
	
	static final double INTEREST_CAP = 100.99;
	static final String DISPLAY_STR = "I am a default method in MyInterface";
	
	public double getInterestTotal();
	
	default void display() {
		System.out.println( DISPLAY_STR );
	}
	
	static void print() {
		System.out.println( "Hey, I'm printing here!" );
	};
	
}
