package com.cts.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Employee {

    private int id;
    private String name;
    private double salary;

    @Autowired
    private Address address;

    public Employee() {
	super();
    }

    public int getId() {

	return id;

    }

    public void setId(int id) {

	this.id = id;

    }

    public String getName() {

	return name;

    }

    public void setName(String name) {

	this.name = name;

    }

    public double getSalary() {

	return salary;

    }

    public void setSalary(double salary) {

	this.salary = salary;

    }

    public Address getAddress() {

	return address;

    }

    public void setAddress(Address address) {
	this.address = address;
    }

    public Employee(int id, String name, double salary, Address address) {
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
