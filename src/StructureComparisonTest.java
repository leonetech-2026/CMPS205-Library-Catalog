
public class StructureComparisonTest {

    public static void main(String[] args) {

        SinglyLinkedList singly =
                new SinglyLinkedList();

        DoublyLinkedList doubly =
                new DoublyLinkedList();

        DynamicArray dynamic =
                new DynamicArray();

        // Use the same sample data in each structure
        for (int i = 1; i <= 20; i++) {

            String id = String.format("LIB%03d", i);
            String title = "Library Book " + i;

            singly.insert(new LibraryRecord(
                    id, title, "Author " + i,
                    "Education", 2020 + (i % 6)
            ));

            doubly.insert(new LibraryRecord(
                    id, title, "Author " + i,
                    "Education", 2020 + (i % 6)
            ));

            dynamic.insert(new LibraryRecord(
                    id, title, "Author " + i,
                    "Education", 2020 + (i % 6)
            ));
        }

        System.out.println(
                "CMPS 205 - STRUCTURE COMPARISON"
        );

        System.out.println(
                "Singly Linked List Size: " + singly.size()
        );

        System.out.println(
                "Doubly Linked List Size: " + doubly.size()
        );

        System.out.println(
                "Dynamic Array Size: " + dynamic.size()
        );

        System.out.println(
                "Dynamic Array Capacity: "
                        + dynamic.capacity()
        );

        String searchId = "LIB010";

        System.out.println("\nSEARCH FOR " + searchId);

        System.out.println(
                "Singly: " + singly.find(searchId)
        );

        System.out.println(
                "Doubly: " + doubly.find(searchId)
        );

        System.out.println(
                "Dynamic: " + dynamic.find(searchId)
        );

        // Delete the same record in all structures
        singly.delete("LIB005");
        doubly.delete("LIB005");
        dynamic.delete("LIB005");

        System.out.println("\nAFTER DELETION:");

        System.out.println(
                "Singly Size: " + singly.size()
        );

        System.out.println(
                "Doubly Size: " + doubly.size()
        );

        System.out.println(
                "Dynamic Size: " + dynamic.size()
        );

        // Check consistent behavior
        boolean consistent =
                singly.size() == 19
                        && doubly.size() == 19
                        && dynamic.size() == 19
                        && singly.find("LIB005") == null
                        && doubly.find("LIB005") == null
                        && dynamic.find("LIB005") == null;

        System.out.println(
                "\nComparison Result: "
                        + (consistent ? "PASS" : "FAIL")
        );

        if (!consistent) {
            throw new AssertionError(
                    "Data structures behaved differently."
            );
        }
    }
}
