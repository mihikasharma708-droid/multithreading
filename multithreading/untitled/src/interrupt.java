public class interrupt {
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("thread interrupted"+e);
        }}

    static void main(String[] args) {
        Threads t1=new Threads();

        t1.start();
       t1.interrupt();
    }


}
