package DesignPattern.PrototypeAndResitory;

import java.util.HashMap;

public class CharacyerRegistry {
    private HashMap<String , Character> characterRegistry;

    public CharacyerRegistry(){
        characterRegistry = new HashMap<>();
    }
    void register(String key, Character character){
        characterRegistry.put(key, character);
    }
    Character get(String key){
        return characterRegistry.get(key).copy();
    }
    void remove(String key){
        characterRegistry.remove(key);
    }
}
