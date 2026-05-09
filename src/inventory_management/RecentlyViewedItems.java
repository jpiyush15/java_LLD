package inventory_management;

import java.util.LinkedList;
import java.util.List;

public class RecentlyViewedItems {
    private LinkedList<Items> items;
    private Integer MAX_SIZE =3;
    public RecentlyViewedItems(){
        items = new LinkedList<>();
    }
    public RecentlyViewedItems(int size){
        this.MAX_SIZE = size;
        items = new LinkedList<>();
    }
    public void addRecentlyViewedItems(Items item){
        // if already present
        items.remove(item);

        items.addFirst(item);
        if(items.size()>=MAX_SIZE){
            items.removeLast();
        }
    }

    public List<Items> getRecentlyViewedItems(){
        return items;
    }
}
