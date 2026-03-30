package ExecutorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class EFfuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor= Executors.newSingleThreadExecutor();
        Future<Integer> submit = executor.submit(() -> 42);
        if(submit.isDone()){
            System.out.println("task completed");
        }
        System.out.println(submit.get());

        executor.shutdown();

    }
}
/*
What Your Code Does
ExecutorService executor = Executors.newSingleThreadExecutor();
Future<Integer> submit = executor.submit(() -> 42);

👉 You:

Create a single thread

Submit a task that returns 42

Get a Future representing the result
 */
/*
1. Future Lifecycle
Submitted → Running → Completed

Check state using:

future.isDone();
future.isCancelled();


✅ 2. Blocking vs Non-Blocking
Method      	Behavior
isDone()	   Non-blocking
get()	      Blocking
 */