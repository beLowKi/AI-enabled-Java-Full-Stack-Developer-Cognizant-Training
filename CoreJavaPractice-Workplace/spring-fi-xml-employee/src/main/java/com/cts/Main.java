package com.cts;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.beans.Employee;

public class Main {

    public static void main(String[] args) {

	ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

	Employee employee = context.getBean("employee", Employee.class);
	System.out.println(employee);

    }

}
