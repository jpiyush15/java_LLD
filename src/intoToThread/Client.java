package intoToThread;

public class Client {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        Runnable task1 = new HelloWorldPrinter();
        Thread t1 = new Thread(task1);
        t1.start();
        Runnable task2 = new NUmberPrinter(5);
        Thread t2 = new Thread(task2);
        t2.start();
        for (int i = 1; i <= 100; i++) {
            Runnable task3 = new NumberPrinterV1(i);
            Thread t3 = new Thread(task3);
            t3.start();
        }

    }
}
