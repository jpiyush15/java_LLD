package DesignPattern.FactoryDatabase.databaseComponet;

import DesignPattern.FactoryDatabase.query.Query;
import DesignPattern.FactoryDatabase.transaction.RCTransaction;
import DesignPattern.FactoryDatabase.query.SQLQuery;
import DesignPattern.FactoryDatabase.Transaction;

public class MySQLComponentFactory implements DataBaseComponetFactory{
    @Override
    public Query createQuery() {
        return new SQLQuery();
    }

    @Override
    public Transaction createTransaction() {
        return new RCTransaction();
    }
}
