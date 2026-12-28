package com.cts;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cts.beans.Department;
import com.cts.beans.Employee;

@Configuration
public class AppConfig {
    
    @Bean
    public Employee emp1() {
	return new Employee(10, "Coffee Creamer", 999999.99);
    }
    
    @Bean
    public Employee emp2() {
	return new Employee(11, "Creamer Coffee", 80_000.99);
    }
    
    @Bean
    public Employee emp3() {
	return new Employee(1, "feeCof merCrea", 123456.99);
    }
    
    @Bean
    public Department dpt1() {
	final Department dpt = new Department();
	dpt.setId(1);
	dpt.setName("Sales");
	dpt.setEmployees(List.of(emp1(), emp2(), emp3()));
	return dpt;
    }
    
}
