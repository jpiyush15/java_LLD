package DesignPattern.Builder;

public class Client {
    public static void main(String[] args) {

        // method 1
        SoldItemBuilder soldItemBuilder = new SoldItemBuilder();
        soldItemBuilder.setId(1);
        soldItemBuilder.setDiscount(5);
        SoldItem soldItem = new SoldItem(soldItemBuilder);

        //method 2

        SoldItemBuilder soldItemBuilder1 =
                SoldItem
                        .getBuilder()
                        .setId(2)
                        .setItem("Book")
                        .setDiscount(5)
                        .setExpress(true)
                        .setPrice(500)
                        .setQuantity(5);
        SoldItem soldItem1  = soldItemBuilder1.build();


        // method 3 (In this we are just optimizing the way of writing the code)

        SoldItem soldItem2 =
                SoldItem
                        .getBuilder()
                        .setId(3)
                        .setItem("cups")
                        .setDiscount(10)
                        .setExpress(false)
                        .setPrice(200)
                        .setQuantity(6)
                        .build();

    }
}
