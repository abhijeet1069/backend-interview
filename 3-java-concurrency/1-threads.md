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

## Monitor

A monitor is a synchronization mechanism that controls access to shared resources among
multiple threads.

Java monitors are reentrant.
A thread that already owns a monitor can acquire that same monitor again.

### The monitor : a conceptual lock associated with an object

```java
Object lock = new Object();

synchronized (lock) {
    // Critical section
}
```

When a thread enters the critical section, it must acquire the monitor associated with lock.
It provides important capabilities:

- Mutual exclusion : Only one thread can own monitor at a time
- Visibility : Unlocking and subsequently locking the same monitor establishes a happens-before 
	relationship.
- Coordination: Threads can use wait(), notify() and notifyAll() to coordinate their activities.

### How does Java use monitors?

There are three common ways to acquire an object's monitor.

1. Synchronized instance method

```java
class Counter {

    public synchronized void increment() {
        // Critical section
    }
}

//acquires lock on current object, equivalent to below
class Counter {

    public void increment() {
        synchronized (this) {
            // Critical section
        }
    }
}
```

2. Synchronized block

```java
//monitor belongs to lock, not necessarily the Counter instance 

class Counter {
    private final Object lock = new Object();
    public void increment() {
        synchronized (lock) {
            // Critical section
        }
    }
}
```

3. Static synchronized method

```java
class Counter {
    //acquires the monitor of the Counter.class object.
    public static synchronized void increment() {
        // Critical section
    }
}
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
public static void main(String[] args) {
	Thread t = new Thread(()->{
    System.out.println("hello world");
    });
	System.out.println(t.getState()); //NEW
}
```

### RUNNABLE

When you call start(), the thread becomes eligible for execution.

In Java, RUNNABLE includes both:

- ready to execute
- currently executing on the CPU

The OS scheduler decides when a thread actually gets CPU time.
There is no separate Java READY or RUNNING state. 

```java
public static void main(String[] args) {
	Thread worker = new Thread(()->{
		long sum = 0;
		for(int i = 0; i < 10_000_000; i++)
			sum += i;
	}, "worker-1"); //(runnable implementation, thread name)
		
	worker.start();
	//worker-1 state: RUNNABLE
	System.out.println(worker.getName()+" state: "+worker.getState());
}
```

### BLOCKED

A thread enters BLOCKED when it is waiting to acquire a monitor lock to enter a synchronized
block or method

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
[17:10:03.599] t1 ENTERED LOCK
[17:10:03.787] t1: TIMED_WAITING
[17:10:03.787] t2: BLOCKED
[17:10:05.607] t1 EXITING LOCK
[17:10:05.607] t2 ENTERED LOCK
[17:10:07.616] t2 EXITING LOCK
 * */

public class SimpleLockedExample {
	
	private static final Object LOCK = new Object();
	private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
	
	private static String now() {
        return LocalTime.now().format(FMT);
    }
	
	static void work() {
		synchronized(LOCK) {
			String me = Thread.currentThread().getName();
			try {
				System.out.println("[" + now() + "] " + me + " ENTERED LOCK");
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			} //hold the lock, whoever comes first
			System.out.println("[" + now() + "] " + me + " EXITING LOCK");
		}
	}
	
	public static void main(String[] args) throws InterruptedException{
		Thread t1 = new Thread(SimpleLockedExample::work,"t1");
		Thread t2 = new Thread(SimpleLockedExample::work,"t2");
		
		t1.start();
		Thread.sleep(100); //main sleeps for 100 sec
		t2.start();
		Thread.sleep(100);
		
		System.out.println("[" + now() + "] " +"t1: " + t1.getState()); // TIMED_WAITING
        System.out.println("[" + now() + "] " +"t2: " + t2.getState()); // BLOCKED

        t1.join();
        t2.join();
	}
}
```

### WAITING

A thread enters WAITING when it waits indefinitely for another thread to perform some action.

### TIMED_WAITING

A thread enters TIMED_WAITING when it waits for a specified duration.

### TERMINATED

A thread enters TERMINATED when its execution completes.