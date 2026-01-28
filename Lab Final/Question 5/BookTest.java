class Book {
    int bookId;
    String title;
    double price;

    Book(int bookId, String title, double price) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book[] books = {
            new Book(1, "Java", 600),
            new Book(2, "Python", 400),
            new Book(3, "C++", 700),
            new Book(4, "DSA", 550),
            new Book(5, "AI", 800)
        };

        double sum = 0;
        for (Book b : books) {
            sum += b.price;
            if (b.price > 500) {
                System.out.println(b.bookId + " " + b.title + " " + b.price);
            }
        }
        System.out.println(sum / books.length);
    }
}
