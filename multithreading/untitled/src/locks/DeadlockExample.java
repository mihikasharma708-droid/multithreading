package locks;

public class DeadlockExample {
    static Object lock1 = new Object();
    static Object lock2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 1 locked lock1");

                synchronized (lock2) {
                    System.out.println("Thread 1 locked lock2");
                }

            }

        });

        Thread t2 = new Thread(() -> {

            synchronized (lock2) {

                System.out.println("Thread 2 locked lock2");

                synchronized (lock1) {
                    System.out.println("Thread 2 locked lock1");
                }

            }

        });

        t1.start();
        t2.start();}
}
/*
A deadlock happens when two or more threads are waiting for each other forever, so none of them can continue execution.

Simple Idea

Two threads hold resources and wait for each other’s resource.

Example:

Thread A holds Lock 1 → waiting for Lock 2
Thread B holds Lock 2 → waiting for Lock 1

Both wait forever → deadlock.


4 Conditions Required for Deadlock

Deadlock occurs when all four are true:

Mutual Exclusion
Only one thread can use a resource at a time.

Hold and Wait
Thread holds one resource and waits for another.

No Preemption
Resource cannot be forcibly taken.

Circular Wait
Threads wait in a cycle.




How to Prevent Deadlock
1. Lock Ordering (Most Common)

Always acquire locks in the same order.

Thread 1 → lock1 → lock2
Thread 2 → lock1 → lock2

No circular wait.

2. Use tryLock()

Using ReentrantLock:

if(lock.tryLock()) {
   try{
      // critical section
   } finally{
      lock.unlock();
   }
}

Thread does not wait forever.

3. Timeout Locks
lock.tryLock(2, TimeUnit.SECONDS);

If lock not acquired → exit.

Real Life Example

Two people in a corridor:

Person A moves left
Person B moves left

Both block each other → nobody moves.

 */