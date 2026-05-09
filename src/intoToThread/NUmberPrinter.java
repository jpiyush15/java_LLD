package intoToThread;

public class NUmberPrinter implements Runnable{
    @Override
    public void run() {
        print();
    }
    int number;
    public NUmberPrinter(int number){
        this.number = number;
    }
    public void print(){
        System.out.println("number is : " + number+ " and thread name is "+ Thread.currentThread().getName());
    }
}
