package inventory_management;

import java.util.Comparator;

public class ItemQuantityComparator implements Comparator<Items> {


    @Override
    public int compare(Items o1, Items o2) {
        if(o1.getQuantity()> o2.getQuantity()){
            return -1;
        }else if(o1.getQuantity()< o2.getQuantity()){
            return 1;
        }
        return 0;
    }

}
