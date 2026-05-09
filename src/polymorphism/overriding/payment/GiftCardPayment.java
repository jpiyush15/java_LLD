package polymorphism.overriding.payment;

public class GiftCardPayment extends Payment {
    public void process(){
        System.out.println("Processing Payment via Gift card");
    }
}
