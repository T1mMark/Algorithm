package thread;

import java.util.concurrent.Semaphore;

public class SemaphoreEx {

    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(2);

        Runnable task = () -> {
            try{
                semaphore.acquire(); // запрос на разрешения (захвата семафора)
                System.out.println("Thread acquired semaphore: " + Thread.currentThread().getName());
                Thread.sleep(2000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }finally {
                semaphore.release(); // Освобождаем разрешение (освобождение семофора)
                System.out.println("Thread released semaphore: " + Thread.currentThread().getName());
            }
        };

        // Запуск несколько потоков
        for (int i = 1; i <= 5; i++){
            Thread thread = new Thread(task, "Thread " + i);
            thread.start();
        }

    }

}
