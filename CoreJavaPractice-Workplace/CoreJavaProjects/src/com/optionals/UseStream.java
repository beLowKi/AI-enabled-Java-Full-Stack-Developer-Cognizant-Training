package com.optionals;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class UseStream {

	public static void main( String[] args ) {

		ArrayList<String> memberName = new ArrayList<>();
		memberName.add( "May" );
		memberName.add( "Michael" );
		memberName.add( "Marth" );
		memberName.add( "Carl" );
		memberName.add( "Sam" );
		memberName.add( "Sam" );
		memberName.add( "Rebecca" );
		memberName.add( "Rebecca" );
		memberName.add( "Rebecca" );
		memberName.add( "Bob" );

		memberName.stream()
			.filter( s -> s.startsWith( "M" ) )
			.map( String::toUpperCase )
			.sorted()
			.forEach( System.out::println );

		List<String> result =
			memberName.stream().sorted().map( String::toUpperCase ).collect( Collectors.toList() );

		System.out.println( result );

		boolean matchToResult = memberName.stream().anyMatch( s -> s.startsWith( "Ma" ) );
		System.out.println( "\nThere's a name beginning with 'Ma': " + matchToResult );

		long total = memberName.stream().filter( s -> s.toUpperCase().startsWith( "R" ) ).count();
		System.out.println( "Total names starting with 'R': " + total );

		System.out.println();
		memberName.stream().distinct().forEach( System.out::println );
		
		System.out.println(  );
		memberName.stream().skip(3).limit(2).forEach( System.out::println );
		
	}

}
