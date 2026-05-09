package Thread.mergeSort;


import javax.crypto.spec.PSource;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> arr = List.of(8 , 1 , 2, 9 , 6 , 3 , 7 ,5);
        ExecutorService executorService = Executors.newCachedThreadPool();
        Sorter sorter = new Sorter(arr, executorService);
        System.out.println(executorService.submit(sorter).get());
    }
}
