package DesignPattern.FactoryDatabase;

import DesignPattern.FactoryDatabase.databaseComponet.DataBaseComponetFactory;
import DesignPattern.FactoryDatabase.query.Query;
import DesignPattern.FactoryDatabase.db.Database;
import DesignPattern.FactoryDatabase.transaction.DataBaseFactory;

import java.util.Scanner;

public class Client {
    public static Scanner s = new Scanner(System.in);
    public static void main(String[] args) {
        String dataBaseName  = s.nextLine();
        Database db = DataBaseFactory.createDatabaseByName(dataBaseName);

//        Query q = null;
//        if(dataBaseName.equals("mysql")){
//            q = new SQLQuery();
//        }else if(dataBaseName.equals("mongodb")){
//            q = new NoSqlQuery();
//        }
        //Query q = db.createQuery();
        DataBaseComponetFactory dataBaseComponetFactory = db.createDatabaseComponetfactory();
        Query q = dataBaseComponetFactory.createQuery();
        Transaction transaction = dataBaseComponetFactory.createTransaction();
    }
}
