# Complexity Analysis — ResLife Smart Scheduler

This document analyzes the time and space complexity of the core data structures and sorting algorithms implemented in the Java engine (`com.reslife.ds` and `com.reslife.algo`).

---

## 1. Custom Linked List (`CustomLinkedList<T>`)

| Operation | Time Complexity | Reason |
| :--- | :---: | :--- |
| `addFirst(T data)` | $O(1)$ | Directly updates the `head` pointer without shifting elements. |
| `addLast(T data)` | $O(1)$ | Directly appends using the maintained `tail` pointer. |
| `remove(T target)` | $O(n)$ | Must traverse nodes from `head` to find the matching `requestId`. |
| `findByIndex(int index)` | $O(n)$ | Singly linked lists do not support direct index jumps; requires walking `index` steps. |
| `toArray()` / `replaceWithArray()` | $O(n)$ | Visits each of the $n$ nodes exactly once. |

---

## 2. Sorting Algorithms (`RequestSorter`)

| Algorithm | Best Case | Average Case | Worst Case | Space Complexity | Notes |
| :--- | :---: | :---: | :---: | :---: | :--- |
| **Insertion Sort** | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ (in-place on array) | Very fast on small or nearly sorted datasets. |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Consistent, predictable scaling on large datasets. |

### Why Merge Sort Scales Better
* **Insertion Sort** compares each new item against the already-sorted portion behind it. If the input is in reverse order (worst case), the total number of comparisons and shifts grows quadratically: $\frac{n(n-1)}{2} \approx O(n^2)$.
* **Merge Sort** uses **divide and conquer**: it splits the array in half recursively ($\log_2 n$ levels) and merges each level in linear time ($n$ work per level), giving $O(n \log n)$ in all cases.

---

## 3. Growth Comparison as Requests ($n$) Scale

For a residence managing $n$ requests:

| Requests ($n$) | Merge Sort ($\approx n \log_2 n$) | Insertion Sort Worst Case ($\approx n^2$) |
| :---: | :---: | :---: |
| **8** *(sample dataset)* | ~24 steps | ~64 steps |
| **100** | ~664 steps | ~10,000 steps |
| **1,000** | ~9,966 steps | ~1,000,000 steps |
| **10,000** | ~132,877 steps | ~100,000,000 steps |

*(Actual `primitiveOps` printed by `RequestSorter.java` also count array copies and placements, which shifts the exact numbers slightly by a constant factor without changing the Big-O growth rate.)*