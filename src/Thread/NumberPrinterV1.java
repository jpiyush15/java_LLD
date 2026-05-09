package Thread;

public class NumberPrinterV1 implements Runnable {

    @Override
    public void run() {
        print();
    }
    public void print(){
        for(int i =1;i<=100;i++){
            System.out.println("number is : " + i + " and the Thread name is : "+ Thread.currentThread().getName());
        }
    }
}
