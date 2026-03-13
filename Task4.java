class Book {
    protected int bookID;
    protected String bookName;
    protected String author;
    protected String ISBN;
    protected double price;

    Book(int bookID, String bookName, String author, String ISBN, double price) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.ISBN = ISBN;
        this.price = price;
    }
}
class Category1 extends Book {
    String category;
    Category1(int bookID, String bookName, String author, String ISBN, double price, String category) {
        super(bookID,bookName,author,ISBN,price);
            this.category = category;
    }

    public void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Book Price: " + price);
        System.out.println("Category of Book: " + category);
        System.out.println();
    }
}

class Task4 {
    public static void main (String[] args) {
        Book b1 = new Category1(101, "Java Programming", "James Gosling", "9781111", 50.0, "Programming");
        Book b2 = new Category1(102, "Data Structures", "Mark Allen", "9782222", 40.0, "Programming");
        Book b3 = new Category1(103, "Clean Code", "Robert Martin", "9783333", 45.5, "Programming");

        ((Category1)b1).display();
        ((Category1)b2).display();
        ((Category1)b3).display();
    }
}