
public class PerformanceBenchmark {

    public static void main(String[] args) {

        int[] sizes = {100, 1000, 5000, 10000};

        System.out.println("==================================");
        System.out.println("CMPS 205 - PERFORMANCE BENCHMARK");
        System.out.println("==================================");

        for (int n : sizes) {

            DynamicArray array = new DynamicArray();

            long startInsert = System.nanoTime();

            for (int i = 1; i <= n; i++) {
                String id = String.format("LIB%06d", i);

                LibraryRecord record = new LibraryRecord(
                        id,
                        "Book " + i,
                        "Author " + i,
                        "Education",
                        2026
                );

                array.insert(record);
            }

            long endInsert = System.nanoTime();

            long startSort = System.nanoTime();
            LibrarySorter.sortByTitle(array);
            long endSort = System.nanoTime();

            LibrarySorter.sortById(array);

            String targetId = String.format("LIB%06d", n / 2);

            long startSearch = System.nanoTime();
            LibrarySorter.binarySearchById(array, targetId);
            long endSearch = System.nanoTime();

            System.out.println();
            System.out.println("Records: " + n);
            System.out.printf(
                    "Insertion Time: %.3f ms%n",
                    (endInsert - startInsert) / 1_000_000.0
            );
            System.out.printf(
                    "Title Sorting Time: %.3f ms%n",
                    (endSort - startSort) / 1_000_000.0
            );
            System.out.printf(
                    "Binary Search Time: %.6f ms%n",
                    (endSearch - startSearch) / 1_000_000.0
            );
        }

        System.out.println();
        System.out.println("Benchmark completed.");
    }
}
