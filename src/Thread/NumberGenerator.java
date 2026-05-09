package Thread;

import java.util.concurrent.Callable;

public class NumberGenerator implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        return sqr(number);
    }
    int number ;
    public NumberGenerator(int x){
        this.number = x;
    }
    public int sqr(int number){
        System.out.println("Thread :" + Thread.currentThread().getName());
        return number*number;
    }


}
