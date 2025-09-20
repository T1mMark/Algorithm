package thread;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierEx {
    public static void main(String[] args) {
        int numThreads = 3;
        CyclicBarrier barrier = new CyclicBarrier(numThreads, () ->
        {
            System.out.println("Barrier action executed by: " + Thread.currentThread().getName());
        });

        Runnable task = ()->{
            System.out.println("Thread started: " + Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
                barrier.await(); // дожидаемся остальных потоков у барьера
            }catch (InterruptedException | BrokenBarrierException e) {
                e.printStackTrace();
            }
            System.out.println("Thread finished: " + Thread.currentThread().getName());
        };

        for (int i = 1; i < numThreads; i++) {
            Thread thread = new Thread(task, "Thread-" + i);
            thread.start();
        }
    }
}
