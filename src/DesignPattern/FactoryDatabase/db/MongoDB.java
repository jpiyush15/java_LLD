package DesignPattern.FactoryDatabase.db;

import DesignPattern.FactoryDatabase.databaseComponet.DataBaseComponetFactory;
import DesignPattern.FactoryDatabase.databaseComponet.MongoDbComponentFactory;

public class MongoDB extends Database {

    @Override
    public DataBaseComponetFactory createDatabaseComponetfactory() {
        return new MongoDbComponentFactory();
    }
}
