package DesignPattern.FactoryDatabase.db;

import DesignPattern.FactoryDatabase.databaseComponet.DataBaseComponetFactory;
import DesignPattern.FactoryDatabase.databaseComponet.MySQLComponentFactory;

public class MySql extends Database {

    @Override
    public DataBaseComponetFactory createDatabaseComponetfactory() {
        return new MySQLComponentFactory();
    }
}
