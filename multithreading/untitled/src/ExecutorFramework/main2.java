package ExecutorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class main2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {


    ExecutorService executor= Executors.newSingleThreadExecutor();
    Future<Integer> submit = executor.submit(() -> 42);
        if(submit.isDone()){
        System.out.println("task completed");
    }
        System.out.println(submit.get());

        executor.shutdown();
        executor.submit(()-> System.out.println("hello"),"abc");/*
* What this means

This is calling the overloaded version of submit():

<T> Future<T> submit(Runnable task, T result)

💡 Breakdown

() -> System.out.println("hello") → a Runnable task

"abc" → the result you want returned after the task finishes

⚙️ What happens internally

The task runs → prints:

hello

The Future returned will NOT contain the output of the task, instead it will contain:

"abc"
        */
}}
