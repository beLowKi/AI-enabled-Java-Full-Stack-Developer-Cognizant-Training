package com.cts;


import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Employee;


public class Main {

	public static void main( String[] args ) {

		ClassPathXmlApplicationContext context =
			new ClassPathXmlApplicationContext( "applicationContext.xml" );

		Employee employee = context.getBean( "emp1", Employee.class );
		System.out.println( employee );
		
		Employee employee2 = context.getBean( "emp1", Employee.class );
		System.out.println( employee2 );
		
	}

}
