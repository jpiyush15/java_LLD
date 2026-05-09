package ProducerAndConsumerSemaphor;

import java.util.concurrent.Semaphore;

public class Products implements Runnable{
    private Store store;
    private Semaphore producerSema;
    private Semaphore consumerSema;
    public Products(Store store, Semaphore producerSema, Semaphore consumerSema){
        this.store = store;
        this.producerSema = producerSema;
        this.consumerSema = consumerSema;
    }

    @Override
    public void run() {
        try {
            produce();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void produce() throws InterruptedException {
        while(true){
                producerSema.acquire();
                System.out.println("producing item, curr size of the store : " + store.getSize() );
                store.addItem(new Object());
                consumerSema.release();
        }

    }

}
