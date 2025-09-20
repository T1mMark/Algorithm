package thread;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchEx {

    public static void main(String[] args) throws InterruptedException {
        int numThreads = 3;
        CountDownLatch latch = new CountDownLatch(numThreads);

        Runnable task = () -> {
            System.out.println("Thread started: " + Thread.currentThread().getName());
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }finally {
                latch.countDown(); // уменьщаем счетчик защелки
                System.out.println("Thread finished: " + Thread.currentThread().getName());
            }
        };

        for (int i = 1; i < numThreads; i++) {
            Thread thread = new Thread(task, "Thread-" + i);
            thread.start();
        }

        latch.await();

        System.out.println("All threads finished!");
    }
}
