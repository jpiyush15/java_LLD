package inventory_management;

public class Electronics extends Items {
    private int warrenty;
    public Electronics(int warrenty){
        this.warrenty = warrenty;
    }
    public Electronics(int id,String name,Double price,int quantity , int warrenty){
        super(id,name,price,quantity);
        this.warrenty = warrenty;
    }

    public int getWarrenty() {
        return warrenty;
    }

    public void setWarrenty(int warrenty) {
        this.warrenty = warrenty;
    }
}
