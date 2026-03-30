package locks;
class sharedresource{
    private int data;
    private boolean hasdata;

    public synchronized void produce(int value){
while (hasdata){
  try {
      wait();
  }catch (Exception e){
      Thread.currentThread().interrupt();
  }
} data=value;
hasdata=true;
        System.out.println("Produced"+value);
notify();
    }
    public synchronized int consume(){
while (!hasdata){
    try {
        wait();
    }catch (Exception e){
        Thread.currentThread().interrupt();
    }
}
hasdata=false;
        System.out.println("Consumed value "+data);
notify();
return data;
    }

}
class Producer implements Runnable{


    private sharedresource resource;
    public Producer(sharedresource resource){
        this.resource=resource;
    }
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            resource.produce(i);


        }
    }
}
class Consumer implements Runnable{
    private sharedresource resource;
    public Consumer(sharedresource resource){
        this.resource=resource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int value=resource.consume();



        }
    }
}

public class threadcommunication {
    public static void main(String[] args) {
        sharedresource resource = new sharedresource();

        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        producerThread.start();
        consumerThread.start();
    }
    /*
    Thread Communication in Java means threads coordinating with each other to share data safely and work in order. It is used when one thread must wait for another thread to complete some work before continuing.

Instead of constantly checking a condition (which wastes CPU), Java allows threads to notify each other.

1️⃣ Why Thread Communication is Needed

Imagine two threads:

Producer Thread → produces data

Consumer Thread → consumes data

The consumer must wait if no data is available.

Without communication:

Consumer keeps checking again and again ❌ (CPU waste)

With thread communication:

Consumer waits

Producer notifies when data is ready ✅

2️⃣ Methods Used for Thread Communication

These methods belong to Java Object Class

Method	Purpose
wait()	Thread goes into waiting state
notify()	Wakes up one waiting thread
notifyAll()	Wakes up all waiting threads

These methods must be used inside synchronized blocks.
     */
}
