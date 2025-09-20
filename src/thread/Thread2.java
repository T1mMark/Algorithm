package thread;

public class Thread2 {
    public static void main(String[] args) {
        Thread thread = new Thread(new MyRunnable(){});
        thread.start();

        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        //Прерываем поток после 2 сек
        thread.interrupt();

        try {
            thread.join(); // ждем завершение потока
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        if(thread.isAlive()){
            System.out.println("Thread is alive");
        }else {
            System.out.println("Thread is dead");
        }

    }

    static class MyRunnable implements Runnable {

        @Override
        public void run() {
            System.out.println("Thread is starting.");

            //Выполнить цикл пока поток не будет прерван

            while (!Thread.interrupted()) {
                System.out.println(System.currentTimeMillis());

                Thread.yield(); // Передать управление другим потокам

                try{
                    Thread.sleep(1000); // остановка на 1 сек
                }catch (InterruptedException e){
                    System.out.println("Thread has been interrupted while waiting.");
                    Thread.currentThread().interrupt();//повторное установление флага прерывания
                }
            }
            System.out.println("Thread is stopping.");
        }
    }
}
