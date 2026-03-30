package ExecutorFramework;

import java.util.concurrent.*;

public class future3 {
    public static void main(String[] args) {
        ExecutorService executor= Executors.newSingleThreadExecutor();
        Future<Integer> submit = executor.submit(()->{
            Thread.sleep(2000);
            System.out.println("hello");
            return 42;
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("execption "+e);
        }
        submit.cancel(false);
        System.out.println(submit.isCancelled());
        System.out.println(submit.isDone());



        executor.shutdown();
    }
}
