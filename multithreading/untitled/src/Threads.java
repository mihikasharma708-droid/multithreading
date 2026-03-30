import java.sql.SQLOutput;

public class Threads extends Thread{



    @Override
    public void run() {
        System.out.println("Thread is running...");
        for (int i = 1; i <=5; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(i);

        }





}


    public static void main(String[] args) throws InterruptedException {
       Threads t1=new Threads();
       t1.start();
        t1.join();

    }
}
