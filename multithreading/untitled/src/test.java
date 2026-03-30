public class test {
    public static void main(String[] args) {
        World world=new World();//for extends thread
        Thread t1=new Thread(world);
       // world.start();//
        t1.start();
    }
}
