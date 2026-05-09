package polymorphism.overriding.payment;

public class CheckOutService {
    public void makePayment(Payment payment){
        payment.process();
    }
}
