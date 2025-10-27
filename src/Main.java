import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class Main {
    private static ExecutorService executorService = Executors.newFixedThreadPool(5);

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        log("Hello, World!");

        List<Future> futures = new ArrayList<>();
        for (int i = 0; i < 1; i++) {
            futures.add(executorService.submit(Main::doTaskA));
        }

        for (Future f: futures) {
            f.get();
        };

        log("Complete main");
        executorService.shutdown();
    }

    private static void doTaskA() {
        log("doTaskA");
//        executorService.submit(Main::doTaskB);
        executorService.execute(Main::doTaskB);
        log("complete task A");
    }

    private static void doTaskB() {
        log("doTaskB");
        throw new RuntimeException("task b throws");
    }

    static String threadName() {
        return Thread.currentThread().getName();
    }

    private static void log(String message) {
        System.out.println("[" + threadName() + "] " + message);
    }
}