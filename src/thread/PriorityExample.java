package thread;

public class PriorityExample {

    public static void main(String[] args) {
        Thread thread1 = new Thread(new MyRunnable(), "Thread1");
        Thread thread2 = new Thread(new MyRunnable(), "Thread2");

        thread1.setPriority(Thread.MIN_PRIORITY);
        thread2.setPriority(Thread.MAX_PRIORITY);

        thread1.start();
        thread2.start();

        // приоритеты можно выставлять числами от 1 до 10
    }

    static class MyRunnable implements Runnable {
        public void run() {
            System.out.println(Thread.currentThread().getName()
                    + "is running with priority "
                    + Thread.currentThread().getPriority());
        }
    }

}
