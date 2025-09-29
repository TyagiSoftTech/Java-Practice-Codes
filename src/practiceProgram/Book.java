package practiceProgram;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a Book with id, name, cost, and author name.
 * Demonstrates stream operations to filter, sum, and group books.
 */
public class Book {
    private int id; // Unique identifier for the book
    private String bname; // Name of the book
    private double cost; // Cost of the book
    private String autherName; // Name of the author

    /**
     * Constructs a Book object.
     *
     * @param id         the unique identifier of the book
     * @param bname      the name of the book
     * @param cost       the cost of the book
     * @param autherName the name of the author
     */
    public Book(int id, String bname, double cost, String autherName) {
        this.id = id;
        this.bname = bname;
        this.cost = cost;
        this.autherName = autherName;
    }

    /**
     * Gets the name of the book.
     *
     * @return the book name
     */
    public String getBname() {
        return bname;
    }

    /**
     * Gets the cost of the book.
     *
     * @return the book cost
     */
    public double getCost() {
        return cost;
    }

    /**
     * Gets the name of the author.
     *
     * @return the author name
     */
    public String getAutherName() {
        return autherName;
    }

    /**
     * Main method demonstrating:
     * 1. Filtering books by author and price.
     * 2. Summing the cost of books by a specific author.
     * 3. Counting books grouped by author.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        List<Book> books = List.of(
                new Book(1, "Book A", 500, "Mr.X"),
                new Book(2, "Book B", 300, "Mr.Y"),
                new Book(3, "Book C", 450, "Mr.X"),
                new Book(4, "Book D", 600, "Mr.Z"),
                new Book(5, "Book E", 700, "Mr.X")
        );

        // 1. Get all Book names which written by Mr.X and price above 400
        List<String> bookNamesByMrX = books.stream()
                .filter(book -> "Mr.X".equals(book.getAutherName()) && book.getCost() > 400)
                .map(Book::getBname)
                .toList();
        System.out.println("Books written by Mr.X with price above 400: " + bookNamesByMrX);

        // 2. Show total cost of all books written by Mr.X
        double totalCostByMrX = books.stream()
                .filter(book -> "Mr.X".equals(book.getAutherName()))
                .mapToDouble(Book::getCost)
                .sum();
        System.out.println("Total cost of all books written by Mr.X: " + totalCostByMrX);

        // 3. Count of books by each author
        Map<String, Long> map = books.stream()
                .collect(Collectors.groupingBy(Book::getAutherName, Collectors.counting()));
        System.out.println("Author name count: " + map);
    }
}
