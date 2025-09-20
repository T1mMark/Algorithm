package thread;

public class SharedResource {

    private int data;

    private boolean isDataAvailable = false;

    public synchronized void setData(int newData){
        while(isDataAvailable){ // ождание пока данные не буду
            try {
                wait();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        data = newData;
        isDataAvailable = true;
        System.out.println("Producer set data: " + data);
        notify(); //уведомляем другой пото, что данные готовы

    }

    public synchronized int getData(){
        while (!isDataAvailable){
            try {
                wait();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        isDataAvailable = false;
        System.out.println("Consumer get data: " + data);
        notify();
        return data;
    }

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Thread producerThread = new Thread(new Producer(sharedResource));
        Thread consumerThread = new Thread(new Consumer(sharedResource));

        producerThread.start();
        consumerThread.start();
    }

}

class Producer implements Runnable{
    private SharedResource sharedResource;

    public Producer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    public void run(){
        for (int i = 0; i < 10; i++){
            sharedResource.setData(i);
        }
    }
}


class Consumer implements Runnable{
    private SharedResource sharedResource;

    public Consumer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    public void run(){
        for (int i = 0; i < 10; i++){
            sharedResource.getData();
        }
    }
}


