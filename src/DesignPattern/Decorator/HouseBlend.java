package DesignPattern.Decorator;

public class HouseBlend implements Beverage {
    @Override
    public int getCost() {
        return 30;
    }

    @Override
    public void getDesc() {
        System.out.println("Produced HouseBlend");
    }
}
