package com.cts;


import java.util.HashMap;
import java.util.Map;


public class TestPhonebook {

	public static void main( String[] args ) {

		Map<String, String> pb = new HashMap<>();
		pb.put( "Kevin", "123-345-6789" );
		pb.put( "Jenny", "111-111-1111" );
		pb.put( "Karly", "222-222-2222" );
		pb.put( "Bob", "333-333-3333" );
		System.out.println( pb );

		System.out.println( "\nBob's number is: " + pb.get( "Bob" ) );
		System.out.println( "Jenny's number is: " + pb.get( "Jenny" ) );

		if ( pb.containsKey( "Karly" ) ) {
			System.out.println( "Karly's phone number is: " + pb.get( "Karly" ) );
		} else {
			System.out.println( "Requested entry doesn't exist" );
		}

		System.out.println();

		for ( String key : pb.keySet() ) {
			System.out.println( key + " -> " + pb.get( key ) );
		}

		System.out.println();

		for ( String val : pb.values() ) {
			System.out.println( val );
		}

		System.out.println();

		for ( Map.Entry<String, String> entry : pb.entrySet() ) {
			System.out.println( entry.getKey() + " => " + entry.getValue() );
		}

	}

}
