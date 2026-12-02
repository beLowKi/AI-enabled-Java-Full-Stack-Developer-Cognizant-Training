## What Is a Thread?

A path of execution inside a process. They all share a heap but have unique stacks. In Java, a Thread is in charge of running a Task. Multiple threads can be run concurrently.

### States of a Thread

| Name          | Description                     |
| ------------- | ------------------------------- |
| NEW           | created, not yet started        |
| BLOCKED       | waiting for a monitor lock      |
| WAITING       | wait(), join(), with no timeout |
| RUNNABLE      | ready or running on a CPU       |
| TIMED_WAITING | sleep(ms), wait(ms) join(ms)    |
| TERMINATED    | run() has finished              |

## Synchronization

This means only one thread can touch shared data at a time--all other threads must wait. In Java, the keyword is "synchronized".

## Thread Failures

### Deadlocks

This is when 2 or more threads hold locks for resources the other(s) needs and **all of them wait forever**. No lock can ever be released, so they program hangs forever.

### Livelocks

RUNNABLE and busy, high CPU usage, yet still no progress. Threads in the lock keep yielding to each other without any actually completing.

### Starvation

TODO

### The Producer-Consumer Problem

Happens when 2 concurrent processes manage a shared collection of resources--one as the producer, the other the consumer.

- Producers full a bounded buffer
- Consumers deplete the buffer
- If buffer is full, producers wait
- If buffer is empty, consumers wait
- Buffer access is synchronized; only 1 producer OR consumer can access it at once