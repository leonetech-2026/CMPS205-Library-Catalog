
public class DoublyLinkedList {

    // Node stores a record and two links.
    private static class Node {
        LibraryRecord data;
        Node previous;
        Node next;

        Node(LibraryRecord data) {
            this.data = data;
            this.previous = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // INSERT: Add a new record at the end.
    public boolean insert(LibraryRecord record) {

        if (record == null) {
            return false;
        }

        // Reject duplicate IDs.
        if (find(record.getId()) != null) {
            System.out.println(
                    "Duplicate ID: " + record.getId()
            );
            return false;
        }

        Node newNode = new Node(record);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }

        size++;
        return true;
    }

    // FIND: Search by unique record ID.
    public LibraryRecord find(String id) {

        Node current = head;

        while (current != null) {
            if (current.data.getId().equals(id)) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // UPDATE: Modify an existing record.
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

    // DELETE: Remove a record by ID.
    public boolean delete(String id) {

        Node current = head;

        while (current != null) {

            if (current.data.getId().equals(id)) {

                // Connect previous node to next node.
                if (current.previous == null) {
                    head = current.next;
                } else {
                    current.previous.next =
                            current.next;
                }

                // Connect next node to previous node.
                if (current.next == null) {
                    tail = current.previous;
                } else {
                    current.next.previous =
                            current.previous;
                }

                current.next = null;
                current.previous = null;

                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // FORWARD TRAVERSAL: Head to tail.
    public void displayForward() {

        if (head == null) {
            System.out.println(
                    "The library catalog is empty."
            );
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // REVERSE TRAVERSAL: Tail to head.
    public void displayReverse() {

        if (tail == null) {
            System.out.println(
                    "The library catalog is empty."
            );
            return;
        }

        Node current = tail;

        while (current != null) {
            System.out.println(current.data);
            current = current.previous;
        }
    }

    // Return first record.
    public LibraryRecord getFirst() {
        return head == null ? null : head.data;
    }

    // Return last record.
    public LibraryRecord getLast() {
        return tail == null ? null : tail.data;
    }

    // Return number of records.
    public int size() {
        return size;
    }

    // Check whether list is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Create an array snapshot for sorting and searching.
    public DynamicArray toDynamicArray() {

        DynamicArray result = new DynamicArray();

        Node current = head;

        while (current != null) {
            result.insert(current.data);
            current = current.next;
        }

        return result;
    }

}
