package com.cts.customerqueue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * Prompts used:
 * 
 * You are a Java developer writing a Customer queue processor. 
 * Create a Customer class with the fields "id", "name", "phoneNumber", 
 * and "requestNumber". These fields must be private with getter and setter methods. 
 * This class must have 2 constructors: one default with no arguments, and another with all arguments.
 * 
 * Implement the driver class. It must take the number of Customers to process. 
 * Loop that many times, getting user input for all Customer fields. At the end of each loop, 
 * instantiate a Customer object and store it inside a "customers" Queue.
 * 
 * Before displaying the info of the processed Customer's, print the total number of requests.
 * 
 * Add explanatory comments on key features like the user-input loop and displaying instantiated Customers. 
 * Make sure to also explain the purpose of using a Queue.
 */
public class TestQueueAI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // A Queue preserves arrival order. LinkedList provides FIFO behavior,
        // so customers are processed in the same order in which they were entered.
        Queue<Customer> customers = new LinkedList<>();

        System.out.print("Enter number of customers to process: ");
        int numberOfCustomers = scanner.nextInt();

        // Repeat once for each customer to collect every field through user input.
        for (int i = 0; i < numberOfCustomers; i++) {
            System.out.println("Enter details for customer " + (i + 1) + ":");

            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Phone number: ");
            String phoneNumber = scanner.nextLine();

            System.out.print("Request number: ");
            int requestNumber = scanner.nextInt();
            scanner.nextLine();

            Customer customer = new Customer(id, name, phoneNumber, requestNumber);
            customers.add(customer);
        }

        scanner.close();
        
        int totalRequests = 0;
        for (Customer customer : customers) {
            totalRequests += customer.getRequestNumber();
        }

        System.out.println("Total number of requests: " + totalRequests);

        while (!customers.isEmpty()) {
            Customer customer = customers.remove();
            System.out.println("Processed customer: " + customer.getName()
                    + " (ID: " + customer.getId()
                    + ", Phone: " + customer.getPhoneNumber()
                    + ", Request: " + customer.getRequestNumber() + ")");
        }
    }
}