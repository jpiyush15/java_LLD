package inventory_management;

public class Items implements Comparable<Items> {
    private int id;
    private String name;
    private Double price;
    private int quantity;

    public Items(){

    }
    public Items(int id,String name,Double price,int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Items other) {
         if(this.getPrice()< other.getPrice()){
             return -1;
         }else if(this.getPrice()>other.getPrice()){
             return 1;
         }
         return 0;
    }
}
