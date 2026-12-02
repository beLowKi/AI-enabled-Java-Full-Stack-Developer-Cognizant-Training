package com.producerconsumer;

import java.util.Random;

/**
 * Produces random values and places them in the shared buffer.
 */
public class ProducerThread extends Thread {
    private final SharedBuffer buffer;
    private final Random random = new Random();

    public ProducerThread(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (true) {
            try {
                int value = random.nextInt(5) + 1;

                // Put waits here if the buffer is full.
                // Once a ConsumerThread removes an item, it calls notifyAll(),
                // allowing this producer to continue filling the next empty slot.
                buffer.put(value);

                Thread.sleep(1000); // Produce one item every second.
            } catch (InterruptedException exception) {
                interrupt();
                break;
            }
        }
    }
}

/**
 * A fixed-size, synchronized shared buffer used by both thread classes.
 * Integer[] is used directly so the producer fills a slot and the consumer
 * removes an item while access remains synchronized.
 */
class SharedBuffer {
    private final Integer[] buffer = new Integer[5];
    private int putIndex;
    private int takeIndex;
    private int itemCount;

    public synchronized void put(int value) throws InterruptedException {
        // Wait when every slot in the 5-item array is occupied.
        while (itemCount == buffer.length) {
            System.out.println("Buffer is full. Producer is waiting.");
            wait(); // Releases the lock until ConsumerThread calls notifyAll().
        }

        buffer[putIndex] = value;
        putIndex = (putIndex + 1) % buffer.length;
        itemCount++;
        System.out.println("Produced: " + value);

        // Wake the consumer, which may be waiting for at least one item.
        notifyAll();
    }

    public synchronized Integer take() throws InterruptedException {
        // Wait when the array has no items for the consumer to poll.
        while (itemCount == 0) {
            System.out.println("Buffer is empty. Consumer is waiting.");
            wait(); // Releases the lock until ProducerThread calls notifyAll().
        }

        Integer value = buffer[takeIndex];
        buffer[takeIndex] = null;
        takeIndex = (takeIndex + 1) % buffer.length;
        itemCount--;

        // Wake the producer, which may be waiting for an empty slot.
        notifyAll();
        return value;
    }
}
