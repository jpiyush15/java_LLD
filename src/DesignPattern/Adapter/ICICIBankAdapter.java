package DesignPattern.Adapter;

public class ICICIBankAdapter implements BankAPI{
    private ICICIBankAPI iciciBankAPI;

    public ICICIBankAdapter(){
        this.iciciBankAPI = new ICICIBankAPI();
    }

    @Override
    public int balanceCheck() {
        return iciciBankAPI.checkBalance();
    }

    @Override
    public void deductMoney(int amount) {
        iciciBankAPI.moneyTransfer(amount);
    }

}
