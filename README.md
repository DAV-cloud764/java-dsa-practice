# Java Data Structures & Algorithms (DSA) Practice

Step-by-step implementation and Big O analysis of core data structures in pure Java.

## Progress Roadmap

- [x] **01. Big O Notation & Arrays** (`src/arrays/`)
  - Fixed-size memory, O(1) index access, O(n) traversal and resizing.
  - Practice: `maxArray.java` — Finding the maximum value in O(n) time.
  - Practice: `DynamicArray.java` — Java ArrayList initialization, safe reverse-index removal in O(n), linear search with `indexOf` in O(n), and O(1) indexed element updates.
  - Practice: `ReverseArray.java` — In-place array reversal using the two-pointer technique in O(n) time and O(1) auxiliary space.

- [ ] **02. Linked Lists** (`src/linkedlists/`) — *In Progress*

  **Lesson 1: Node Creation, Connections & Traversal**
  - Understanding the concept and structure of a Singly Linked List.
  - Creating a `Node` class with two fields:
    - `data` — Stores the actual value.
    - `next` — Stores a reference to the next node.
  - Understanding node references and how individual nodes connect.
  - Creating and connecting multiple Node objects.
  - Understanding the `head` reference as the starting point of the linked list.
  - Traversing a linked list using a temporary `current` reference until `null` is reached.

  **Practical Implementations:**
  - `Node.java` — Defines a node containing data and a reference to the next node.
  - `Main.java` — Creates four nodes (5, 10, 15, 20), connects them, and traverses the linked list.

  **Complexity Analysis:**
  - Node creation: O(1).
  - Traversal: O(n), where n is the number of nodes.

  **Upcoming Lessons:**
  - Insertion at the beginning, middle, and end.
  - Deletion of nodes.
  - Searching and updating elements.
  - Reversing a linked list.
  - Doubly and Circular Linked Lists.

- [ ] **03. Stacks** (`src/stacks/`)

- [ ] **04. Queues** (`src/queues/`)

- [ ] **05. Heaps / Priority Queues** (`src/heaps/`)

- [ ] **06. HashMaps** (`src/hashmap/`)

- [ ] **07. Binary Search Trees (BST)** (`src/trees/`)

- [ ] **08. Sets** (`src/sets/`)
