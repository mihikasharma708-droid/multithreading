import java.util.concurrent.*;

public class CyclicBarrierExample {
    public static void main(String[] args) throws InterruptedException {

        int numberofservices = 3;

        ExecutorService executorservice = Executors.newFixedThreadPool(3);

        CyclicBarrier barrier = new CyclicBarrier(numberofservices);

        executorservice.submit(new DependentServices(barrier));
        executorservice.submit(new DependentServices(barrier));
        executorservice.submit(new DependentServices(barrier));

        System.out.println("Main");

        executorservice.shutdown();
    }
}

class DependentServices implements Callable<String> {

    private final CyclicBarrier barrier;

    public DependentServices(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    @Override
    public String call() throws Exception {

        System.out.println(Thread.currentThread().getName() + " service started");

        Thread.sleep(1000);

        System.out.println(Thread.currentThread().getName() + " is waiting for barrier");

        barrier.await();

        System.out.println(Thread.currentThread().getName() + " crossed barrier");

        return "ok";
    }
}