package thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Pool {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(5);
        executor.execute(()
                -> System.out.println("Task executed by thread"+Thread.currentThread().getName()));

        executor.shutdown();
    }

}
