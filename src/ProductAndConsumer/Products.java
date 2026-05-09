package ProductAndConsumer;

public class Products implements Runnable{
    private Store store;
    public Products(Store store){
        this.store = store;
    }

    @Override
    public void run() {
        produce();
    }

    private void produce() {
        while(true){
            if(store.getSize()< store.getMAX_SIZE()){
                System.out.println("producing item, curr size of the store : " + store.getSize() );
                store.addItem(new Object());
            }
        }

    }

}
