
public class DoublyLinkedListTest {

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

        DoublyLinkedList list =
                new DoublyLinkedList();

        System.out.println(
                "CMPS 205 - DOUBLY LINKED LIST TEST"
        );

        // Empty list tests
        check("Initially empty", list.isEmpty());
        check("Initial size is zero", list.size() == 0);
        check("First record is null",
                list.getFirst() == null);
        check("Last record is null",
                list.getLast() == null);
        check("Find in empty list",
                list.find("LIB001") == null);
        check("Delete in empty list",
                !list.delete("LIB001"));

        // Insert first record
        check("Insert LIB001",
                list.insert(book("LIB001")));
        check("Size is one", list.size() == 1);
        check("Head is LIB001",
                list.getFirst().getId().equals("LIB001"));
        check("Tail is LIB001",
                list.getLast().getId().equals("LIB001"));

        // Insert more records
        check("Insert LIB002",
                list.insert(book("LIB002")));
        check("Insert LIB003",
                list.insert(book("LIB003")));
        check("Size is three", list.size() == 3);
        check("Find LIB002",
                list.find("LIB002") != null);

        // Duplicate ID tests
        check("Reject duplicate ID",
                !list.insert(book("LIB001")));
        check("Size unchanged after duplicate",
                list.size() == 3);

        // Update tests
        check("Update LIB002",
                list.update(
                        "LIB002",
                        "Advanced Java",
                        "John Smith",
                        "Programming",
                        2025
                ));

        check("Updated title is correct",
                list.find("LIB002")
                        .getTitle().equals("Advanced Java"));

        check("Reject unknown update",
                !list.update(
                        "LIB999",
                        "Missing Book",
                        "Unknown",
                        "Other",
                        2024
                ));

        // Forward traversal
        System.out.println("\nFORWARD TRAVERSAL:");
        list.displayForward();

        // Reverse traversal
        System.out.println("\nREVERSE TRAVERSAL:");
        list.displayReverse();

        // Delete head
        check("Delete head LIB001",
                list.delete("LIB001"));
        check("New head is LIB002",
                list.getFirst().getId().equals("LIB002"));

        // Delete tail
        check("Delete tail LIB003",
                list.delete("LIB003"));
        check("New tail is LIB002",
                list.getLast().getId().equals("LIB002"));

        // Delete final node
        check("Delete last remaining node",
                list.delete("LIB002"));
        check("List empty after deletions",
                list.isEmpty());
        check("Head null after deletions",
                list.getFirst() == null);
        check("Tail null after deletions",
                list.getLast() == null);

        // Reinsert after emptying list
        check("Insert after empty",
                list.insert(book("LIB004")));
        check("New head is LIB004",
                list.getFirst().getId().equals("LIB004"));
        check("New tail is LIB004",
                list.getLast().getId().equals("LIB004"));

        // Delete unknown ID
        check("Reject unknown deletion",
                !list.delete("LIB999"));

        System.out.println("\nFINAL RECORD:");
        list.displayForward();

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
