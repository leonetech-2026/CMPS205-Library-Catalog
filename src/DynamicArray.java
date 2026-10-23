
public class DynamicArray {

    private LibraryRecord[] records;
    private int size;

    private static final int DEFAULT_CAPACITY = 4;

    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }

    public DynamicArray(int initialCapacity) {

        if (initialCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero."
            );
        }

        records = new LibraryRecord[initialCapacity];
        size = 0;
    }

    // Increase capacity when full
    private void ensureCapacity() {

        if (size < records.length) {
            return;
        }

        int newCapacity = records.length * 2;

        LibraryRecord[] largerArray =
                new LibraryRecord[newCapacity];

        for (int i = 0; i < size; i++) {
            largerArray[i] = records[i];
        }

        records = largerArray;
    }

    // Insert a new library record
    public boolean insert(LibraryRecord record) {

        if (record == null) {
            return false;
        }

        if (find(record.getId()) != null) {
            System.out.println(
                    "Duplicate ID: " + record.getId()
            );
            return false;
        }

        ensureCapacity();

        records[size] = record;
        size++;

        return true;
    }

    // Find record by ID
    public LibraryRecord find(String id) {

        for (int i = 0; i < size; i++) {

            if (records[i].getId().equals(id)) {
                return records[i];
            }
        }

        return null;
    }

    // Update an existing record
    public boolean update(
            String id,
            String title,
            String creator,
            String category,
            int year) {

        LibraryRecord record = find(id);

        if (record == null) {
            return false;
        }
        record.update(
                title, creator, category, year
        );

        return true;
    }

    // Delete record and shift elements
    public boolean delete(String id) {

        for (int i = 0; i < size; i++) {

            if (records[i].getId().equals(id)) {

                for (int j = i; j < size - 1; j++) {
                    records[j] = records[j + 1];
                }

                size--;
                records[size] = null;

                return true;
            }
        }

        return false;
    }

    // Retrieve record by index
    public LibraryRecord get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index
            );
        }

        return records[index];
    }

    // Replace record at an existing index
    public void set(int index, LibraryRecord record) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index
            );
        }

        if (record == null) {
            throw new IllegalArgumentException(
                    "Record cannot be null."
            );
        }

        records[index] = record;
    }

    // Display all records
    public void display() {

        if (size == 0) {
            System.out.println(
                    "The library catalog is empty."
            );
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(records[i]);
        }
    }

    // Remove all records
    public void clear() {

        for (int i = 0; i < size; i++) {
            records[i] = null;
        }

        size = 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return records.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
