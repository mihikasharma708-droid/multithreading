package locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnfairlockExample {
    private final Lock unfairlock=new ReentrantLock();
    public void accessResources(){
try{
    System.out.println(Thread.currentThread().getName()+" acqiuired the lock");
    Thread.sleep(1000);
}catch (InterruptedException e){
    Thread.currentThread().interrupt();
}finally {
    unfairlock.unlock();
    System.out.println(Thread.currentThread().getName()+" lock released");
}
    }

    public static void main(String[] args) {
        UnfairlockExample example=new UnfairlockExample();
        Runnable task=new Runnable() {
            @Override
            public void run() {
                example.accessResources();
            }
        };
        Thread thread1=new Thread(task," Thread1");
        Thread thread2=new Thread(task," Thread2");
        Thread thread3=new Thread(task," Thread3");

        thread1.start();
        thread2.start();
        thread3.start();

    }//o/p comes in arbitary manner
    /*nfair locking means that threads do not get the lock in the order they requested it. A thread that just arrived can “jump ahead” and acquire the lock before older waiting threads.

In Java this behavior is the default for ReentrantLock.

Simple Idea

Suppose 3 threads want a lock.

Order of request:

Thread A → Thread B → Thread C

With unfair locking, the execution might be:

Thread A → Thread C → Thread B

Thread C jumps ahead of B.

This is why it is called unfair.

Why Java Uses Unfair Locking by Default

Unfair locks are faster.

Reason:

When a lock becomes free, the current running thread can grab it immediately

JVM does not wake up queued threads

This reduces context switching and improves performance.*/

}
