# Java Concurrency

## Process vs Threads

### Process

A process is an instance of a program that is currently executing.
A process has its own virtual address space and operating system managed resources.

A process typically contains:

- Program code (text segment)
- Data segment (global and static data)
- Heap
- One or more threads
- Open file descriptors and other OS resources

```text
//process memory layout
+--------------------------------+
|         Process                |
|                                |
|  +--------------------------+  |
|  |       Code Segment       |  |
|  +--------------------------+  |
|  |       Data Segment       |  |
|  +--------------------------+  |
|  |          Heap            |  |
|  |                          |  |
|  +--------------------------+  |
|                                |
|  +--------------------------+  |
|  |          Threads         |  |
|  |                          |  |
|  |  Thread 1                |  |
|  |  - Stack                 |  |
|  |  - Registers             |  |
|  |                          |  |
|  |  Thread 2                |  |
|  |  - Stack                 |  |
|  |  - Registers             |  |
|  |                          |  |
|  +--------------------------+  |
+--------------------------------+
```

### Thread

A thread is an independent execution path within a process.
A process can have multiple threads.

Each thread has its own:

- Stack
- Program counter
- CPU register state
- Execution state

Threads belonging to the same process share resources such as:

- Heap memory
- Code
- Global/static data
- Process level resources

## Concurrency vs Parallelism

### Concurrency

Multiple tasks make progress during overlapping periods.

```text
Time --->

Task A:  A A     A A
Task B:      B B     B B
```

### Parallelism

Multiple tasks execute at the same time, typically on different CPU cores.

```text
Time --->

Core 1:  A A A A A A
Core 2:  B B B B B B
```

## Volatile

```java
/**
Worker started
Main thread set running to false
//program hangs
 * 
*/
public class VolatileDemo {
    // private static volatile boolean running = true; //fixes the program
	private static boolean running = true;
	public static void main(String[] args) throws InterruptedException {
		Thread worker = new Thread(()->{
			System.out.println("Worker started");
			long count = 0;
			while(running) {
				count++;
			}
			System.out.println("Worker stopped! Count: "+count);
		});
		
		worker.start();
		Thread.sleep(1000); //main sleeps, worker spins for a second
		System.out.println("Main thread set running to false");
		running = false;
		
		worker.join();
		System.out.println("Done");
	}
}
```

### What volatile actually is

volatile is a memory model contract between you and the compiler/runtime - not a lock.
In Java, it tells the Java Memory Model (JMM) that every single read and write of that 
field must be visible and consistently ordered across threads, preventing optimizations 
that hide updates from other threads.

### Why non volatile-variables break

Even for a static field (one variable in memory), two things cause threads to miss updates:

- Compiler / JIT hoisting: If a thread's loop doesn't appear to modify a flag, 
the JIT compiler can hoist the read into a CPU register and effectively turn while (running) 
into while (true).   

- CPU caches & store buffers: Modern cores cache 64-byte cache lines in L1/L2/L3 for speed 
(~1 ns vs. ~60–100 ns for RAM). Writes sit briefly in store buffers before cache coherency 
protocols (like MESI) invalidate other cores' copies.

### What volatile guarantees

- Visibility: A write to a volatile field is visible to any subsequent read of that 
same field by another thread.  

- Ordering (happens-before): A volatile write happens-before every subsequent read 
of that same field. Any normal writes made by the writer thread before the volatile 
write become visible to the reader thread after it sees the updated volatile value.   

- No stale-read hoisting: Prevents the JIT from pinning the field in a register across 
loop iterations. 

### What volatile does not do

- No compound atomicity: Read-modify-write operations like count++ or running = !running 
are still three separate steps (read → modify → write). Two threads can interleave and 
overwrite each other's updates.

- No mutual exclusion: Threads do not block or queue up.

- No multi-variable invariants: It cannot keep two separate fields consistent together—use 
a lock or publish an immutable snapshot object via a single volatile reference.


## Thread lifecycle in Java

### NEW

A thread enters new when its Thread object has been created but start() has not
been called.

```java
public class ThreadExample {
	public static void main(String[] args) {
		Thread t = new Thread(()->{
            System.out.println("hello world");
                });
		System.out.println(t.getState()); //NEW
	}
}
```

### RUNNABLE

When you call start(), the thread becomes eligible for execution.

In Java, RUNNABLE includes both:

- ready to execute
- currently executing on the CPU

The OS scheduler decides when a thread actually gets CPU time.
There is no separate Java READY or RUNNING state. 

### BLOCKED
### WAITING
### TIMED_WAITING
### TERMINATED