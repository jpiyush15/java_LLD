package intoToThread;

public class NumberPrinterV1 implements Runnable {


    @Override
    public void run() {
        print();
    }
    int number;
    public NumberPrinterV1(int number){
        this.number = number;
    }
    public void print(){
        System.out.println("number is : " + number + " and the Thread name is : "+ Thread.currentThread().getName());
    }
}
