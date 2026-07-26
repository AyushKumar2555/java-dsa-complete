# Java DSA — Complete Resource (Teacher Notes + Code)

Everything from your teacher's `.rar` packs is extracted, cleaned (Eclipse junk removed), and arranged in learning order.

**Total:** ~90 Java files · ~80 notes · 13 topics

---

## How to study (recommended order)

| # | Topic | Folder | What you get |
|---|--------|--------|--------------|
| 1 | Introduction to DSA | `01-Introduction/` | What is DSA, DS vs Algorithm, syllabus overview |
| 2 | Time & Space Complexity | `02-Complexity/` | Big-O notes, problems, images, factor coding |
| 3 | Array | `03-Array/` | Theory + largest element, reverse array |
| 4 | String | `04-String/` | Distinct character problems |
| 5 | Linked List | `05-LinkedList/` | Singly / doubly / circular / reverse / generic |
| 6 | Stack | `06-Stack/` | Array stack + parenthesis & expression notes |
| 7 | Queue | `07-Queue/` | Array & LinkedList implementations |
| 8 | Recursion | `08-Recursion/` | Factorial, sum, print N |
| 9 | Searching | `09-Searching/` | Linear & Binary (iterative + recursive) |
| 10 | Sorting | `10-Sorting/` | Bubble, Selection, Insertion, Merge, Quick |
| 11 | Tree & AVL | `11-Tree/` | BST, delete, height, balance, AVL code |
| 12 | Graph | `12-Graph/` | Adjacency list, BFS/DFS notes + code |
| 13 | Dynamic Programming | `13-Dynamic-Programming/` | Fibonacci, Climbing Stairs (memo/tab) |

---

## Folder layout (every topic)

```
0X-TopicName/
  notes/     → theory & step-by-step explanations (.txt)
  coding/    → Java projects (each has src/*.java)
  problems/  → practice questions (Complexity only)
  images/    → diagrams (Complexity only)
```

Open any `coding/<project>/src/*.java` in VS Code / IntelliJ / Eclipse and run the `main` method.

---

## Topic details

### 01 — Introduction
- `what-is-dsa.txt` — why DSA matters
- `ds-and-algo.txt` — Data Structure vs Algorithm + max example
- `syllabus-overview.txt` — full course map from teacher

### 02 — Complexity
- Notes: Big-O, O(1) … O(n!), time & space complexity
- `problems/` — practice complexity questions
- `images/` — growth graphs
- Coding: all factors of a number (two approaches)

### 03 — Array
- Notes: what is array, initialization
- Coding: array demo, largest element, reverse in place

### 04 — String
- Coding: distinct characters (2 versions)

### 05 — Linked List
- Notes: what / types / when to use / circular
- Coding: singly, doubly, circular, reverse, generic

### 06 — Stack
- Notes: stack basics, balanced parentheses, expression evaluation
- Coding: array-based stack + exceptions

### 07 — Queue
- Notes: what is queue
- Coding: array queue (2 versions), linked-list queue

### 08 — Recursion
- Notes: what is recursion
- Coding: factorial, find sum, print natural numbers

### 09 — Searching
- Notes: what is algorithm, searching overview
- Coding: linear & binary search (loop + recursion)

### 10 — Sorting
- Notes: bubble / selection / merge / quick explanations
- Coding:
  - bubble-sort, selection-sort, insertion-sort
  - merge-sort, merging-two-sorted-array
  - quick-sort

### 11 — Tree
- Notes: tree, binary tree, BST, height, balance, rotations, delete steps
- Coding: BST insert/search, delete node, height
- `AVL-Tree/` — full AVL implementation

### 12 — Graph
- Notes: BFS & DFS theory + step-by-step
- Coding: adjacency list graphs, DFS demo

### 13 — Dynamic Programming
- Notes: what is DP, Fibonacci top-down/bottom-up, climbing stairs
- Coding: Fibonacci recursion, memoization (array & map)

---

## Syllabus checklist (from teacher)

**Data Structures**
- [x] Array
- [x] LinkedList
- [x] Stack
- [x] Queue
- [x] Tree (+ AVL)
- [x] Graph
- [ ] Map *(not in the rar packs yet)*

**Algorithms**
- [x] Time and Space complexity
- [x] Searching
- [x] Sorting
- [x] Recursion
- [x] Divide and Conquer (Merge / Quick sort)
- [x] DP
- [ ] Greedy
- [ ] Brute force (as separate module)
- [ ] Backtracking
- [ ] Sliding window

---

## Tips

1. Study **notes → coding** for each topic.
2. For Complexity, solve `problems/` after reading Big-O notes.
3. Sorting: learn Bubble → Selection → Insertion → Merge → Quick.
4. Tree: finish BST before opening `AVL-Tree`.
5. Original `.rar` files are still in the parent `DSA-JAVA` folder as backup.
