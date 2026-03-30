package locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

//synchronized lock cannot disinguish between read and write operation which causes
//unnecessary blocking

//read and write allows threads to read resources concurrently  as long as no thread is writing the resorces
//it provides exclusive access to write operation
public class ReadWriteLCounter {
    private int count=0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

   private final Lock readlock=lock.readLock();
    private final Lock writelock=lock.writeLock();
    public void increment(){
        writelock.lock();
        try {
count++;
Thread.sleep(50);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            writelock.unlock();
        }
    }
    public int getcount(){
        readlock.lock();//multiple threads can acquire this lock
        try{
            return count;
        }finally {
            readlock.unlock();
        }

    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLCounter counter=new ReadWriteLCounter();
        Runnable readtask=new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName()+" read"+ counter.getcount());
                }
            }
        };
        Runnable writetask =new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    counter.increment();
                    System.out.println(Thread.currentThread().getName()+" incremented");
                }
            }
        };
        Thread writethread =new Thread(writetask);
        Thread readerThread1=new Thread(readtask);
        Thread readerThread2=new Thread(readtask);

        writethread.start();
        readerThread1.start();
        readerThread2.start();

        writethread.join();
        readerThread1.join();
        readerThread2.join();
        System.out.println("final count"+ counter.getcount());
    }

}/*This lock separates reading and writing.

Problem with normal locks

If 100 threads are reading, they still block each other.

Solution

ReadWriteLock allows:

many readers simultaneously

but only one writer

Example*/
