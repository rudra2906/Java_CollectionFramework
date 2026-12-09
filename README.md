# Java Collections Framework — Internals, Complexity & Practice Repository

Welcome to my **Java Collections Framework** repository! This repository documents my hands-on implementations, internal data structure deep dives, Big-O time complexity analyses, and real-world backend practice scenarios covering `List`, `Set`, hashing internals, and object comparison contracts.

---

## 📂 Repository Overview

* **Foundations & Array Limitations** – Comparing static arrays against dynamic collections in real-world storage-and-processing pipelines.
* **List Implementations** – `ArrayList` and `LinkedList` memory layouts, capacity resizing, and positional manipulation drills.
* **Set & Hashing Internals** – `HashSet`, `LinkedHashSet`, and `TreeSet` implementations, custom object uniqueness, and bucket collision experiments.
* **Object Contracts & Sorting** – Overriding `equals()` and `hashCode()` for custom domain entities and implementing natural/custom ordering via `Comparable` and `Comparator`.

---

## 🚀 Topics Covered

### 1. Collections Framework Architecture & Why It Exists
* **Real-World Data Pipeline:** Understanding how applications fetch records from permanent storage (Databases) into temporary **JVM Heap** memory to store, filter, and process objects dynamically.
* **Overcoming Static Array Drawbacks:** Solving fixed compile-time sizing (avoiding manual array recreation/copying) and lack of built-in utility methods (`add()`, `remove()`, `contains()`, `size()`, `isEmpty()`).
* **Core Hierarchy (Java 1.2+):**
  * `Iterable` (super-interface) $\rightarrow$ `Collection` (root interface).
  * Sub-interfaces extending `Collection`: **`List`** and **`Set`** (along with `Queue`).
  * **`Map` Hierarchy Distinction:** Understanding why `Map` belongs to the Collections Framework conceptually for key-value pairs without extending the `Collection` interface.

---

### 2. `List` Interface (`ArrayList` & `LinkedList`)
* **Core Contract:** Preserves **insertion order**, allows **duplicate elements**, and permits **multiple `null` values**, with compile-time type safety enforced via **Generics (`<E>`)**.
* **`ArrayList` Internals & Complexity:**
  * Backed by a contiguous, resizable array with a default initial capacity of **`10`**, expanding dynamically by **50%** (`oldCapacity + (oldCapacity >> 1)`) when full.
  * **$O(1)$ Random Access:** Direct index calculation using contiguous memory addressing (`baseAddress + index * elementSize`).
  * **$O(n)$ Insertions & Deletions:** Mid-list updates require shifting elements left or right (and appending triggers array copying when capacity is reached).
* **`LinkedList` Internals & Complexity:**
  * Backed by non-contiguous **doubly-linked nodes** storing `(previousNodeAddress, data, nextNodeAddress)`.
  * **$O(1)$ End Operations:** Constant-time insertion/deletion at the head or tail (and constant pointer rewiring once positioned at a node).
  * **$O(n)$ Traversal:** Index-based lookups and mid-list operations require sequential node traversal from the ends.

---

### 3. `Set` Interface & Internal Hashing / Tree Mechanics
* **Core Contract:** Enforces **element uniqueness** in $O(1)$ average time (avoiding $O(n)$ or $O(n^2)$ duplicate-checking scans in lists).
* **`HashSet` Under the Hood:**
  * Internally backed by a `HashMap` where elements are stored as keys mapped to a `private static final Object PRESENT` dummy value.
  * **Default Capacity & Resizing:** Initial capacity of **`16`** with a **`0.75` load factor**; when size exceeds `threshold = capacity * loadFactor`, capacity doubles (**`2x`**) and elements undergo **rehashing**.
  * **Bucket Indexing Pipeline:** `null` check (stored at bucket `0`) $\rightarrow$ `hashCode()` generation $\rightarrow$ Java 7+ spread hash $\rightarrow$ bitwise index calculation `hash & (capacity - 1)` $\rightarrow$ empty bucket node creation vs. `equals()` collision check.
  * **Java 8+ Treeification & Detreeification:** Converting colliding bucket linked lists into **Red-Black Trees** when bucket size exceeds `8` (and total table capacity $\ge 64$), and reverting back to linked lists when bucket nodes drop below `6` during resizing.
* **`LinkedHashSet`:** Combines hash table bucket lookups with a **doubly-linked list** (backed by `LinkedHashMap`) to preserve **insertion order** alongside uniqueness.
* **`TreeSet`:** Stores unique elements in **sorted order** ($O(\log n)$) using a self-balancing **Red-Black Tree**, disallowing `null` elements and relying on `compareTo()` rather than `hashCode()`.

---

### 4. Custom Objects: `equals()`, `hashCode()` & `Comparable`
* **The `equals()` & `hashCode()` Contract:**
  * If two objects are equal via `equals()`, they **must** return the same `hashCode()`.
  * If two objects share the same `hashCode()`, they may or may not be equal (**Hash Collision** due to 32-bit `int` range limits).
  * Overriding both methods in custom domain classes (e.g., `Employee`, `Order`, `Transaction`) to prevent duplicate entries in hash-based collections.
* **Natural & Custom Sorting:** Implementing `Comparable<T>` (`compareTo()`) and `Comparator<T>` (`compare()`) for custom object ordering and reverse sorting in `TreeSet` and `Collections` utilities.

---

## 📊 Quick Complexity Reference

| Collection | Ordering | Duplicates | `null` Allowed | Random Access / Lookup | Insert / Delete |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`ArrayList`** | Insertion Order | Yes | Multiple | $O(1)$ by index | $O(n)$ mid-list / $O(1)$ amortized end |
| **`LinkedList`** | Insertion Order | Yes | Multiple | $O(n)$ by index | $O(1)$ at ends / $O(n)$ mid-list |
| **`HashSet`** | Unordered | No | Single `null` | $O(1)$ average | $O(1)$ average |
| **`LinkedHashSet`** | Insertion Order | No | Single `null` | $O(1)$ average | $O(1)$ average |
| **`TreeSet`** | Sorted Order | No | No (`NullPointerException`) | $O(\log n)$ | $O(\log n)$ |

---

## 🛠️ Tech Stack
* **Language:** Java
* **IDE & Tools:** Eclipse / IntelliJ IDEA, Git & GitHub

---
