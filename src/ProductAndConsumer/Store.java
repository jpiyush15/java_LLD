package ProductAndConsumer;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Object> items;
    private int MAX_SIZE;

    public Store(int MAX_SIZE){
        items = new ArrayList<>();
        this.MAX_SIZE = MAX_SIZE;
    }
    public void addItem(Object item){
        items.add(item);
    }
    public void removeItem(){
        items.remove(items.size()-1);
    }

    public int getMAX_SIZE() {
        return MAX_SIZE;
    }
    public int getSize(){
        return items.size();
    }
}
