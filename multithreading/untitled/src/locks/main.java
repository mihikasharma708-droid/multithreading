package locks;

public class main {
    public static void main(String[] args) {


        bankAccout bankaccount = new bankAccout();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                bankaccount.withdraw(50);
            }
        };
        Thread t1 = new Thread("Thread 1");
        Thread t2 = new Thread("Thread 1");
        t1.start();
        t2.start();
    }
}