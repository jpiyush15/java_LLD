package ProductAndConsumer;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) {
        Store store = new Store(6);
        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 1; i <=8 ; i++) {

            Products products = new Products(store);
            executorService.execute(products);
        }

        for (int i = 1; i <=20 ; i++) {
            Consumers consumers = new Consumers(store);
            executorService.execute(consumers);

        }

    }
}
