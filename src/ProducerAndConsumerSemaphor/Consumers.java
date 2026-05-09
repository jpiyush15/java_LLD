package ProducerAndConsumerSemaphor;

import java.util.concurrent.Semaphore;

public class Consumers implements Runnable {
    private Store store;
    Semaphore producerSema;
    Semaphore consumerSema;
    public Consumers(Store store, Semaphore producerSema, Semaphore consumerSema){
        this.store = store;
        this.producerSema = producerSema;
        this.consumerSema = consumerSema;
    }

    @Override
    public void run() {
        try {
            consume();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void consume() throws InterruptedException {
        while(true){
                consumerSema.acquire();
                System.out.println("consuming item, curr size of the store : " + store.getSize() );
                store.removeItem();
                producerSema.release();
        }

    }
}
