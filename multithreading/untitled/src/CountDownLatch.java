import java.util.concurrent.*;

class CountdownLatch {
    public static void main(String[] args) throws InterruptedException {
        int numberofservices=3;
        ExecutorService executorservice= Executors.newFixedThreadPool(3);
        CountDownLatch latch= new CountDownLatch(numberofservices);
        executorservice.submit(new DependentService(latch));
        executorservice.submit(new DependentService(latch));
        executorservice.submit(new DependentService(latch));
        latch.await();

        System.out.println("Main");
        executorservice.shutdown();

    }
//not reusable

}
class DependentService implements Callable<String>{
private  CountDownLatch latch = null;
public DependentService(CountDownLatch latch){
    this.latch=latch;
}
    @Override
    public String call() throws Exception {
    try{
        System.out.println(Thread.currentThread().getName()+" service started");
        Thread.sleep(2000);}
    finally {
        latch.countDown();
    }
        return "ok";
    }
}
