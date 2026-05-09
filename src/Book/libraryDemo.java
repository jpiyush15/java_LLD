package Book;

public class libraryDemo{
    public static void main(String[] args) {
        Book book = new Book("Piyush",
                "11234rt",
                "qwerty",
                101,
                123);
        book.displayInfo();
        book.title="piyush return";
        book.setPrice(1345);
        book.borrow();
        book.displayInfo();
        book.returnBook();

    }
}
