package locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessExample {
    private final Lock lock=new ReentrantLock(true);
    public void accessResources(){
        try{
            System.out.println(Thread.currentThread().getName()+" acqiuired the lock");
            Thread.sleep(1000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }finally {
            lock.unlock();
            System.out.println(Thread.currentThread().getName()+" lock released");
        }
    }

    public static void main(String[] args) {
        FairnessExample example=new FairnessExample();
        Runnable task=new Runnable() {
            @Override
            public void run() {
                example.accessResources();
            }
        };
        Thread thread1=new Thread(task," Thread1");
        Thread thread2=new Thread(task," Thread2");
        Thread thread3=new Thread(task," Thread3");
try {
    thread1.start();
    Thread.sleep(50);
    thread2.start();
    Thread.sleep(50);
    thread3.start();
} catch (Exception e) {

}
    }//o/p comes in arbitary manner
//if fairness is not provided sytarvation will occur

    /*Fair locking means that threads acquire the lock in the order they requested it (FIFO).
The thread that waits the longest gets the lock first.

In Java, fair locking can be enabled in ReentrantLock.

Simple Idea

Suppose three threads request a lock in this order:

Thread A → Thread B → Thread C

With fair locking, the execution will be:

Thread A → Thread B → Thread C

No thread can jump ahead.

     */
}

/*How to Enable Fair Locking in Java

By default locks are unfair.
To make them fair, pass true to the constructor.

import java.util.concurrent.locks.ReentrantLock;

ReentrantLock lock = new ReentrantLock(true);

Here:

true → fair lock

false (default) → unfair lock*/
