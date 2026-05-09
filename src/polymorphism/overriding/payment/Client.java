package polymorphism.overriding.payment;

import Inhertiance.C;
import jdk.dynalink.linker.GuardedInvocationTransformer;

public class Client {
    public static void main(String[] args) {
        CheckOutService checkOutService = new CheckOutService();
        Payment payment = new Payment();
        CreditCardPayment creditCardPayment = new CreditCardPayment();
        GiftCardPayment giftCardPayment = new GiftCardPayment();
        UPIPayment upiPayment = new UPIPayment();
        checkOutService.makePayment(payment);
        checkOutService.makePayment(creditCardPayment);
        checkOutService.makePayment(upiPayment);
        checkOutService.makePayment(giftCardPayment);


    }
}
