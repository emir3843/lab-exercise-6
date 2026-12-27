# Lab 6 – Homework

**Name:** Emir Böke  **Student ID:** 240446601  **Date:** 24.11.2026

## A. Operation Complexity Analysis

| Operation | Singly Linked List (head) | Doubly Linked List (head + tail) | Stack (top) | Queue (front + rear) |
|---|---|---|---|---|
| Insert at beginning | O(1) | O(1) | O(1) – push | N/A* (queue only inserts at rear) |
| Insert at end | O(n) – must traverse to last node | O(1) – using tail | N/A* (O(n) if forced) | O(1) – enqueue at rear |
| Delete from beginning | O(1) | O(1) | O(1) – pop | O(1) – dequeue at front |
| Delete from end | O(n) – need the node before last | O(1) – tail.prev | N/A* (O(n) if forced) | N/A* (O(n), need node before rear) |
| Access the middle element | O(n) | O(n) | O(n) | O(n) |
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Peek at first/top element | O(1) | O(1) | O(1) | O(1) |

\* N/A: not a standard operation of that ADT. A stack only works on its top, a queue inserts at the rear and removes from the front.

## B. Scenarios

**Scenario 1 – insert and delete at the beginning frequently**
- Choice: **Stack** (or a singly linked list). Both operations happen at the same end (LIFO), which is what a stack does.
- Insert at beginning (push): O(1); delete from beginning (pop): O(1).

**Scenario 2 – playlist, forward and backward, frequently removes the last song**
- Choice: **Doubly Linked List** with head and tail.
- Each node has both `next` and `prev`, so we can move forward and backward. A singly linked list can only move forward, and to delete the last node it must traverse the whole list to find the node before it.
- Delete last element: Singly Linked List → **O(n)**; Doubly Linked List (with tail) → **O(1)** (`tail = tail.prev; tail.next = null;`).

**Scenario 3 – printer, first submitted document printed first**
- Choice: **Queue** (FIFO).
- Insertion (enqueue at rear): O(1); deletion (dequeue at front): O(1).
- A stack is LIFO: the last submitted document would be printed first, and the first documents could wait for a very long time. This is unfair and does not match the requirement.

## C. Sequence Analysis

Initial list: (Head) 10 → 20 → 30 → 40 → 50 → null (no tail pointer)

| # | Operation | Resulting list | Complexity |
|---|---|---|---|
| 1 | Insert 5 at the beginning | 5 → 10 → 20 → 30 → 40 → 50 | O(1) |
| 2 | Insert 60 at the end | 5 → 10 → 20 → 30 → 40 → 50 → 60 | O(n) |
| 3 | Delete the node containing 30 | 5 → 10 → 20 → 40 → 50 → 60 | O(n) |
| 4 | Search for 40 | (found, list unchanged) | O(n) |
| 5 | Delete the last node | 5 → 10 → 20 → 40 → 50 | O(n) |
| 6 | Access the middle element | middle = 20 (index 2 of 5) | O(n) |

**a.** See the table above.

**b.** Operations 2, 3, 4, 5 and 6 require traversing the list. Only operation 1 (insert at beginning) does not, because it only uses `head`.

**c.** With a doubly linked list that has head and tail references, deleting the last node becomes **O(1)** instead of O(n), because `tail.prev` directly gives the new last node.

**d.** With 10,000 elements, all the O(n) operations become much more expensive: **insert at end (2), delete a given value (3), search (4), delete last node (5) and access the middle (6)**. Insert at the beginning (1) stays O(1) and takes the same time.
