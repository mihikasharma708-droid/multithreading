public class priority extends Thread{
     public priority(String name){
        super(name);
    }

    @Override
    public void run() {
         for (int i = 1; i <=5; i++){
            System.out.println(Thread.currentThread().getName()+"priority "+Thread.currentThread().getPriority()+" count"+i );
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        priority l=new priority("Low Priority");
        priority m=new priority("medium proprity");
        priority n=new priority("high");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        n.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        n.start();
    }}
