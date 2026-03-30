package ExecutorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class ivokeall {
    public static void main(String[] args)  {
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
        List<Future<Integer>> futures = null;
        try {
            futures = executorService.invokeAll(list,1, TimeUnit.SECONDS);
            /*
           ✅ invokeAll(tasks, timeout, unit) means:

Runs all tasks

Waits maximum 1 second

After 1 second:

✅ Completed tasks → normal Future

❌ Incomplete tasks → cancelled automatically

⚙️ Your scenario
             */
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //it takes collection of tasks and executes them together
for (Future<Integer> f:futures){
    try {
        System.out.println(f.get());
    }
    catch (CancellationException e){

    }catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
   catch (ExecutionException e) {
        throw new RuntimeException(e);
    }
}
        executorService.shutdown();
        System.out.println("hello world");//will only print after all the task in invoke method are executed beacuse it locks

    }

}
/*
Your scenario

You have:

3 tasks

Each task sleeps for 1 second

Thread pool size = 2

🧠 Execution flow:

Only 2 threads → only 2 tasks run at same time
→ task1 and task2 start first

Both take ~1 second

Timeout = 1 second

👉 So:

task1 and task2 → might just finish (race condition)

task3 → never gets enough time → CANCELLED

🖥 Possible Output
task1
task2
1
2
Exception / nothing for task3
hello world

OR sometimes:

task1
task2
Exception / partial results
hello world

👉 Because timing is tight → not guaranteed
 */