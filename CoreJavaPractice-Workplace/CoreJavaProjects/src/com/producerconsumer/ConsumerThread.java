package com.producerconsumer;

/**
 * Polls the shared buffer and prints one value every 1.5 seconds.
 */
public class ConsumerThread extends Thread {
    private final SharedBuffer buffer;

    public ConsumerThread(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // take() waits here when the buffer is empty.
                // The ProducerThread is the partner that wakes it after
                // placing a value into the shared Integer array.
                Integer value = buffer.take();
                System.out.println("Consumed: " + value);

                Thread.sleep(1500); // Poll one item every 1.5 seconds.
            } catch (InterruptedException exception) {
                interrupt();
                break;
            }
        }
    }
}
