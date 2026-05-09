package DesignPattern.FactoryDatabase.databaseComponet;

import DesignPattern.FactoryDatabase.query.NoSqlQuery;
import DesignPattern.FactoryDatabase.query.Query;
import DesignPattern.FactoryDatabase.transaction.RUTransaction;
import DesignPattern.FactoryDatabase.Transaction;

public class MongoDbComponentFactory implements DataBaseComponetFactory{
    @Override
    public Query createQuery() {
        return new NoSqlQuery();
    }

    @Override
    public Transaction createTransaction() {
        return new RUTransaction();
    }
}
