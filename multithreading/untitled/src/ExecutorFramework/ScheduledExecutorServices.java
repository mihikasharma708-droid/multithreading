package ExecutorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServices {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

        scheduledExecutorService.scheduleAtFixedRate(
                ()-> System.out.println("task executed after after 5 sec dealy"),5,5, TimeUnit.SECONDS);

        scheduledExecutorService.scheduleWithFixedDelay(
                ()-> System.out.println("task executed after after 5 sec dealy"),
                5,
                5, TimeUnit.SECONDS);

        scheduledExecutorService.schedule(()->{
            System.out.println("initiating shutdown");
            scheduledExecutorService.shutdown();
        },20,TimeUnit.SECONDS);


    }
}/*
ScheduledExecutorService in Java is part of the java.util.concurrent package
and is used to schedule tasks to run after a delay or periodically.*/
/*
3 main methods you must know
1. schedule() → run once after delay
       Runs only once

2. scheduleAtFixedRate() → fixed interval (important)
                Starts after 1 sec
               Then runs every 2 sec
               Does NOT wait for previous task to finish

3. scheduleWithFixedDelay() → delay after completion
                  Waits for task to finish
                  Then waits 2 sec
                  Then runs again
 */