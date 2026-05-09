package ProducerAndConsumerSemaphor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

public class Store {
    //private List<Object> items;
    private ConcurrentLinkedDeque<Object> items;
    private int MAX_SIZE;

    public Store(int MAX_SIZE){
        items = new ConcurrentLinkedDeque<>();
        this.MAX_SIZE = MAX_SIZE;
    }
    public void addItem(Object item){
        items.add(item);
    }
    public void removeItem(){
        items.remove();
    }

    public int getMAX_SIZE() {
        return MAX_SIZE;
    }
    public int getSize(){
        return items.size();
    }
}
