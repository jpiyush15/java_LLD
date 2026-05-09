package DesignPattern.PrototypeAndResitory;

public class Client {
    public static void someMethod(Character character){
        //Character character1 = new Character(character);
        character.copy();
//        if(character instanceof HumanCharacter){
//            character1 = new HumanCharacter((HumanCharacter) character);
//        }else if(character instanceof PlantCharacter){
//            character1 = new PlantCharacter((PlantCharacter) character);
//        }
        //and so on
    }
    public static void main(String[] args) {
        HumanCharacter humanCharacter = new HumanCharacter("1", "human",100 , "SomeImage");
        Character character = new Character("2", "character",100 , "SomeImage");
        someMethod(character);
        someMethod(humanCharacter);

        CharacyerRegistry characterRegistry  = new CharacyerRegistry();
        characterRegistry.register("normal", character);
        characterRegistry.register("human", humanCharacter);

        HumanCharacter humanCharacter1 = (HumanCharacter) characterRegistry.get("human");

    }
}
