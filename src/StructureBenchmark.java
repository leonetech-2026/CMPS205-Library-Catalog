
public class StructureBenchmark {

    public static void main(String[] args) {

        int[] sizes = {100, 1000, 5000, 10000};

        System.out.println("========================================");
        System.out.println("CMPS 205 - DATA STRUCTURE BENCHMARK");
        System.out.println("========================================");

        for (int n : sizes) {

            // Create sample records before timing
            LibraryRecord[] sample = new LibraryRecord[n];

            for (int i = 0; i < n; i++) {
                sample[i] = new LibraryRecord(
                        "LIB" + (i + 1),
                        "Book " + (i + 1),
                        "Author " + (i + 1),
                        "Education",
                        2026
                );
            }

            SinglyLinkedList singly = new SinglyLinkedList();
            DoublyLinkedList doubly = new DoublyLinkedList();
            DynamicArray dynamic = new DynamicArray();

            // Singly linked list insertion
            long start = System.nanoTime();

            for (LibraryRecord record : sample) {
                singly.insert(record);
            }

            long singlyTime = System.nanoTime() - start;

            // Doubly linked list insertion
            start = System.nanoTime();

            for (LibraryRecord record : sample) {
                doubly.insert(record);
            }

            long doublyTime = System.nanoTime() - start;

            // Dynamic array insertion
            start = System.nanoTime();

            for (LibraryRecord record : sample) {
                dynamic.insert(record);
            }

            long dynamicTime = System.nanoTime() - start;

            System.out.println();
            System.out.println("Records: " + n);

            System.out.printf(
                    "Singly Linked List: %.3f ms%n",
                    singlyTime / 1_000_000.0
            );

            System.out.printf(
                    "Doubly Linked List: %.3f ms%n",
                    doublyTime / 1_000_000.0
            );

            System.out.printf(
                    "Dynamic Array: %.3f ms%n",
                    dynamicTime / 1_000_000.0
            );

            // Confirm all records were inserted
            if (singly.size() != n ||
                    doubly.size() != n ||
                    dynamic.size() != n) {
                throw new IllegalStateException(
                        "Insertion count mismatch!"
                );
            }
        }

        System.out.println();
        System.out.println("Structure benchmark completed.");
    }
}
