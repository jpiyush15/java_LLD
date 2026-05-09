package polymorphism.overriding.payment;

public class UPIPayment extends Payment{
    public void process(){
        System.out.println("Processing Payment via UPI");
    }
}
