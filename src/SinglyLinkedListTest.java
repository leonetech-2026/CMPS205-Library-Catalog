
public class SinglyLinkedListTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(
            String name, boolean condition) {

        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    private static LibraryRecord book(String id) {
        return new LibraryRecord(
                id,
                "Book " + id,
                "Test Author",
                "Computer Science",
                2024
        );
    }

    public static void main(String[] args) {

        SinglyLinkedList list =
                new SinglyLinkedList();

        System.out.println(
                "CMPS 205 - SINGLY LINKED LIST TEST"
        );

        // Test empty list
        check("Initially empty", list.isEmpty());
        check("Empty size", list.size() == 0);
        check("Find in empty list",
                list.find("LIB001") == null);
        check("Delete from empty list",
                !list.delete("LIB001"));

        // Insert three records
        check("Insert LIB001",
                list.insert(book("LIB001")));
        check("Insert LIB002",
                list.insert(book("LIB002")));
        check("Insert LIB003",
                list.insert(book("LIB003")));
        check("Size after insertion",
                list.size() == 3);

        // Search
        check("Find LIB002",
                list.find("LIB002") != null);
        check("Unknown ID",
                list.find("LIB999") == null);

        // Duplicate ID
        check("Reject duplicate",
                !list.insert(book("LIB001")));
        check("Size unchanged",
                list.size() == 3);

        // Update
        check("Update LIB002",
                list.update(
                        "LIB002",
                        "Advanced Java",
                        "John Smith",
                        "Programming",
                        2025
                ));

        check("Updated title",
                list.find("LIB002")
                        .getTitle()
                        .equals("Advanced Java"));

        check("Reject unknown update",
                !list.update(
                        "LIB999",
                        "Missing Book",
                        "Unknown",
                        "Other",
                        2024
                ));

        // Delete head
        check("Delete head",
                list.delete("LIB001"));
        check("Head removed",
                list.find("LIB001") == null);

        // Delete tail
        check("Delete tail",
                list.delete("LIB003"));

        // Delete last remaining node
        check("Delete final node",
                list.delete("LIB002"));

        check("Empty after deletions",
                list.isEmpty());

        // Reuse list after becoming empty
        check("Insert after empty",
                list.insert(book("LIB004")));

        check("Find new record",
                list.find("LIB004") != null);

        // Display remaining record
        System.out.println("\nRemaining Records:");
        list.display();

        System.out.println(
                "\nTests passed: " + passed
        );

        System.out.println(
                "Tests failed: " + failed
        );

        if (failed > 0) {
            throw new AssertionError(
                    failed + " test(s) failed."
            );
        }
    }
}
