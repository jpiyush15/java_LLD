package polymorphism.overriding.payment;

public class CreditCardPayment extends Payment{
    public void process(){
        System.out.println("Processing Payment via Credit");
    }
}
