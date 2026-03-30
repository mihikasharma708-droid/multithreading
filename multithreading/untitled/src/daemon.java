public class daemon extends Thread{
    @Override
    public void run() {
        while (true){
            System.out.println("Hello World");
        }
    }

    static void main(String[] args) {
daemon daemon=new daemon();
daemon.setDaemon(true);
daemon.start();
        System.out.println("main done");
    }
}
//daemon threads are threads that work in background