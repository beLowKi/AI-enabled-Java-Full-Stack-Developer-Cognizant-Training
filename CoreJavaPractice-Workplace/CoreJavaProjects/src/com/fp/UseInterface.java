package com.fp;

public class UseInterface implements MyInterface {
	
	public static void main( String[] args ) {

		UseInterface ui = new UseInterface();
		System.out.println( ui.getInterestTotal() );
		ui.display();
		
		System.out.println( "Count is " + count );
		
		MyInterface.print();
	}
	
	
	@Override
	public double getInterestTotal() {
		return 5.5;

	}

//	@Override
//	public void display() {
//		System.out.println( "Welcome to CitiBank" );
//	}
	
}
