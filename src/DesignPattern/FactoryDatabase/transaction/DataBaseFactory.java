package DesignPattern.FactoryDatabase.transaction;

import DesignPattern.FactoryDatabase.db.Database;
import DesignPattern.FactoryDatabase.db.MongoDB;
import DesignPattern.FactoryDatabase.db.MySql;

public class DataBaseFactory {
    public static Database createDatabaseByName(String dataBaseName){
        Database d = null;
        if(dataBaseName.equals("mysql")) {
            d = new MySql();
        }else if(dataBaseName.equals("mongodb")){
            d = new MongoDB();
        }
        return d;
    }
}
