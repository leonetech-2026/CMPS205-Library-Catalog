
import java.util.Scanner;

public class LibraryApp {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final DoublyLinkedList catalog =
            new DoublyLinkedList();

    public static void main(String[] args) {

        loadSampleRecords();

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1 -> addRecord();
                case 2 -> findRecord();
                case 3 -> updateRecord();
                case 4 -> deleteRecord();
                case 5 -> displayAll();
                case 6 -> displaySortedByTitle();
                case 7 -> binarySearch();
                case 8 -> displayReverse();
                case 9 -> {
                    System.out.println(
                            "Thank you for using Library Catalog."
                    );
                    running = false;
                }
                default -> System.out.println(
                        "Invalid menu choice. Choose 1 to 9."
                );
            }
        }
    }

    private static void showMenu() {

        System.out.println(
                "\n=================================="
        );
        System.out.println(
                " PERSONAL LIBRARY CATALOG SYSTEM"
        );
        System.out.println(
                "=================================="
        );

        System.out.println("1. Add Record");
        System.out.println("2. Find Record by ID");
        System.out.println("3. Update Record");
        System.out.println("4. Delete Record");
        System.out.println("5. Display All Records");
        System.out.println("6. Sort and Display by Title");
        System.out.println("7. Binary Search by ID");
        System.out.println("8. Reverse Traversal");
        System.out.println("9. Exit");
    }

    private static String readText(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                    "Input cannot be empty."
            );
        }
    }

    private static int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid whole number."
                );
            }
        }
    }

    private static int readYear() {

        while (true) {

            int year = readInt("Publication Year: ");

            if (year > 0) {
                return year;
            }

            System.out.println(
                    "Year must be greater than zero."
            );
        }
    }

    private static void addRecord() {

        String id = readText("Record ID: ");

        if (catalog.find(id) != null) {
            System.out.println(
                    "A record with this ID already exists."
            );
            return;
        }

        String title = readText("Title: ");
        String creator = readText("Creator: ");
        String category = readText("Category: ");
        int year = readYear();

        LibraryRecord record = new LibraryRecord(
                id, title, creator, category, year
        );

        if (catalog.insert(record)) {
            System.out.println(
                    "Record added successfully."
            );
        }
    }

    private static void findRecord() {

        String id = readText("Enter Record ID: ");

        LibraryRecord record = catalog.find(id);

        if (record == null) {
            System.out.println("Record not found.");
        } else {
            System.out.println("Found: " + record);
        }
    }

    private static void updateRecord() {

        String id = readText("Record ID to update: ");

        if (catalog.find(id) == null) {
            System.out.println("Record not found.");
            return;
        }

        String title = readText("New Title: ");
        String creator = readText("New Creator: ");
        String category = readText("New Category: ");
        int year = readYear();

        if (catalog.update(
                id, title, creator, category, year)) {

            System.out.println(
                    "Record updated successfully."
            );
        }
    }

    private static void deleteRecord() {

        String id = readText("Record ID to delete: ");

        if (catalog.delete(id)) {
            System.out.println(
                    "Record deleted successfully."
            );
        } else {
            System.out.println("Record not found.");
        }
    }

    private static void displayAll() {

        System.out.println("\nALL LIBRARY RECORDS:");
        catalog.displayForward();

        System.out.println(
                "Total records: " + catalog.size()
        );
    }

    private static void displaySortedByTitle() {

        DynamicArray sorted =
                catalog.toDynamicArray();

        LibrarySorter.sortByTitle(sorted);

        System.out.println(
                "\nLIBRARY RECORDS SORTED BY TITLE:"
        );

        sorted.display();
    }

    private static void binarySearch() {

        String id = readText("Search Record ID: ");

        DynamicArray sorted =
                catalog.toDynamicArray();

        // Binary search requires ID ordering.
        LibrarySorter.sortById(sorted);

        LibraryRecord result =
                LibrarySorter.binarySearchById(
                        sorted, id
                );

        if (result == null) {
            System.out.println("Record not found.");
        } else {
            System.out.println(
                    "Record found: " + result
            );
        }
    }

    private static void displayReverse() {

        System.out.println(
                "\nREVERSE LIBRARY RECORDS:"
        );

        catalog.displayReverse();
    }

    private static void loadSampleRecords() {

        for (int i = 1; i <= 20; i++) {

            String id = String.format(
                    "LIB%03d", i
            );

            LibraryRecord record = new LibraryRecord(
                    id,
                    "Library Book " + i,
                    "Author " + i,
                    "Education",
                    2020 + (i % 6)
            );

            catalog.insert(record);
        }

        System.out.println(
                "Loaded " + catalog.size()
                        + " sample library records."
        );
    }
}
