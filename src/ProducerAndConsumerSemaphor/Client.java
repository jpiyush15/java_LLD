package ProducerAndConsumerSemaphor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Client {
    public static void main(String[] args) {
        Store store = new Store(6);
        Semaphore producerSema = new Semaphore(store.getMAX_SIZE());
        Semaphore consumerSema = new Semaphore(0);
        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 1; i <=8 ; i++) {

            Products products = new Products(store, producerSema,consumerSema);
            executorService.execute(products);
        }

        for (int i = 1; i <=20 ; i++) {
            Consumers consumers = new Consumers(store, producerSema, consumerSema);
            executorService.execute(consumers);

        }

    }
}
