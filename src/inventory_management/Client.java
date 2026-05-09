package inventory_management;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Client {
    public static void main(String[] args) {
        Items item = new Items(1,"Pen" , 10.0,5);
        Items item2 = new Items(2,"Calendar" , 15.0,3);

        Electronics electronics = new Electronics(3,"Ipad",100.0,2,3);
        Book book = new Book(4,"Clean code" ,50.0,2,"Piyush");
        Clothing clothing = new Clothing(5,"T-shirt" ,25.0,4,40);

        List<Items> items = new ArrayList<>();
        items.add(item);
        items.add(item2);
        items.add(electronics);
        items.add(book);
        items.add(clothing);
        Collections.sort(items , new ItemQuantityComparator());
        for (Items i : items){
            System.out.println(i.getName() +" : " + i.getPrice() + " num quant "+i.getQuantity());
        }
        List<Integer> l = new ArrayList<>();
        l.add(2);
        l.add(4);
        l.add(1);
        l.add(3);
        Collections.sort(l);

        Inventory electronicsInventory1 = new Inventory();
        electronicsInventory1.addItems(book);

        //Inventory<Integer> eleItems = new Inventory<>();
        Inventory<Electronics> electronicsInventory = new Inventory<>();
        //electronicsInventory.addItems(book);
        Inventory<Items> itemInventory = new Inventory<>();
        itemInventory.addItems(book);
        Order order1 = new Order(1,true, 500);
        Order order2 = new Order(2,true, 109);
        Order order3 = new Order(3,false, 800);
        Order order4 = new Order(4,true,46);
        Order order5 = new Order(5,false,900);
        Order order6 = new Order(6,true,108);

        //OrderProcessor orderProcessor = new OrderProcessor();
        PriorityQueue<Order> pq = new PriorityQueue<>(new OrderAmountComparator());
        OrderProcessor orderProcessor = new OrderProcessor(pq);

        orderProcessor.addOrder(order1);
        orderProcessor.addOrder(order2);
        orderProcessor.addOrder(order3);
        orderProcessor.addOrder(order4);
        orderProcessor.addOrder(order5);
        orderProcessor.addOrder(order6);

        //orderProcessor.processOrder();
        orderProcessor.processAllOrder();

    }
}
