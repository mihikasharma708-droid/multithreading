public class MyTHread extends Thread {
    @Override
    public void run() {
        System.out.println("running");
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
MyTHread t1 =new MyTHread();
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        System.out.println(Thread.currentThread().getState());
       /* Thread.sleep(100);
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());*/
    }
}
