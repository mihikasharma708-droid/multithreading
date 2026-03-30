import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Completablefuture {
    public static void main(String[] args) {
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "ok";
        });//it is demon thread by default
        String s=null;
       /* try{
            s=f1.get();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/
     s= f1.getNow("noo");
        System.out.println(s);//because of the above code main thread will wait otherwise it doesnt

        System.out.println("main");
    }

}
//introduced in java 8 to achieve asynchronous programming

