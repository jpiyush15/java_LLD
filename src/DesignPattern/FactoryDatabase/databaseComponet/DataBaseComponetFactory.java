package DesignPattern.FactoryDatabase.databaseComponet;

import DesignPattern.FactoryDatabase.query.Query;
import DesignPattern.FactoryDatabase.Transaction;

public interface DataBaseComponetFactory {
    Query createQuery();
    Transaction createTransaction();
}
