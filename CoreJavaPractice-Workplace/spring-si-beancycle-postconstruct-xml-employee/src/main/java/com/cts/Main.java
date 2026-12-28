package com.cts;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Employee;

public class Main {

    public static void main(String[] args) {

	ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
	
	// Prototype scope: Spring container creates a new instance 
	// of the bean each time it is requested.
	Employee employee = context.getBean("emp1", Employee.class);
	System.out.println(employee);

	Employee employee2 = context.getBean("emp1", Employee.class);
	System.out.println(employee2);
	
	// Singleton scope: Spring container creates only one instance of the 
	// bean and returns the same instance each time it is requested.
	System.out.println();
	
	Employee employee3 = context.getBean("emp2", Employee.class);
	System.out.println(employee3);

	Employee employee4 = context.getBean("emp2", Employee.class);
	System.out.println(employee4);
	
	context.close();

    }

}
