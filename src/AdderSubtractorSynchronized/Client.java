package AdderSubtractorSynchronized;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Count count = new Count();
        //Lock lock = new ReentrantLock();
        Adder adder = new Adder(count);
        Subtractor subtractor = new Subtractor(count);

        ExecutorService executorService = Executors.newCachedThreadPool();
        Future<Void> result1 = executorService.submit(adder);
        Future<Void> result2 = executorService.submit(subtractor);
        result2.get();
        result1.get();
        System.out.println(count.val);
    }
}
