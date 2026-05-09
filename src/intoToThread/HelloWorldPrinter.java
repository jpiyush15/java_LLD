package intoToThread;

public class HelloWorldPrinter implements Runnable{
    @Override
    public void run() {
        print();
    }
    public void print(){
        System.out.println("Hello to the threads! " + Thread.currentThread().getName());
    }
}
