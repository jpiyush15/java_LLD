package DesignPattern.PrototypeAndResitory;

public class HumanCharacter extends Character{
    public HumanCharacter(String id, String name, int power, String icon) {
        super(id, name, power, icon);
    }

    public HumanCharacter(HumanCharacter other) {
        super(other);
    }

    @Override
    public Character copy() {
        System.out.println("human character is called");
        HumanCharacter humanCharacter = new HumanCharacter((HumanCharacter) this);
        return humanCharacter;
    }
}
