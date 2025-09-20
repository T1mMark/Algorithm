package thread;

import java.util.concurrent.Exchanger;

public class ExchangerEx {

    public static void main(String[] args) {
        Exchanger<String> ex = new Exchanger<>();

        Runnable task = () -> {
            try {
                String data = ex.exchange(Thread.currentThread().getName());
                System.out.println(Thread.currentThread().getName() + " received data: " + data);
            }catch (Exception e){
                e.printStackTrace();
            }
        };

        Thread thread = new Thread(task, "Thread 1");
        Thread thread2 = new Thread(task, "Thread 2");

        thread.start();
        thread2.start();

        try {
            thread.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
