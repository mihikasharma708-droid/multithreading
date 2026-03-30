import java.util.concurrent.CompletableFuture;

public class Completablefuture2 {
    public static void main(String[] args) {
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "ok";
        });
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "ok";
        });
        CompletableFuture<Void> f = CompletableFuture.allOf(f1, f2);//Returns a new CompletableFuture that is completed when all of the given CompletableFutures complete.
// If any of the given CompletableFutures complete exceptionally,
        // then the returned CompletableFuture also does so,
        // with a CompletionException holding this exception as its cause.
        f.join();
        System.out.println("main");
    }
}
