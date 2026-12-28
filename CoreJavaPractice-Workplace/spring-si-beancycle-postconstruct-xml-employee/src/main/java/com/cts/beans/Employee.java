package com.cts.beans;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.*;

public class Employee implements InitializingBean, DisposableBean {

    private int id;
    private String name;
    private double salary;

    public Employee() {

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

    @Override
    public void afterPropertiesSet() throws Exception {
	System.out.println("After Property Set");

    }

    @Override
    public void destroy() throws Exception {
	System.out.println(" Close all Connection");
    }

}
