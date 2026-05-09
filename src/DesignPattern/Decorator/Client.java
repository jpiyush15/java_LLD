package DesignPattern.Decorator;

import DesignPattern.Decorator.Addons.ChocoChip;
import DesignPattern.Decorator.Addons.Milk;
import DesignPattern.Decorator.Addons.Whip;

public class Client {
    public static void main(String[] args) {
        Beverage b1 = new Decaf();
        Beverage b2 = new HouseBlend();

        b1.getDesc();
        System.out.println("Cost of the beverage : " + b1.getCost());

        b2.getDesc();
        System.out.println("Cost of the beverage : " + b2.getCost());

        System.out.println("*****************After**********");
        // house blend with milk and chococ chip
        b2 = new Milk(b2);
        b2 = new ChocoChip(b2);
        b2.getDesc();
        System.out.println("Cost of the beverage : " + b2.getCost());

        // Double Whip Decaf

        b1 = new Whip(new Whip(b1));
        b1.getDesc();
        System.out.println("Cost of the beverage : " + b1.getCost());
    }
}
