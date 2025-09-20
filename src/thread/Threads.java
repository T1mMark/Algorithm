package thread;

public class Threads {

    private static int counter = 0;

    public static void main(String[] args) {
        Object lock = new Object();

        Thread increamentThread = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    counter++;
                    System.out.println("Incremented counter to " + counter);
                    if (counter == 10){
                        break;
                    }
                }

            }
        });

        Thread printThread = new Thread(() -> {
            while (true) {
                synchronized (lock){
                    System.out.println("Current counter value " + counter);
                    if (counter == 10){
                        break;
                    }
                }
                try{
                    Thread.sleep(100);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        });

        increamentThread.start();
        printThread.start();

        try {
            increamentThread.join();
            printThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All threads have finished");
    }


}
