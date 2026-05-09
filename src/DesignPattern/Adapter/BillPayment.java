package DesignPattern.Adapter;

public class BillPayment {
    public void payBill(String billNumber,  int amount, BankAPI bankAPI){
        Boolean isPendingBill =true;
        if(isPendingBill && bankAPI.balanceCheck()>=amount){
            bankAPI.deductMoney(amount);
            System.out.println("Bill paid successfully");
            return;
        }else if(!isPendingBill){
            System.out.println("Bill is paid");
            return;
        }
        System.out.println("Insufficient fund");
    }
}
