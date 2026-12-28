package com.cts;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Department;
import com.cts.beans.Employee;

public class Main {

    public static void main(String[] args) {

	AnnotationConfigApplicationContext context = 
		new AnnotationConfigApplicationContext(AppConfig.class);
	
	Department dpt = context.getBean("dpt1", Department.class);
	
	System.out.println(dpt);
	dpt.display();
	
	context.close();
	
    }

}
