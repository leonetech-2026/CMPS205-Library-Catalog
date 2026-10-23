
public class LibrarySorterTest {

    private static int passed = 0;

    private static void check(String name,
                              boolean condition) {

        if (!condition) {
            throw new AssertionError(
                    "FAILED: " + name
            );
        }

        passed++;
        System.out.println("PASS: " + name);
    }

    private static LibraryRecord book(
            String id, String title) {

        return new LibraryRecord(
                id, title, "Test Author",
                "Education", 2024
        );
    }

    public static void main(String[] args) {

        DynamicArray array = new DynamicArray();

        array.insert(book("LIB003", "Python"));
        array.insert(book("LIB001", "Algorithms"));
        array.insert(book("LIB004", "Java"));
        array.insert(book("LIB002", "Databases"));

        LibrarySorter.sortByTitle(array);

        check("First title is Algorithms",
                array.get(0).getTitle()
                        .equals("Algorithms"));

        check("Second title is Databases",
                array.get(1).getTitle()
                        .equals("Databases"));

        check("Third title is Java",
                array.get(2).getTitle()
                        .equals("Java"));

        check("Fourth title is Python",
                array.get(3).getTitle()
                        .equals("Python"));

        LibrarySorter.sortById(array);

        check("First ID is LIB001",
                array.get(0).getId()
                        .equals("LIB001"));

        check("Last ID is LIB004",
                array.get(3).getId()
                        .equals("LIB004"));

        LibraryRecord found =
                LibrarySorter.binarySearchById(
                        array, "LIB003"
                );

        check("Binary search finds LIB003",
                found != null &&
                        found.getTitle().equals("Python"));

        check("Unknown ID returns null",
                LibrarySorter.binarySearchById(
                        array, "LIB999") == null);

        DynamicArray empty = new DynamicArray();

        check("Empty array returns null",
                LibrarySorter.binarySearchById(
                        empty, "LIB001") == null);

        check("Null ID returns null",
                LibrarySorter.binarySearchById(
                        array, null) == null);

        System.out.println(
                "\nTests passed: " + passed
        );
        System.out.println("Tests failed: 0");
    }
}
