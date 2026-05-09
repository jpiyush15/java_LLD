package AdderSubtractorSynMethod;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Adder implements Callable<Void> {
    Count count;

    public Adder(Count count){
        this.count = count;
    }
    @Override
    public Void call() throws Exception {
        for(int i =1;i<=100;i++){

            //count.val += i;
            count.countIncreaseByX(i);
        }
        return null;
    }
}
