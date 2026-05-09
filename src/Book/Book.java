package Book;

public class Book {
    String title;
    String author;
    String isbn;
    private Double price;
    private int numOfPages;
    boolean isAvailable;
    public Book(String newTitle, String author, String isbn, double price, int numOfPages){
        title = newTitle;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.numOfPages = numOfPages;
        isAvailable = true;
    }
    void setPrice(double inputPrice){
        if(inputPrice<100){
            System.out.println("Invalid input price");
            return;
        }
        this.price=inputPrice;
    }
    public void borrow(){
        if(isAvailable){
            isAvailable=false;
            System.out.println("Book is borrowed");
        }else{
            System.out.println("Book is available");
        }
    }
    void returnBook(){
        isAvailable = true;
        System.out.println(title + " is returned");
    }
    void displayInfo(){
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("isbn : " + isbn);
        System.out.println("Price : " + price);
        System.out.println("Pages : " + numOfPages);
        System.out.println("Available : " + isAvailable);
    }
}
