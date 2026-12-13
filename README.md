# 🚀 Ultimate LeetCode Solutions & DSA Patterns Command Center

[![LeetCode Profile](https://img.shields.io/badge/LeetCode-Profile-FFA116?style=for-the-badge&logo=leetcode&logoColor=white)](https://leetcode.com/)
[![Language-C++](https://img.shields.io/badge/Language-C++-00599C?style=for-the-badge&logo=c%2B%2B&logoColor=white)](https://isocpp.org/)
[![Language-Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Language-Python](https://img.shields.io/badge/Language-Python-3776AB?style=for-the-badge&logo=python&logoColor=white)](https://www.python.org/)
[![Grit](https://img.shields.io/badge/Consistency-100%25-success?style=for-the-badge&logo=github-actions)](https://github.com/)

> **A curated showcase of LeetCode solutions organized systematically by core DSA Coding Patterns. Engineered for conceptual mastery, structured interview preparation, and algorithmic excellence.**

---

## 📊 Progress Dashboard

| Category | Solved | Target | Status |
| :--- | :---: | :---: | :---: |
| 🟢 **Easy** | `55` | `150` | `40% Complete` |
| 🟡 **Medium** | `53` | `300` | `40% Complete` |
| 🔴 **Hard** | `11` | `100` | `20% Complete` |
| **Total** | **117** | **550** | **40% Completed** |

---

## 🧩 Core DSA Patterns & Masterclass Tracker

This repository categorizes solutions not by data structures alone, but by **underlying coding patterns**. Mastering these patterns helps solve unseen problems in technical interviews.

### 1. Sliding Window (Fixed & Variable)
*Used for arrays or lists to find sub-arrays satisfying certain conditions, avoiding $O(N^2)$ brute-force solutions.*
- 📝 **Concept:** Expand a right pointer, shrink a left pointer when criteria are violated.
- 🎯 **Key Problems:**
  - [LC 3: Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) (Medium)
  - [LC 76: Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard)
  - [LC 438: Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) (Medium)

### 2. Two Pointers
*Useful for sorted arrays or linked lists where we search for pairs or trios matching a specific criteria.*
- 📝 **Concept:** Meet-in-the-middle or read-write pointer structures.
- 🎯 **Key Problems:**
  - [LC 15: 3Sum](https://leetcode.com/problems/3sum/) (Medium)
  - [LC 11: Container With Most Water](https://leetcode.com/problems/container-with-most-water/) (Medium)
  - [LC 167: Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (Easy)

### 3. Fast & Slow Pointers (Tortoise & Hare)
*Mainly used for cycle detection in linked lists, arrays, or finding midpoints.*
- 📝 **Concept:** Move one pointer at speed $1$ and the other at speed $2$. If they meet, a cycle exists.
- 🎯 **Key Problems:**
  - [LC 141: Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) (Easy)
  - [LC 287: Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) (Medium)
  - [LC 234: Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) (Easy)

### 4. Merge Intervals
*Used to deal with overlapping intervals, scheduling, and calendar systems.*
- 📝 **Concept:** Sort intervals by start time, then iterate and merge overlaps.
- 🎯 **Key Problems:**
  - [LC 56: Merge Intervals](https://leetcode.com/problems/merge-intervals/) (Medium)
  - [LC 57: Insert Interval](https://leetcode.com/problems/insert-interval/) (Medium)
  - [LC 252: Meeting Rooms](https://leetcode.com/problems/meeting-rooms/) (Easy)

### 5. Cyclic Sort
*Used when dealing with problems involving arrays containing numbers in a given range (e.g., $1$ to $N$).*
- 📝 **Concept:** Swap numbers to their correct index ($nums[i]$ should be at index $nums[i] - 1$).
- 🎯 **Key Problems:**
  - [LC 41: First Missing Positive](https://leetcode.com/problems/first-missing-positive/) (Hard)
  - [LC 268: Missing Number](https://leetcode.com/problems/missing-number/) (Easy)
  - [LC 448: Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) (Easy)

### 6. Breadth First Search (BFS) & Depth First Search (DFS)
*Graph and tree traversal strategies for shortest paths, connectivity, and hierarchical combinations.*
- 📝 **Concept:** BFS uses a Queue (FIFO) for level-by-level traversal. DFS uses Recursion/Stack for backtracking and path search.
- 🎯 **Key Problems:**
  - [LC 102: Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) (Medium)
  - [LC 200: Number of Islands](https://leetcode.com/problems/number-of-islands/) (Medium)
  - [LC 127: Word Ladder](https://leetcode.com/problems/word-ladder/) (Hard)

---

## ⚡ Big-O Cheat Sheet (Quick Reference)

| Data Structure / Algorithm | Average Search | Worst Search | Average Insertion | Worst Insertion | Space Complexity |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **Array** | $O(N)$ | $O(N)$ | $O(1)$ (append) | $O(N)$ | $O(N)$ |
| **Stack / Queue** | $O(N)$ | $O(N)$ | $O(1)$ | $O(1)$ | $O(N)$ |
| **Linked List** | $O(N)$ | $O(N)$ | $O(1)$ | $O(1)$ | $O(N)$ |
| **Binary Search Tree** | $O(\log N)$ | $O(N)$ | $O(\log N)$ | $O(N)$ | $O(N)$ |
| **AVL / Red-Black Tree** | $O(\log N)$ | $O(\log N)$ | $O(\log N)$ | $O(\log N)$ | $O(N)$ |
| **Hash Table** | $O(1)$ | $O(N)$ | $O(1)$ | $O(N)$ | $O(N)$ |
| **Trie (Prefix Tree)** | $O(W)$ | $O(W)$ | $O(W)$ | $O(W)$ | $O(ALPHABET\_SIZE \cdot W)$ |

*(Note: $N$ represents the size/number of elements; $W$ represents word length in Tries).*

---

## 📂 Repository Architecture

```
LeetCode-Patterns/
├── 01-Sliding-Window/
│   ├── Longest-Substring-Without-Repeating.cpp
│   ├── Minimum-Window-Substring.py
│   └── Pattern-Explanation.md
├── 02-Two-Pointers/
│   ├── 3Sum.java
│   └── Container-With-Most-Water.py
├── 03-Fast-Slow-Pointers/
│   └── Linked-List-Cycle.cpp
├── 04-Merge-Intervals/
│   └── Merge-Intervals.py
├── 05-Cyclic-Sort/
│   └── First-Missing-Positive.cpp
├── 06-BFS-DFS/
│   ├── Number-of-Islands.py
│   └── Binary-Tree-Level-Order.java
├── Cheat-Sheet.md
└── README.md
```

---

## 📝 Solution Template (How each solution is documented)

To maintain structured notes, every solution in this repository follows a clean, standardized layout:

```markdown
# [Title of LeetCode Problem] (Link)

## 💡 Intuition
Describe the core conceptual breakthrough or logic used to approach the solution.

## 🚀 Algorithmic Approach
- **Step 1:** Establish pointers/variables.
- **Step 2:** Loop termination conditions.
- **Step 3:** Corner-case handling.

## 💻 Code Implementation
[Insert Syntax-Highlighted Code Block here (C++, Java, or Python)]

## ⏱️ Complexity Analysis
- **Time Complexity:** $O(...) \rightarrow$ Explain why.
- **Space Complexity:** $O(...) \rightarrow$ Explain why.
```

---

## 🛠️ How to Navigate & Run Solutions

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   cd your-repo-name
   ```
2. **Browse by Coding Pattern:**
   Open any folder (e.g., `01-Sliding-Window`) to find solutions accompanied by an explanation of the pattern's mechanics.
3. **Run tests:**
   Each solution language folder includes brief test cases and inputs inside the file header comments for easy local compilation.

---

## ⭐ Support & Contributions
If you found these patterns helpful for your interview prep, please leave a **Star** on this repository! Contributions of cleaner solutions or alternative languages (e.g., Go, JS, Rust) are always welcome. Feel free to open a Pull Request.

<!---LeetCode Topics Start-->
# LeetCode Topics
## Linked List
|  |
| ------- |
| [0021-merge-two-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0021-merge-two-sorted-lists) |
| [0023-merge-k-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0023-merge-k-sorted-lists) |
| [0083-remove-duplicates-from-sorted-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0083-remove-duplicates-from-sorted-list) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0141-linked-list-cycle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0160-intersection-of-two-linked-lists) |
| [0203-remove-linked-list-elements](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0203-remove-linked-list-elements) |
| [2130-maximum-twin-sum-of-a-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2130-maximum-twin-sum-of-a-linked-list) |
## Tree
|  |
| ------- |
| [0100-same-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0111-minimum-depth-of-binary-tree) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0199-binary-tree-right-side-view](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0199-binary-tree-right-side-view) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0543-diameter-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0543-diameter-of-binary-tree) |
| [0637-average-of-levels-in-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0637-average-of-levels-in-binary-tree) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0783-minimum-distance-between-bst-nodes](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0783-minimum-distance-between-bst-nodes) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
## Depth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0111-minimum-depth-of-binary-tree) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0199-binary-tree-right-side-view](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0199-binary-tree-right-side-view) |
| [0200-number-of-islands](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0200-number-of-islands) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0543-diameter-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0543-diameter-of-binary-tree) |
| [0547-number-of-provinces](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0547-number-of-provinces) |
| [0637-average-of-levels-in-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0637-average-of-levels-in-binary-tree) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0684-redundant-connection](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0684-redundant-connection) |
| [0733-flood-fill](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0733-flood-fill) |
| [0783-minimum-distance-between-bst-nodes](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0783-minimum-distance-between-bst-nodes) |
| [0841-keys-and-rooms](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0841-keys-and-rooms) |
| [1020-number-of-enclaves](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1020-number-of-enclaves) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0111-minimum-depth-of-binary-tree) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0199-binary-tree-right-side-view](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0199-binary-tree-right-side-view) |
| [0200-number-of-islands](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0200-number-of-islands) |
| [0542-01-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0542-01-matrix) |
| [0547-number-of-provinces](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0547-number-of-provinces) |
| [0637-average-of-levels-in-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0637-average-of-levels-in-binary-tree) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0684-redundant-connection](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0684-redundant-connection) |
| [0733-flood-fill](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0733-flood-fill) |
| [0783-minimum-distance-between-bst-nodes](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0783-minimum-distance-between-bst-nodes) |
| [0841-keys-and-rooms](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0841-keys-and-rooms) |
| [0994-rotting-oranges](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0994-rotting-oranges) |
| [1020-number-of-enclaves](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1020-number-of-enclaves) |
| [2608-shortest-cycle-in-a-graph](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2608-shortest-cycle-in-a-graph) |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
## Binary Tree
|  |
| ------- |
| [0100-same-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0111-minimum-depth-of-binary-tree) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0199-binary-tree-right-side-view](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0199-binary-tree-right-side-view) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0543-diameter-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0543-diameter-of-binary-tree) |
| [0637-average-of-levels-in-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0637-average-of-levels-in-binary-tree) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0783-minimum-distance-between-bst-nodes](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0783-minimum-distance-between-bst-nodes) |
| [1022-sum-of-root-to-leaf-binary-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1022-sum-of-root-to-leaf-binary-numbers) |
## Two Pointers
|  |
| ------- |
| [0015-3sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0016-3sum-closest) |
| [0027-remove-element](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0027-remove-element) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0031-next-permutation](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0031-next-permutation) |
| [0042-trapping-rain-water](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0042-trapping-rain-water) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0088-merge-sorted-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0088-merge-sorted-array) |
| [0141-linked-list-cycle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0160-intersection-of-two-linked-lists) |
| [0295-find-median-from-data-stream](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0295-find-median-from-data-stream) |
| [0392-is-subsequence](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0392-is-subsequence) |
| [0457-circular-array-loop](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0457-circular-array-loop) |
| [0532-k-diff-pairs-in-an-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0532-k-diff-pairs-in-an-array) |
| [0633-sum-of-square-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0633-sum-of-square-numbers) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0881-boats-to-save-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0881-boats-to-save-people) |
| [0905-sort-array-by-parity](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0905-sort-array-by-parity) |
| [0986-interval-list-intersections](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0986-interval-list-intersections) |
| [2130-maximum-twin-sum-of-a-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2130-maximum-twin-sum-of-a-linked-list) |
| [2441-largest-positive-integer-that-exists-with-its-negative](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2441-largest-positive-integer-that-exists-with-its-negative) |
## Stack
|  |
| ------- |
| [0032-longest-valid-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0032-longest-valid-parentheses) |
| [0042-trapping-rain-water](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0042-trapping-rain-water) |
| [0084-largest-rectangle-in-histogram](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0085-maximal-rectangle) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0678-valid-parenthesis-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0678-valid-parenthesis-string) |
| [0735-asteroid-collision](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0735-asteroid-collision) |
| [0901-online-stock-span](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0901-online-stock-span) |
| [0907-sum-of-subarray-minimums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0907-sum-of-subarray-minimums) |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1047-remove-all-adjacent-duplicates-in-string) |
| [2130-maximum-twin-sum-of-a-linked-list](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2130-maximum-twin-sum-of-a-linked-list) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
## Array
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0016-3sum-closest) |
| [0027-remove-element](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0027-remove-element) |
| [0031-next-permutation](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0031-next-permutation) |
| [0033-search-in-rotated-sorted-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0036-valid-sudoku](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0036-valid-sudoku) |
| [0039-combination-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0040-combination-sum-ii) |
| [0042-trapping-rain-water](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0042-trapping-rain-water) |
| [0055-jump-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0055-jump-game) |
| [0056-merge-intervals](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0056-merge-intervals) |
| [0063-unique-paths-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0064-minimum-path-sum) |
| [0074-search-a-2d-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0074-search-a-2d-matrix) |
| [0078-subsets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0078-subsets) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0084-largest-rectangle-in-histogram](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0085-maximal-rectangle) |
| [0088-merge-sorted-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0088-merge-sorted-array) |
| [0090-subsets-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0090-subsets-ii) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0134-gas-station](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0134-gas-station) |
| [0152-maximum-product-subarray](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0152-maximum-product-subarray) |
| [0200-number-of-islands](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0200-number-of-islands) |
| [0213-house-robber-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0213-house-robber-ii) |
| [0216-combination-sum-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0216-combination-sum-iii) |
| [0217-contains-duplicate](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0217-contains-duplicate) |
| [0239-sliding-window-maximum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0239-sliding-window-maximum) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0457-circular-array-loop](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0457-circular-array-loop) |
| [0480-sliding-window-median](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0480-sliding-window-median) |
| [0485-max-consecutive-ones](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0485-max-consecutive-ones) |
| [0494-target-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0494-target-sum) |
| [0523-continuous-subarray-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0525-contiguous-array) |
| [0532-k-diff-pairs-in-an-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0532-k-diff-pairs-in-an-array) |
| [0542-01-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0542-01-matrix) |
| [0560-subarray-sum-equals-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [0713-subarray-product-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0713-subarray-product-less-than-k) |
| [0724-find-pivot-index](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0724-find-pivot-index) |
| [0729-my-calendar-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0729-my-calendar-i) |
| [0733-flood-fill](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0733-flood-fill) |
| [0735-asteroid-collision](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0735-asteroid-collision) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0746-min-cost-climbing-stairs](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0746-min-cost-climbing-stairs) |
| [0875-koko-eating-bananas](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0875-koko-eating-bananas) |
| [0881-boats-to-save-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0881-boats-to-save-people) |
| [0904-fruit-into-baskets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0904-fruit-into-baskets) |
| [0905-sort-array-by-parity](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0905-sort-array-by-parity) |
| [0907-sum-of-subarray-minimums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0907-sum-of-subarray-minimums) |
| [0974-subarray-sums-divisible-by-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [0986-interval-list-intersections](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0986-interval-list-intersections) |
| [0994-rotting-oranges](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0994-rotting-oranges) |
| [1004-max-consecutive-ones-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1020-number-of-enclaves](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1020-number-of-enclaves) |
| [1046-last-stone-weight](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1046-last-stone-weight) |
| [1095-find-in-mountain-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1095-find-in-mountain-array) |
| [1288-remove-covered-intervals](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1288-remove-covered-intervals) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1436-destination-city](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1436-destination-city) |
| [1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows) |
| [1480-running-sum-of-1d-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1480-running-sum-of-1d-array) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
| [1552-magnetic-force-between-two-balls](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1552-magnetic-force-between-two-balls) |
| [1732-find-the-highest-altitude](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1732-find-the-highest-altitude) |
| [1942-the-number-of-the-smallest-unoccupied-chair](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1942-the-number-of-the-smallest-unoccupied-chair) |
| [2089-find-target-indices-after-sorting-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2089-find-target-indices-after-sorting-array) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
| [2226-maximum-candies-allocated-to-k-children](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2226-maximum-candies-allocated-to-k-children) |
| [2302-count-subarrays-with-score-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2302-count-subarrays-with-score-less-than-k) |
| [2333-minimum-sum-of-squared-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2333-minimum-sum-of-squared-difference) |
| [2395-find-subarrays-with-equal-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2395-find-subarrays-with-equal-sum) |
| [2402-meeting-rooms-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2402-meeting-rooms-iii) |
| [2418-sort-the-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2418-sort-the-people) |
| [2441-largest-positive-integer-that-exists-with-its-negative](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2441-largest-positive-integer-that-exists-with-its-negative) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
| [3169-count-days-without-meetings](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3169-count-days-without-meetings) |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3550-smallest-index-with-digit-sum-equal-to-index](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3550-smallest-index-with-digit-sum-equal-to-index) |
| [3718-smallest-missing-multiple-of-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3718-smallest-missing-multiple-of-k) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3727-maximum-alternating-sum-of-squares) |
| [3942-minimum-operations-to-sort-a-permutation](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3942-minimum-operations-to-sort-a-permutation) |
| [3976-maximum-subarray-sum-after-multiplier](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3976-maximum-subarray-sum-after-multiplier) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0016-3sum-closest) |
| [0056-merge-intervals](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0056-merge-intervals) |
| [0088-merge-sorted-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0088-merge-sorted-array) |
| [0217-contains-duplicate](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0217-contains-duplicate) |
| [0295-find-median-from-data-stream](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0295-find-median-from-data-stream) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0389-find-the-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0389-find-the-difference) |
| [0532-k-diff-pairs-in-an-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0532-k-diff-pairs-in-an-array) |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [0881-boats-to-save-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0881-boats-to-save-people) |
| [0905-sort-array-by-parity](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0905-sort-array-by-parity) |
| [1288-remove-covered-intervals](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1288-remove-covered-intervals) |
| [1552-magnetic-force-between-two-balls](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1552-magnetic-force-between-two-balls) |
| [2089-find-target-indices-after-sorting-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2089-find-target-indices-after-sorting-array) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
| [2231-largest-number-after-digit-swaps-by-parity](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2231-largest-number-after-digit-swaps-by-parity) |
| [2333-minimum-sum-of-squared-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2333-minimum-sum-of-squared-difference) |
| [2402-meeting-rooms-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2402-meeting-rooms-iii) |
| [2418-sort-the-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2418-sort-the-people) |
| [2441-largest-positive-integer-that-exists-with-its-negative](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2441-largest-positive-integer-that-exists-with-its-negative) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
| [3169-count-days-without-meetings](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3169-count-days-without-meetings) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3727-maximum-alternating-sum-of-squares) |
## Greedy
|  |
| ------- |
| [0055-jump-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0055-jump-game) |
| [0134-gas-station](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0134-gas-station) |
| [0409-longest-palindrome](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0409-longest-palindrome) |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [0678-valid-parenthesis-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0678-valid-parenthesis-string) |
| [0881-boats-to-save-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0881-boats-to-save-people) |
| [1405-longest-happy-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1405-longest-happy-string) |
| [1802-maximum-value-at-a-given-index-in-a-bounded-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1802-maximum-value-at-a-given-index-in-a-bounded-array) |
| [2333-minimum-sum-of-squared-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2333-minimum-sum-of-squared-difference) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3727-maximum-alternating-sum-of-squares) |
## Hash Table
|  |
| ------- |
| [0012-integer-to-roman](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0012-integer-to-roman) |
| [0036-valid-sudoku](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0036-valid-sudoku) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0141-linked-list-cycle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0160-intersection-of-two-linked-lists) |
| [0217-contains-duplicate](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0217-contains-duplicate) |
| [0389-find-the-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0389-find-the-difference) |
| [0409-longest-palindrome](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0409-longest-palindrome) |
| [0457-circular-array-loop](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0457-circular-array-loop) |
| [0480-sliding-window-median](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0480-sliding-window-median) |
| [0523-continuous-subarray-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0525-contiguous-array) |
| [0532-k-diff-pairs-in-an-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0532-k-diff-pairs-in-an-array) |
| [0560-subarray-sum-equals-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0904-fruit-into-baskets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0904-fruit-into-baskets) |
| [0974-subarray-sums-divisible-by-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [1436-destination-city](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1436-destination-city) |
| [1942-the-number-of-the-smallest-unoccupied-chair](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1942-the-number-of-the-smallest-unoccupied-chair) |
| [2395-find-subarrays-with-equal-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2395-find-subarrays-with-equal-sum) |
| [2402-meeting-rooms-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2402-meeting-rooms-iii) |
| [2418-sort-the-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2418-sort-the-people) |
| [2441-largest-positive-integer-that-exists-with-its-negative](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2441-largest-positive-integer-that-exists-with-its-negative) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3090-maximum-length-substring-with-two-occurrences) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3718-smallest-missing-multiple-of-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3718-smallest-missing-multiple-of-k) |
## String
|  |
| ------- |
| [0006-zigzag-conversion](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0006-zigzag-conversion) |
| [0010-regular-expression-matching](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0010-regular-expression-matching) |
| [0012-integer-to-roman](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0012-integer-to-roman) |
| [0014-longest-common-prefix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0014-longest-common-prefix) |
| [0022-generate-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0022-generate-parentheses) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0032-longest-valid-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0032-longest-valid-parentheses) |
| [0043-multiply-strings](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0043-multiply-strings) |
| [0058-length-of-last-word](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0058-length-of-last-word) |
| [0067-add-binary](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0067-add-binary) |
| [0131-palindrome-partitioning](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0131-palindrome-partitioning) |
| [0389-find-the-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0389-find-the-difference) |
| [0392-is-subsequence](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0392-is-subsequence) |
| [0409-longest-palindrome](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0409-longest-palindrome) |
| [0412-fizz-buzz](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0412-fizz-buzz) |
| [0551-student-attendance-record-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0551-student-attendance-record-i) |
| [0678-valid-parenthesis-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0678-valid-parenthesis-string) |
| [0796-rotate-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0796-rotate-string) |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1047-remove-all-adjacent-duplicates-in-string) |
| [1405-longest-happy-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1405-longest-happy-string) |
| [1436-destination-city](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1436-destination-city) |
| [1812-determine-color-of-a-chessboard-square](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1812-determine-color-of-a-chessboard-square) |
| [2418-sort-the-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2418-sort-the-people) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3090-maximum-length-substring-with-two-occurrences) |
| [3498-reverse-degree-of-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3498-reverse-degree-of-a-string) |
## Dynamic Programming
|  |
| ------- |
| [0010-regular-expression-matching](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0010-regular-expression-matching) |
| [0022-generate-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0022-generate-parentheses) |
| [0032-longest-valid-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0032-longest-valid-parentheses) |
| [0042-trapping-rain-water](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0042-trapping-rain-water) |
| [0055-jump-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0055-jump-game) |
| [0063-unique-paths-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0064-minimum-path-sum) |
| [0070-climbing-stairs](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0070-climbing-stairs) |
| [0085-maximal-rectangle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0085-maximal-rectangle) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0131-palindrome-partitioning](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0131-palindrome-partitioning) |
| [0152-maximum-product-subarray](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0152-maximum-product-subarray) |
| [0213-house-robber-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0213-house-robber-ii) |
| [0392-is-subsequence](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0392-is-subsequence) |
| [0494-target-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0494-target-sum) |
| [0509-fibonacci-number](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0509-fibonacci-number) |
| [0542-01-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0542-01-matrix) |
| [0678-valid-parenthesis-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0678-valid-parenthesis-string) |
| [0746-min-cost-climbing-stairs](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0746-min-cost-climbing-stairs) |
| [0907-sum-of-subarray-minimums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0907-sum-of-subarray-minimums) |
| [3976-maximum-subarray-sum-after-multiplier](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3976-maximum-subarray-sum-after-multiplier) |
## Recursion
|  |
| ------- |
| [0010-regular-expression-matching](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0010-regular-expression-matching) |
| [0021-merge-two-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0021-merge-two-sorted-lists) |
| [0203-remove-linked-list-elements](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0203-remove-linked-list-elements) |
| [0326-power-of-three](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0326-power-of-three) |
| [0509-fibonacci-number](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0509-fibonacci-number) |
## Graph Theory
|  |
| ------- |
| [0547-number-of-provinces](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0547-number-of-provinces) |
| [0684-redundant-connection](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0684-redundant-connection) |
| [0841-keys-and-rooms](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0841-keys-and-rooms) |
| [2608-shortest-cycle-in-a-graph](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2608-shortest-cycle-in-a-graph) |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
## Heap (Priority Queue)
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0023-merge-k-sorted-lists) |
| [0239-sliding-window-maximum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0239-sliding-window-maximum) |
| [0295-find-median-from-data-stream](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0295-find-median-from-data-stream) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0480-sliding-window-median](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0480-sliding-window-median) |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [1046-last-stone-weight](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1046-last-stone-weight) |
| [1405-longest-happy-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1405-longest-happy-string) |
| [1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows) |
| [1942-the-number-of-the-smallest-unoccupied-chair](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1942-the-number-of-the-smallest-unoccupied-chair) |
| [2231-largest-number-after-digit-swaps-by-parity](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2231-largest-number-after-digit-swaps-by-parity) |
| [2333-minimum-sum-of-squared-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2333-minimum-sum-of-squared-difference) |
| [2402-meeting-rooms-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2402-meeting-rooms-iii) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
## Matrix
|  |
| ------- |
| [0036-valid-sudoku](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0036-valid-sudoku) |
| [0063-unique-paths-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0064-minimum-path-sum) |
| [0074-search-a-2d-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0074-search-a-2d-matrix) |
| [0085-maximal-rectangle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0085-maximal-rectangle) |
| [0200-number-of-islands](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0200-number-of-islands) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0542-01-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0542-01-matrix) |
| [0733-flood-fill](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0733-flood-fill) |
| [0994-rotting-oranges](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0994-rotting-oranges) |
| [1020-number-of-enclaves](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1020-number-of-enclaves) |
| [1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows) |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
## Shortest Path
|  |
| ------- |
| [3286-find-a-safe-walk-through-a-grid](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3286-find-a-safe-walk-through-a-grid) |
## Math
|  |
| ------- |
| [0012-integer-to-roman](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0012-integer-to-roman) |
| [0043-multiply-strings](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0043-multiply-strings) |
| [0067-add-binary](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0067-add-binary) |
| [0069-sqrtx](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0069-sqrtx) |
| [0070-climbing-stairs](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0070-climbing-stairs) |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
| [0326-power-of-three](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0326-power-of-three) |
| [0367-valid-perfect-square](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0367-valid-perfect-square) |
| [0412-fizz-buzz](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0412-fizz-buzz) |
| [0509-fibonacci-number](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0509-fibonacci-number) |
| [0523-continuous-subarray-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0523-continuous-subarray-sum) |
| [0633-sum-of-square-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0633-sum-of-square-numbers) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1802-maximum-value-at-a-given-index-in-a-bounded-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1802-maximum-value-at-a-given-index-in-a-bounded-array) |
| [1812-determine-color-of-a-chessboard-square](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1812-determine-color-of-a-chessboard-square) |
| [3550-smallest-index-with-digit-sum-equal-to-index](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3550-smallest-index-with-digit-sum-equal-to-index) |
| [3622-check-divisibility-by-digit-sum-and-product](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3622-check-divisibility-by-digit-sum-and-product) |
## Sliding Window
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0239-sliding-window-maximum) |
| [0480-sliding-window-median](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0480-sliding-window-median) |
| [0713-subarray-product-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0713-subarray-product-less-than-k) |
| [0904-fruit-into-baskets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0904-fruit-into-baskets) |
| [1004-max-consecutive-ones-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [2302-count-subarrays-with-score-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2302-count-subarrays-with-score-less-than-k) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3090-maximum-length-substring-with-two-occurrences) |
## Prefix Sum
|  |
| ------- |
| [0523-continuous-subarray-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0523-continuous-subarray-sum) |
| [0525-contiguous-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0560-subarray-sum-equals-k) |
| [0713-subarray-product-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0713-subarray-product-less-than-k) |
| [0724-find-pivot-index](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0724-find-pivot-index) |
| [0974-subarray-sums-divisible-by-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0974-subarray-sums-divisible-by-k) |
| [1004-max-consecutive-ones-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1480-running-sum-of-1d-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1480-running-sum-of-1d-array) |
| [1732-find-the-highest-altitude](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1732-find-the-highest-altitude) |
| [2302-count-subarrays-with-score-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2302-count-subarrays-with-score-less-than-k) |
## Sweep Line
|  |
| ------- |
| [0986-interval-list-intersections](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0986-interval-list-intersections) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0069-sqrtx](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0069-sqrtx) |
| [0074-search-a-2d-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0074-search-a-2d-matrix) |
| [0367-valid-perfect-square](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0367-valid-perfect-square) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0532-k-diff-pairs-in-an-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0532-k-diff-pairs-in-an-array) |
| [0633-sum-of-square-numbers](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0633-sum-of-square-numbers) |
| [0713-subarray-product-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0713-subarray-product-less-than-k) |
| [0729-my-calendar-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0729-my-calendar-i) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0875-koko-eating-bananas](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0875-koko-eating-bananas) |
| [1004-max-consecutive-ones-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1004-max-consecutive-ones-iii) |
| [1095-find-in-mountain-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1095-find-in-mountain-array) |
| [1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1439-find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows) |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1482-minimum-number-of-days-to-make-m-bouquets) |
| [1552-magnetic-force-between-two-balls](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1552-magnetic-force-between-two-balls) |
| [1802-maximum-value-at-a-given-index-in-a-bounded-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1802-maximum-value-at-a-given-index-in-a-bounded-array) |
| [2089-find-target-indices-after-sorting-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2089-find-target-indices-after-sorting-array) |
| [2226-maximum-candies-allocated-to-k-children](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2226-maximum-candies-allocated-to-k-children) |
| [2302-count-subarrays-with-score-less-than-k](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2302-count-subarrays-with-score-less-than-k) |
| [2333-minimum-sum-of-squared-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2333-minimum-sum-of-squared-difference) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
## Design
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0295-find-median-from-data-stream) |
| [0729-my-calendar-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0729-my-calendar-i) |
| [0901-online-stock-span](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0901-online-stock-span) |
## Segment Tree
|  |
| ------- |
| [0729-my-calendar-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0729-my-calendar-i) |
## Ordered Set
|  |
| ------- |
| [0729-my-calendar-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0729-my-calendar-i) |
## Interactive
|  |
| ------- |
| [1095-find-in-mountain-array](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1095-find-in-mountain-array) |
## Monotonic Stack
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0042-trapping-rain-water) |
| [0084-largest-rectangle-in-histogram](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0085-maximal-rectangle) |
| [0901-online-stock-span](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0901-online-stock-span) |
| [0907-sum-of-subarray-minimums](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0907-sum-of-subarray-minimums) |
| [2454-next-greater-element-iv](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2454-next-greater-element-iv) |
## Queue
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0239-sliding-window-maximum) |
## Monotonic Queue
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0239-sliding-window-maximum) |
## Data Stream
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0295-find-median-from-data-stream) |
| [0901-online-stock-span](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0901-online-stock-span) |
## Simulation
|  |
| ------- |
| [0043-multiply-strings](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0043-multiply-strings) |
| [0067-add-binary](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0067-add-binary) |
| [0412-fizz-buzz](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0412-fizz-buzz) |
| [0735-asteroid-collision](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0735-asteroid-collision) |
| [2402-meeting-rooms-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2402-meeting-rooms-iii) |
| [3498-reverse-degree-of-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/3498-reverse-degree-of-a-string) |
## Timsort
|  |
| ------- |
| [0881-boats-to-save-people](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0881-boats-to-save-people) |
## Counting
|  |
| ------- |
| [0621-task-scheduler](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0621-task-scheduler) |
| [2148-count-elements-with-strictly-smaller-and-greater-elements](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/2148-count-elements-with-strictly-smaller-and-greater-elements) |
## Treap
|  |
| ------- |
| [0480-sliding-window-median](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0480-sliding-window-median) |
## Divide and Conquer
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0023-merge-k-sorted-lists) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0191-number-of-1-bits](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0191-number-of-1-bits) |
## Merge Sort
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0023-merge-k-sorted-lists) |
## Tournament Sort
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0023-merge-k-sorted-lists) |
## Bit Manipulation
|  |
| ------- |
| [0067-add-binary](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0067-add-binary) |
| [0078-subsets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0078-subsets) |
| [0090-subsets-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0090-subsets-ii) |
| [0191-number-of-1-bits](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0191-number-of-1-bits) |
| [0389-find-the-difference](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0389-find-the-difference) |
## Memoization
|  |
| ------- |
| [0070-climbing-stairs](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0070-climbing-stairs) |
| [0509-fibonacci-number](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0509-fibonacci-number) |
## String Matching
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0796-rotate-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0796-rotate-string) |
## Z Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Knuth–Morris–Pratt Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Boyer–Moore String-Search Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Newton's Method
|  |
| ------- |
| [0069-sqrtx](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0069-sqrtx) |
## Binary Search Tree
|  |
| ------- |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0653-two-sum-iv-input-is-a-bst) |
| [0783-minimum-distance-between-bst-nodes](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0783-minimum-distance-between-bst-nodes) |
## Database
|  |
| ------- |
| [0176-second-highest-salary](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0176-second-highest-salary) |
| [0183-customers-who-never-order](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0183-customers-who-never-order) |
| [0185-department-top-three-salaries](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0185-department-top-three-salaries) |
| [0197-rising-temperature](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0197-rising-temperature) |
| [0511-game-play-analysis-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0511-game-play-analysis-i) |
| [0577-employee-bonus](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0577-employee-bonus) |
| [0584-find-customer-referee](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0584-find-customer-referee) |
| [0595-big-countries](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0595-big-countries) |
| [0596-classes-with-at-least-5-students](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0596-classes-with-at-least-5-students) |
| [0610-triangle-judgement](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0610-triangle-judgement) |
| [0619-biggest-single-number](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0619-biggest-single-number) |
| [1050-actors-and-directors-who-cooperated-at-least-three-times](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1050-actors-and-directors-who-cooperated-at-least-three-times) |
| [1084-sales-analysis-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1084-sales-analysis-iii) |
| [1141-user-activity-for-the-past-30-days-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1141-user-activity-for-the-past-30-days-i) |
| [1148-article-views-i](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1148-article-views-i) |
| [1280-students-and-examinations](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1280-students-and-examinations) |
| [1517-find-users-with-valid-e-mails](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1517-find-users-with-valid-e-mails) |
| [1683-invalid-tweets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1683-invalid-tweets) |
## Backtracking
|  |
| ------- |
| [0022-generate-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0022-generate-parentheses) |
| [0039-combination-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0040-combination-sum-ii) |
| [0078-subsets](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0078-subsets) |
| [0090-subsets-ii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0090-subsets-ii) |
| [0131-palindrome-partitioning](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0131-palindrome-partitioning) |
| [0216-combination-sum-iii](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0216-combination-sum-iii) |
| [0494-target-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0494-target-sum) |
## Bracket Sequences
|  |
| ------- |
| [0022-generate-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0022-generate-parentheses) |
| [0032-longest-valid-parentheses](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0032-longest-valid-parentheses) |
| [0678-valid-parenthesis-string](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0678-valid-parenthesis-string) |
## Brainteaser
|  |
| ------- |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
## Minimax
|  |
| ------- |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
## Game Theory
|  |
| ------- |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
## Nim Game
|  |
| ------- |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
## Impartial Game
|  |
| ------- |
| [0292-nim-game](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0292-nim-game) |
## Knapsack Problem
|  |
| ------- |
| [0494-target-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0494-target-sum) |
## 0-1 Knapsack
|  |
| ------- |
| [0494-target-sum](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0494-target-sum) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0014-longest-common-prefix) |
## DP on Trees
|  |
| ------- |
| [0543-diameter-of-binary-tree](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0543-diameter-of-binary-tree) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0141-linked-list-cycle) |
## Union-Find
|  |
| ------- |
| [0200-number-of-islands](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0200-number-of-islands) |
| [0547-number-of-provinces](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0547-number-of-provinces) |
| [0684-redundant-connection](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0684-redundant-connection) |
| [1020-number-of-enclaves](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/1020-number-of-enclaves) |
## Range Minimum/Maximum Query
|  |
| ------- |
| [0084-largest-rectangle-in-histogram](https://github.com/aryanmish96-cloud/Leetcode---Solutions/tree/master/0084-largest-rectangle-in-histogram) |
<!---LeetCode Topics End-->