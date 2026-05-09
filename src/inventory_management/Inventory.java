package inventory_management;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory<T extends Items > {
    private HashMap<Integer, T> items;

    public Inventory(){
        items = new HashMap<>();
    }

    public void addItems(T item){
        items.put(item.getId(),item);
    }

    public void removeItems(T item){
        items.remove(item.getId());
    }
}
