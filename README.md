# CMPS 205 — Personal Library Catalog Management System

## Project Overview

This project is a Java-based, menu-driven Personal Library Catalog Management System developed for CMPS 205: Data Structures and Algorithms II.

The application allows users to manage library records while demonstrating the implementation and performance of custom data structures, sorting algorithms, and searching techniques.

## Features

- Add new library records
- Search for records using unique IDs
- Update existing records
- Delete library records
- Display all records
- Sort records alphabetically by title
- Perform binary searches by record ID
- Traverse a doubly linked list in reverse order
- Validate user input and reject duplicate record IDs
- Automatically load 20 sample library records

## Data Structures Implemented

**1. Singly Linked List**

A custom singly linked list supporting insertion, searching, updating, deletion, and forward traversal.

**2. Doubly Linked List**

A custom doubly linked list supporting insertion, searching, updating, deletion, forward traversal, and reverse traversal.

**3. Dynamic Array**

A custom array-backed data structure supporting automatic capacity expansion, insertion, searching, updating, deletion, and indexed access.

## Algorithms Implemented

- **Insertion Sort:** Sorts library records alphabetically by title.
- **Binary Search:** Searches for a record by its unique ID after sorting records by ID.
- **Linear Search:** Supports record lookup within the custom data structures.

## Technologies

- Java
- IntelliJ IDEA
- Java Development Kit (JDK) 25
- Git and GitHub

## Running the Application

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Ensure a compatible Java JDK is configured.
4. Open `src/LibraryApp.java`.
5. Run the `LibraryApp` class.
6. Follow the console menu to manage library records.

## Testing

The project includes automated test programs for the custom data structures and algorithms.

Verified test results include:

| Test | Result |
|---|---|
| Singly Linked List | 22 passed, 0 failed |
| Doubly Linked List | 31 passed, 0 failed |
| Dynamic Array | 29 passed, 0 failed |
| Library Sorting and Searching | 10 passed, 0 failed |
| Structure Comparison | PASS |

Additional application testing covers record creation, searching, updating, deletion, input validation, and traversal.

## Performance Benchmarking

The project includes two benchmark programs:

- `PerformanceBenchmark.java` — measures insertion, title sorting, and binary search times.
- `StructureBenchmark.java` — compares insertion performance across singly linked lists, doubly linked lists, and dynamic arrays.

Benchmark input sizes:

- 100 records
- 1,000 records
- 5,000 records
- 10,000 records

Benchmark results are dependent on the runtime environment and may vary between executions.

## Project Screenshots

Screenshots documenting the implementation, testing, and benchmarking are available in the `screenshots/` directory.

## Project Structure

```text
CMPS205_LibraryCatalog/
├── src/
│   ├── LibraryRecord.java
│   ├── LibraryApp.java
│   ├── SinglyLinkedList.java
│   ├── DoublyLinkedList.java
│   ├── DynamicArray.java
│   ├── LibrarySorter.java
│   ├── RecordTest.java
│   ├── SinglyLinkedListTest.java
│   ├── DoublyLinkedListTest.java
│   ├── DynamicArrayTest.java
│   ├── LibrarySorterTest.java
│   ├── StructureComparisonTest.java
│   ├── PerformanceBenchmark.java
│   └── StructureBenchmark.java
├── screenshots/
├── .gitignore
└── README.md
```

## Author

George Sesay

**Course:** CMPS 205 — Data Structures and Algorithms II

**Project:** Week - Five (5) Individual Final Project

## Conclusion

The Personal Library Catalog Management System demonstrates practical applications of linked lists, dynamic arrays, insertion sorting, binary searching, input validation, automated testing, and performance analysis using Java.
