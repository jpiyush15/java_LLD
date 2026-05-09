package DesignPattern.Adapter;

public class YashBanKAPIAdapter implements BankAPI {
    private YashBankAPI yashBankAPI;

    public YashBanKAPIAdapter(){
        yashBankAPI = new YashBankAPI();
    }
    @Override
    public int balanceCheck() {
        return yashBankAPI.getBalance();
    }

    @Override
    public void deductMoney(int amount) {
        yashBankAPI.transfer(amount);
    }
}
