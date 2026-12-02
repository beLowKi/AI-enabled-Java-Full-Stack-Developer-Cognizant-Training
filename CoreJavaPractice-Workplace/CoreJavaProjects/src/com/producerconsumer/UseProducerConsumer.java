package com.producerconsumer;

/**
 * AI-generated project to demonstrate Producer-Consumer relationship in multi-threading
 * 
 * Prompt Used:
 * 
 * Create a simple Java project to demonstrate a multi-threaded Producer-Consumer 
 * relationship based on the following requirements:
 * 
 * 		1) Create 2 Thread classes, one ProducerThread and one ConsumerThread
 * 
 * 		2) Ensure both Thread classes refer to the same, synchronized Integer 
 * 		array with a fixed size of 5
 * 
 * 		3) ProducerThread must fill the next empty slot within the shared buffer 
 * 		with a random int between [1,5] every second. If there are no slots, 
 * 		it must wait until one becomes available
 * 
 * 		4) ConsumerThread must poll the shared buffer and print the result 
 * 		every 1.5 seconds. If the buffer is empty, it must wait until there is 
 * 		at least 1 item in the queue.
 * 
 * 		5) Include comments explaining the relationship between ProducerThread 
 * 		and ConsumerThread and where they're waiting on the other
 * 
 * 		6) Create a driver class named UseProducerConsumer.java to 
 * 		showcase the relationship
 * 
 * 		7) You must only use beginner to intermediate Java concepts
 * 
 * 		8) Only create files inside of com.producerconsumer
 * 
 * [Copilot generated the follow comment]
 * 
 * Driver class that starts both sides of the producer-consumer relationship.
 */
public class UseProducerConsumer {
    public static void main(String[] args) {
        // Both threads receive this one synchronized buffer.
        SharedBuffer buffer = new SharedBuffer();

        ProducerThread producer = new ProducerThread(buffer);
        ConsumerThread consumer = new ConsumerThread(buffer);

        System.out.println("Starting Producer-Consumer demonstration...");
        producer.start();
        consumer.start();

        // The threads run continuously to demonstrate waiting and notification.
    }
}
