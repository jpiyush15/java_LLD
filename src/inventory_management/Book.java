package inventory_management;

public class Book extends Items{

    private String author;

    public Book(String author){
        this.author = author;
    }
    public Book(int id,String name,Double price,int quantity,String author){
        super(id,name,price,quantity);
        this.author = author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}
