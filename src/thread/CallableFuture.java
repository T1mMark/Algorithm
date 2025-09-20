package thread;

import java.util.concurrent.*;

public class CallableFuture {

    public static void main(String[] args) {
//        ExecutorService service = Executors.newFixedThreadPool(1);
//
//        Callable<Integer> task = () -> {
//            Thread.sleep(1000);
//            return 42;
//        };
//
//        Future<Integer> future = service.submit(task);
//        try{
//            Integer result = future.get();
//            System.out.println("Result: " + result);
//        }catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        service.shutdown();

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<Integer> task1 = () -> {
            int sum = 0;
            for (int i = 0; i <= 10; i++) {
                sum += i;
            }
            return sum;
        };

        Future<Integer> future1 = executorService.submit(task1);
        try {
            int result = future1.get();
            System.out.println("Sum from 1 to 10: " + result);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        executorService.shutdown();

    }

}
