package locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    private final Lock lock = new ReentrantLock();

    public void outerMethod() {
        lock.lock();
        try {
            System.out.println("Outer method");
            innerMethod();
        } finally {
            lock.unlock();
        }
    }

    public void innerMethod() {
        lock.lock();  // Reentrant lock allows same thread to acquire again
        try {
            System.out.println("Inner method");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantLockExample obj = new ReentrantLockExample();
        obj.outerMethod();
    }
}

/*What is a Reentrant Lock?

A reentrant lock allows the same thread to acquire the same lock multiple times without deadlocking.

Meaning:

If a thread already holds the lock

It can lock it again safely

It just needs to unlock the same number of times

Why is it called “Reentrant”?

Reentrant = Re-enter

A thread can re-enter the lock it already owns.

Example situation:

Method A acquires lock

Method A calls Method B

Method B also needs the same lock

Without reentrancy → deadlock

With reentrant lock → works fine*/