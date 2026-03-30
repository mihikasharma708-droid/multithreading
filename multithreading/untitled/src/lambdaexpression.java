public class lambdaexpression {
    public static void main(String[] args) {
        Runnable runnable=()->{
            System.out.println("hello");
        };
        Thread t1=new Thread();
        t1.start();
    }
}
/*
A Lambda Expression in Java is a short way to write anonymous functions, mainly used to implement functional interfaces (interfaces with only one abstract method).
 */