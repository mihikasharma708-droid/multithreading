package ExecutorFramework;

import java.util.concurrent.*;

public class future2 {
    public static void main(String[] args) {

            ExecutorService executor= Executors.newSingleThreadExecutor();
            Future<Integer> submit = executor.submit(()->{
                Thread.sleep(2000);
                return 42;
            });
            Integer i=null;

        try {
            i=submit.get(1, TimeUnit.SECONDS);
            System.out.println(submit.isDone());
            System.out.println(i);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException | TimeoutException e) {
            throw new RuntimeException(e);
        }



            executor.shutdown();
    }

}
