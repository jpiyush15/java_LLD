package DesignPattern.FactoryDatabase.db;

import DesignPattern.FactoryDatabase.databaseComponet.DataBaseComponetFactory;

public abstract class Database {
    //coonet()
    //getPool()
    //getPoolSize()
    //public abstract Query createQuery();
    public abstract DataBaseComponetFactory createDatabaseComponetfactory();

}
