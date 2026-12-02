package com.optionals;


import java.util.Optional;


public class UseOptional {

	/**
	 * Demonstrates creating and checking Optional values. Shows a present value, an
	 * empty Optional, and a nullable value fallback.
	 *
	 * @param args command-line arguments passed to the program
	 */
	public static void main( String[] args ) {

		// Optional.of() creates an Optional containing a non-null value.
		Optional<String> name = Optional.of( "May or may not be null" );

		// toString() displays whether the Optional is populated or empty.
		System.out.println( name );

		// get() returns the contained value; it throws an exception if the Optional is
		// empty.
		System.out.println( name.get() );

		// isPresent() reports whether a value is contained in the Optional.
		System.out.println( "Is Present?: " + name.isPresent() );

		System.out.println();

		// Optional.empty() creates an Optional with no value.
		Optional<String> empty = Optional.empty();
		System.out.println( empty );

		// isPresent() returns false for an empty Optional.
		System.out.println( "Is Present?: " + empty.isPresent() );

		// isEmpty() returns true when no value is contained.
		System.out.println( "Is Empty?: " + empty.isEmpty() );
		
		System.out.println();
		String city = null;
		
		// Optional.ofNullable() creates an empty Optional if the value is null.
		Optional<String> cityOptional = Optional.ofNullable( city );
		
		// orElse() returns the fallback value when the Optional is empty.
		System.out.println( "City: " + cityOptional.orElse( "NO CITY" ) );

	}

}