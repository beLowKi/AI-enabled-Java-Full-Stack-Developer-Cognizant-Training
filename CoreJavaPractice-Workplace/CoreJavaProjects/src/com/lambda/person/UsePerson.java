package com.lambda.person;


import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public class UsePerson {

	public static void main( String[] args ) {

		List<Person> personList = Arrays.asList(
			new Person( " Sams", "DSouza", 21 ),
			new Person( " Marry", "James", 22 ),
			new Person( " Maggi", "Rouf", 23 ) );

		System.out.println( "Without lambda" );

		for ( Person person : personList ) {
			System.out.println( person );
		}

		System.out.println( "\nWith Lambda" );
		personList.forEach( ( x ) -> System.out.println( x.getFirstName() + " " + x.getAge() ) );

		System.out.println( "\nWith function reference" );
		personList.forEach( System.out::println );

	}

}
