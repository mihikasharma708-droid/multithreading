public class yields extends Thread{
    public yields(String name){
        super(name);
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+" is running");
Thread.yield();
        }
    }

    static void main(String[] args) {
        yields y1=new yields("t1");
        yields y2=new yields("t2");
        y1.start();
        y2.start();
    }
}
