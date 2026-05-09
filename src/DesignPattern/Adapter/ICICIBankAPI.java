package DesignPattern.Adapter;

public class ICICIBankAPI {

    public int checkBalance(){
        System.out.println("checking balance in ICICI");
        return 1000;
    }

    public void moneyTransfer(int amount){
        System.out.println("Transferring the money via ICICI");
    }
}
