package DesignPattern.Adapter;


public class FastTagRecharge {
    public void recharge(int amount , BankAPI bankAPI){
        if(bankAPI.balanceCheck()>=amount){
            bankAPI.deductMoney(amount);
            System.out.println("Recharge Successfull");
        }
        System.out.println("Insufficent Balance");
    }
}
