package com.cts.beans;

public class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee() {

    }

    public Employee(int id, String name, double salary) {
	super();
	this.id = id;
	this.name = name;
	this.salary = salary;
    }

    public void setId(int id) {

	this.id = id;

    }

    public void setName(String name) {

	this.name = name;

    }

    public void setSalary(double salary) {

	this.salary = salary;

    }

    public int getId() {

	return id;

    }

    public String getName() {

	return name;

    }

    public double getSalary() {

	return salary;

    }

//    public void myInitMethod() {
//	System.out.println("The bean is initialized");
//    }
//    
//    public void myDestroyMethod() {
//	System.out.println("The bean is destroyed");
//    }

    @PostConstruct
    public void myInitMethod() {
	// Called after properties have been set, custom init method,
	// before bean is ready to use
	System.out.println("Called after bean constructor");
    }

    @PreDestroy
    public void myDestroyMethod() {
	// Called before bean is destroyed, custom destroy method,
	// after bean is no longer in use
	System.out.println("Called before bean is destroyed");
    }

//    @Override
//    public String toString() {
//
//	return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
//
//    }

}
