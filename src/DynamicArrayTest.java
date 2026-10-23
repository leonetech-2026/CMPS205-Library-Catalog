
public class DynamicArrayTest {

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

        System.out.println(
                "CMPS 205 - DYNAMIC ARRAY TEST"
        );

        DynamicArray array = new DynamicArray();

        // Empty array tests
        check("Initially empty", array.isEmpty());
        check("Initial size is zero", array.size() == 0);
        check("Default capacity is four",
                array.capacity() == 4);
        check("Find in empty array",
                array.find("LIB001") == null);
        check("Delete from empty array",
                !array.delete("LIB001"));

        // Insert four records
        check("Insert LIB001",
                array.insert(book("LIB001")));
        check("Insert LIB002",
                array.insert(book("LIB002")));
        check("Insert LIB003",
                array.insert(book("LIB003")));
        check("Insert LIB004",
                array.insert(book("LIB004")));

        check("Size is four", array.size() == 4);
        check("Capacity still four",
                array.capacity() == 4);

        // Fifth insertion triggers growth
        check("Insert LIB005",
                array.insert(book("LIB005")));
        check("Capacity doubled to eight",
                array.capacity() == 8);
        check("Size is five", array.size() == 5);

        // Lookup and search
        check("Find LIB003",
                array.find("LIB003") != null);
        check("Get index zero",
                array.get(0).getId().equals("LIB001"));
        check("Get last valid index",
                array.get(4).getId().equals("LIB005"));

        // Duplicate ID
        check("Reject duplicate",
                !array.insert(book("LIB001")));
        check("Size unchanged after duplicate",
                array.size() == 5);

        // Update
        check("Update LIB002",
                array.update(
                        "LIB002",
                        "Advanced Java",
                        "John Smith",
                        "Programming",
                        2025
                ));

        check("Updated title is correct",
                array.find("LIB002")
                        .getTitle()
                        .equals("Advanced Java"));

        check("Reject unknown update",
                !array.update(
                        "LIB999",
                        "Unknown",
                        "Unknown",
                        "Other",
                        2024
                ));

        // Delete first element
        check("Delete LIB001",
                array.delete("LIB001"));
        check("First element shifted",
                array.get(0).getId().equals("LIB002"));

        // Delete middle element
        check("Delete LIB003",
                array.delete("LIB003"));

        // Delete last element
        check("Delete LIB005",
                array.delete("LIB005"));

        check("Size after deletions",
                array.size() == 2);

        // Invalid index
        boolean invalidIndexCaught = false;

        try {
            array.get(99);
        } catch (IndexOutOfBoundsException e) {
            invalidIndexCaught = true;
        }

        check("Invalid index rejected",
                invalidIndexCaught);

        // Unknown deletion
        check("Reject unknown deletion",
                !array.delete("LIB999"));

        // Remaining records
        System.out.println("\nREMAINING RECORDS:");
        array.display();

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
