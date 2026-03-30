package ExecutorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//executor is a utility class
//executorservice implements executor interface

/*
What Your Program Demonstrates
🔹 Parallel Execution

   3 threads work simultaneously

   9 tasks → executed in batches of 3

🔹 Time Calculation

Each task = 1 second

Total tasks = 9

Threads = 3

👉 Expected time ≈ 3 seconds (not 9)
 */
/*
 submit() vs execute()
Method	    Difference
execute()	No return
submit()	Returns Future
 */
public class main {
    public static void main(String[] args) {
        long start=System.currentTimeMillis();
       ExecutorService executorservice= Executors.newFixedThreadPool(3);
        for (int i = 1; i < 10; i++) {
            int finalI=i;

            executorservice.submit(()->{
                long result=factorial(finalI);
                System.out.println(result);
            });


        }
        executorservice.shutdown();//cannot submit anything after this
        try {
            executorservice.awaitTermination(100, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }//sourt will run only when all the threads have completed or interruption occurs execution because of awittermination
        System.out.println("total time"+(System.currentTimeMillis()-start));
    }
    private static long factorial(int n){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        long result=1;
        for (int i = 1; i <=n ; i++) {
            result*=n;

        }
        return result;
    }
}
/*
The Executor Framework in Java is a high-level API (introduced in Java 5) used to manage and control threads efficiently. Instead of manually creating and handling threads, it provides a structured way to run tasks asynchronously.

🔹 Why use Executor Framework?

Avoids manual thread creation (new Thread())

Reuses threads (better performance)

Manages task queue automatically

Helps prevent errors like thread leaks

Core Components
1. Executor

Basic interface

Has a single method:

void execute(Runnable command);
2. ExecutorService (Most important)

Extends Executor

Provides lifecycle control (start, shutdown)

Common methods:

submit()      // returns Future
shutdown()    // stop accepting new tasks
shutdownNow() // stop immediately
3. Thread Pools (Executors class)

Created using Executors utility class:

Method	Description
newFixedThreadPool(n)	Fixed number of threads
newCachedThreadPool()	Creates threads as needed
newSingleThreadExecutor()	One thread only
newScheduledThreadPool(n)	For scheduled tasks
 */
