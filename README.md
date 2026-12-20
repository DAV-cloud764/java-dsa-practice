# Java Data Structures & Algorithms (DSA) Practice

Step-by-step implementation and Big O analysis of core data structures in pure Java.

## Progress Roadmap

- [x] **01. Big O Notation & Arrays** (`src/arrays/`)
  - Fixed-size memory, O(1) index access, O(n) traversal and resizing.
  - Practice: `maxArray.java` — Finding the maximum value in O(n) time.
  - Practice: `DynamicArray.java` — Java ArrayList initialization, safe reverse-index removal in O(n), linear search with `indexOf` in O(n), and O(1) indexed element updates.
  - Practice: `ReverseArray.java` — In-place array reversal using the two-pointer technique in O(n) time and O(1) auxiliary space.

  **Additional Practice: Array Fundamentals & Traversal**
  - Practice: `ArrayBasics.java` — Array declaration, initialization, indexed access, updating elements, retrieving array length, and basic traversal.
  - Practice: `ArrayStudentMarks.java` — Applying array operations to a student marks example, including accessing and updating marks and displaying all elements.
  - Understanding zero-based indexing and valid array boundaries (0 to `length - 1`).
  - Practicing forward traversal using `i++`.
  - Practicing backward traversal using `i--`.
  - Practicing step-based traversal using `i += 2`.
  - Understanding `for` loop initialization, conditions, and update expressions.
  - Identifying and preventing `ArrayIndexOutOfBoundsException` and off-by-one errors.

  **Complexity Analysis:**
  - Indexed element access: O(1).
  - Indexed element update: O(1).
  - Array length retrieval: O(1).
  - Forward and backward traversal: O(n).
  - Step-based traversal: O(n).

  **Additional Practice: Array Aggregation**

  - Practice: `ArrayAggregation.java` — Processing student marks to calculate the total, average, maximum, and minimum values.
  - Sum calculation using an accumulator variable initialized to zero.
  - Understanding the accumulator pattern and the identity element for addition.
  - Average calculation using floating-point division and explicit type casting (`double`).
  - Understanding the difference between integer division and floating-point division.
  - Finding the maximum value using conditional comparisons.
  - Finding the minimum value using conditional comparisons.
  - Initializing maximum and minimum variables using the first array element.
  - Understanding why printing results after traversal is important.

  **Complexity Analysis:**
  - Sum calculation: O(n).
  - Average calculation after calculating the sum: O(1).
  - Maximum value search: O(n).
  - Minimum value search: O(n).
  - Complete implementation using separate traversals: O(n) time and O(1) auxiliary space.

  **Additional Practice: Array Aggregation**

  - Practice: `ArrayAggregation.java` — Processing student marks to calculate the total, average, maximum, and minimum values.
  - Sum calculation using an accumulator variable initialized with zero.
  - Understanding the accumulator pattern and the identity element for addition.
  - Average calculation using floating-point division and explicit type casting (`double`).
  - Understanding integer division versus floating-point division.
  - Finding maximum and minimum values using conditional comparisons.
  - Initializing maximum and minimum variables using the first array element.
  - Combining sum, maximum, and minimum calculations into a single traversal.
  - Understanding how single-pass processing reduces repeated array traversal.

  **Complexity Analysis:**
  - Sum calculation: O(n).
  - Average calculation after sum calculation: O(1).
  - Maximum and minimum search: O(n) each when performed separately.
  - Combined single-pass aggregation: O(n) time and O(1) auxiliary space.

  **Additional Practice: Array Insertion**

  - Practice: `ArrayInsertion.java` — Inserting a new element at a specified position in a fixed-capacity array.
  - Understanding the difference between array capacity and logical size.
  - Shifting existing elements to the right to create space for a new element.
  - Using backward traversal (`i--`) to prevent overwriting existing elements.
  - Inserting elements at a specified index.
  - Updating the logical size after successful insertion.
  - Understanding insertion at the beginning, middle, and end of an array.

  **Complexity Analysis:**
  - Insertion at the beginning: O(n).
  - Insertion in the middle: O(n).
  - Insertion at the end: O(1), when unused capacity is available.
  - Auxiliary space: O(1) when sufficient capacity is available.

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
