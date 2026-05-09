package inventory_management;

public class Order implements Comparable<Order>{
    private int id;
    private boolean isExpress;
    private int totalAmount;

    public Order(int id, boolean isExpress, int totalAmount){
        this.id = id;
        this.isExpress = isExpress;
        this.totalAmount = totalAmount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Boolean getExpress() {
        return isExpress;
    }

    public void setExpress(Boolean express) {
        isExpress = express;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public int compareTo(Order o) {
        if(this.isExpress && !o.isExpress){
            return -1;
        }else if(!this.isExpress && o.isExpress){
            return 1;
        }else{
            if(this.getId()<o.getId()){
                return -1;
            }else if(this.getId()>o.getId()) {
                return 1;
            }
        }
        return 0;
    }
}
