package inventory_management;

public class Clothing extends Items{
    private int size;
    public Clothing(int size){
        this.size = size;
    }
    public Clothing(int id,String name,Double price,int quantity, int size){
        super(id, name, price,quantity);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
