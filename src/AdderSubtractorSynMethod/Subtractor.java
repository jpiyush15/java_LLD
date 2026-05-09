package AdderSubtractorSynMethod;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

public class Subtractor implements Callable<Void> {
    Count count;

    public Subtractor(Count count){
        this.count = count;
    }

    @Override
    public Void call() throws Exception {
        for (int i = 1; i <=100 ; i++) {

            //count.val -= i;
            count.countDecreaseByX(i);
        }
        return null;
    }
}
