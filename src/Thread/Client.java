package Thread;


import java.util.concurrent.*;

public class Client {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
//        System.out.println(Thread.currentThread().getName());
//        Runnable task1 = new HelloWorldPrinter();
//        Thread t1 = new Thread(task1);
//        t1.start();
//        Runnable task2 = new NUmberPrinter(5);
//        Thread t2 = new Thread(task2);
//        t2.start();
//        Runnable task3 = new NumberPrinterV1();
//        Thread t3 = new Thread(task3);
//        t3.start();
       // ExecutorService executorService = Executors.newFixedThreadPool(10);
        ExecutorService executorService = Executors.newCachedThreadPool();
//        for(int i=1;i<=100;i++){
//            Runnable task = new NumberPrinterV1(i);
//            executorService.execute(task);
//        }
        NumberGenerator numberGenerator = new NumberGenerator(6);
        Future<Integer> ansFuture = executorService.submit(numberGenerator);
        System.out.println("Doo something");
        System.out.println("Doo something1");
        Thread.sleep(20);
        System.out.println("Doo something2");
        Integer ans = ansFuture.get();
        System.out.println(ans);



    }
}
