package ExecutorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class invokeany {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        Callable<Integer> callable1=()->{
            Thread.sleep(1000);
            System.out.println("task1");
            return 1;
        };
        Callable<Integer> callable2=()->{
            Thread.sleep(1000);
            System.out.println("task2");
            return 2;
        };
        Callable<Integer> callable3=()->{
            Thread.sleep(1000);
            System.out.println("task3");
            return 3;
        };
        List<Callable<Integer>> list = Arrays.asList(callable1, callable2, callable3);
        try {
            Integer i = executorService.invokeAny(list);/*
            Meaning:

Run all 3 tasks

Return the result of the first task that completes

Cancel the remaining tasks
            */
            System.out.println(i);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executorService.shutdown();
        System.out.println("hello world");
    }
}
/*
Step-by-step execution
🧵 Thread pool size = 2

So:

task1 → starts

task2 → starts

task3 → waits in queue

⏱ After ~1 second

task1 and task2 finish almost at the same time

One of them wins the race

👉 Suppose:

If task1 finishes first → result = 1

If task2 finishes first → result = 2

🔪 What happens next

invokeAny() immediately:

returns result

cancels:

the other running task

task3 (never executed or interrupted)
 */