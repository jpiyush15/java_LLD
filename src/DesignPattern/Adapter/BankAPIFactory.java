package DesignPattern.Adapter;

public class BankAPIFactory {
    public static BankAPI getBankAPIByBankName(String bankName){
        BankAPI bankAPI = null;
        if(bankName.equals("YESBank")){
            bankAPI = new YashBanKAPIAdapter();
        }else if(bankName.equals("ICICI")){
            bankAPI = new ICICIBankAdapter();
        }
        return bankAPI;
    }
}
