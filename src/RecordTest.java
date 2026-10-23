
public class RecordTest {

    public static void main(String[] args) {

        LibraryRecord book = new LibraryRecord(
                "LIB001",
                "Introduction to Java",
                "John Smith",
                "Programming",
                2024
        );

        System.out.println("Original Record:");
        System.out.println(book);

        book.update(
                "Advanced Java",
                "John Smith",
                "Computer Science",
                2025
        );

        System.out.println("\nUpdated Record:");
        System.out.println(book);
    }
}
