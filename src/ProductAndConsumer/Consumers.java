package ProductAndConsumer;

public class Consumers implements Runnable {
    private Store store;
    public Consumers(Store store){
        this.store = store;
    }

    @Override
    public void run() {
        consume();
    }

    private void consume() {
        while(true){
            if(store.getSize()>0){
                System.out.println("consuming item, curr size of the store : " + store.getSize() );
                store.removeItem();
            }
        }

    }
}
