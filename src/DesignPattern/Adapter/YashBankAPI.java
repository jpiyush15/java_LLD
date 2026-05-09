package DesignPattern.Adapter;

public class YashBankAPI {
    public int getBalance(){
        System.out.println("Checking balance via yesBank");
        return 100;
    }

    public void transfer(int amount){
        System.out.println("Transferring money via YesBank");
    }
}
