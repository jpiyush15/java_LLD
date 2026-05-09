package DesignPattern.Builder;

public class SoldItem {
    private int id;
    private String item;
    private double price;
    private int quantity;

    //optional parameter
    private boolean isExpress;
    private double discount;
    public SoldItem(SoldItemBuilder soldItemBuilder){
        id = soldItemBuilder.getId();
        discount = soldItemBuilder.getDiscount();
    }
    public int getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public double getPrice() {
        return price;
    }

    public boolean isExpress() {
        return isExpress;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setExpress(boolean express) {
        isExpress = express;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public static SoldItemBuilder getBuilder(){
        return new SoldItemBuilder();
    }
}
