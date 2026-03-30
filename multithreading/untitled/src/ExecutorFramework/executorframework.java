package ExecutorFramework;

public class executorframework {
}
/*
The Executor Framework in Java is used to manage and run multiple threads efficiently without manually creating and controlling them.

Before Java 5, developers created threads like this:

Thread t = new Thread(task);
t.start();

This becomes hard to manage when you have many threads. The Executor Framework solves this by using thread pools.

PROBLEMS PRIOR TO EXECUTOR FRAMEWORK
 1.manual management
 2.resorce management
 3.sacalability
 4.thread reuse
 5.error handling


 Core key interfaces in this
 1.executor
 2.executorService
 3.Scheduled executor service

 1️⃣ What Executor Framework Does

It separates task submission from task execution.

You just submit tasks, and the executor runs them using a pool of threads.

Advantages:

Reuses threads (better performance)

Controls number of threads

Simplifies concurrency

Prevents too many threads from being created

2️⃣ Main Components
1. Executor

Basic interface for executing tasks.

void execute(Runnable command);

Example:

Executor executor = Executors.newSingleThreadExecutor();
executor.execute(() -> System.out.println("Task running"));
2. ExecutorService

More advanced version of Executor.

Features:

submit tasks

shutdown thread pool

return results using Future

Example:

ExecutorService service = Executors.newFixedThreadPool(3);

service.submit(() -> {
    System.out.println("Task executed by " + Thread.currentThread().getName());
});

service.shutdown();
3️⃣ ScheduledExecutorService

Runs tasks after delay or repeatedly.

Example:

ScheduledExecutorService service =
        Executors.newScheduledThreadPool(1);

service.schedule(() -> {
    System.out.println("Task after 3 seconds");
}, 3, TimeUnit.SECONDS);
3️⃣ Types of Thread Pools

Created using Executors.

Fixed Thread Pool

Fixed number of threads.

ExecutorService service = Executors.newFixedThreadPool(4);
Cached Thread Pool

Creates new threads if needed.

ExecutorService service = Executors.newCachedThreadPool();
Single Thread Executor

Only one thread executes tasks sequentially.

ExecutorService service = Executors.newSingleThreadExecutor();
Scheduled Thread Pool

For delayed tasks.

ScheduledExecutorService service =
        Executors.newScheduledThreadPool(2);
4️⃣ Runnable vs Callable
Runnable

No return value.

Runnable task = () -> System.out.println("Running");
Callable

Returns a value.

Callable<Integer> task = () -> 10 + 20;

Result retrieved using Future

Future<Integer> result = service.submit(task);
System.out.println(result.get());
 */
