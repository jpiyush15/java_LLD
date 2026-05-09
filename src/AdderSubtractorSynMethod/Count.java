package AdderSubtractorSynMethod;

public class Count {
    int val =0;

    synchronized void countDecreaseByX(int i){
        this.val -= i;
    }
    synchronized void countIncreaseByX(int i){
        this.val += i;
    }
}
