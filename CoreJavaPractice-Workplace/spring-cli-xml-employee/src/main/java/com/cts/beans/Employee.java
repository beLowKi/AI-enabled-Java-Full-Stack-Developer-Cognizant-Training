package com.cts.beans;

import com.cts.Address;

public class Employee {

	private final int id;
	private final String name;
	private final double salary;
	private final Address address;

	public Employee( int id, String name, double salary, Address address ) {

		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.address = address;
		
	}


	@Override
	public String toString() {

		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", " + this.address + "]";

	}

}
