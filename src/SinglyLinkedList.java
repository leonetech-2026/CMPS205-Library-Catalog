
public class SinglyLinkedList {

    // Each node stores a record and a link
    // to the next node.
    private static class Node {
        LibraryRecord data;
        Node next;

        Node(LibraryRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // INSERT: Add a record at the end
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

        Node newNode = new Node(record);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
        return true;
    }

    // SEARCH: Find a record by its ID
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

    // UPDATE: Modify an existing record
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

    // DELETE: Remove a record by its ID
    public boolean delete(String id) {

        if (head == null) {
            return false;
        }

        // Delete the head node
        if (head.data.getId().equals(id)) {

            head = head.next;
            size--;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node previous = head;
        Node current = head.next;

        while (current != null) {

            if (current.data.getId().equals(id)) {

                previous.next = current.next;

                if (current == tail) {
                    tail = previous;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // TRAVERSE: Display all records
    public void display() {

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

    // Return number of records
    public int size() {
        return size;
    }

    // Check whether the list is empty
    public boolean isEmpty() {
        return size == 0;
    }
}
