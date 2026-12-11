# 8. Linked Lists - 1

A structured study guide closely following the lecture notes for **Linked Lists - 1**, complete with dry runs, step-count breakdowns, visual diagram references (`images/`), Java core logic, and quick intuition tips.

---

## 1. Linked List Fundamentals

![Singly Linked List Memory Layout](images/singly_linked_list.png)

* **Example (Non-Contiguous Memory):**
  `head -> [3] (1000) -> [7] (4020) -> [5] (3742) -> [2] (9096) -> [9] (1020) -> NULL`
* **Why Linked Lists over Arrays?**
  * Fixed array `a[100]`: if you need `120` elements $\rightarrow$ **shortage**; if you only use `50` $\rightarrow$ **memory wastage**.
  * Linked Lists allocate/deallocate memory dynamically per node $\rightarrow$ **no wastage, no shortage**.
* **Key Properties:**
  1. Linear data structure made of **nodes** (`data` + `next` link).
  2. Nodes are **not** stored in contiguous memory locations.
  3. Dynamic memory allocation/deallocation.
  4. **No indexed access** (cannot do `a[2]` in $O(1)$; must traverse from `head`).
* **Applications:** OS free memory pools, LRU & LFU caches, compilers, graph adjacency lists, implementing Stacks & Queues.

### Types of Linked Lists

![Types of Linked Lists](images/types_of_linked_lists.png)

* **Singly Linked List**
* **Doubly Linked List**
* **Circular Linked List** (Singly & Doubly)

### Node Structure (Java)
```java
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
```

---

## 2. Insertion Operations

### A. Insert at Beginning (Head)
* **Intuition (How to Remember):** **"Link first, then shift `head`."** Point `temp.next = head` *before* doing `head = temp`. If you move `head` first, you lose the rest of the list!
* At first head is null, so when create a new node with a data its create seperately , then temp.next = head means temp.next point to null coz head is null, later on head = temp is point to head that value with temp.next null.



  
* **Dry Run (PDF Page 1–2):**
  * Initial: `head = NULL`
  * `insertAtBegin(10)`: `temp = [10 | NULL]` $\rightarrow$ `head -> 10 -> NULL`
  * `insertAtBegin(20)`: `temp = [20 | 10]` $\rightarrow$ `head -> 20 -> 10 -> NULL`
  * `insertAtBegin(30)`: `temp = [30 | 20]` $\rightarrow$ `head -> 30 -> 20 -> 10 -> NULL`
  * *(Continuing up to `70` gives: `70 -> 60 -> 50 -> 40 -> 30 -> 20 -> 10 -> NULL`)*
* **Core Logic (Java):**
  ```java
  void insertAtBegin(int x) {
      Node temp = new Node(x);
      temp.next = head;
      head = temp;
  }
  ```
* **Complexity:** $TC = O(1)$

### B. Traverse
* **Intuition (How to Remember):** **Never move `head` directly!** Use a temporary pointer `temp = head` and walk until `temp == null`.
* **Dry Run (PDF Page 2):**
  * List: `head -> 1 -> 3 -> 5 -> 7 -> 2 -> NULL`
  * `temp` visits `1` (prints `1`) $\rightarrow$ `3` $\rightarrow$ `5` $\rightarrow$ `7` $\rightarrow$ `2` $\rightarrow$ `NULL` (loop stops).
* **Core Logic (Java):**
  ```java
  void traverse() {
      Node temp = head;
      // never use head for traversing the linked list
      while (temp != null) {
          System.out.print(temp.data + " ");
          temp = temp.next;
      }
      System.out.println();
  }
  ```
* **Complexity:** $TC = O(n)$

### C. Insert at End
* **Intuition (How to Remember):** Walk `t1` until the **last node** (`t1.next == null`) and attach `temp`. If the list is empty (`head == null`), it's identical to `insertAtBegin(x)`.
* **Dry Run (PDF Page 2–3):**
  * **Case 1 (Empty list):** `head == NULL`, insert `10` $\rightarrow$ `head -> 10 -> NULL`.
  * **Case 2 (Non-empty):** `head -> 30 -> 20 -> 10 -> NULL`, insert `100`:
    * `t1` starts at `30` $\rightarrow$ moves to `20` $\rightarrow$ stops at `10` (`t1.next == NULL`).
    * `t1.next = temp` $\rightarrow$ `30 -> 20 -> 10 -> 100 -> NULL`.
* **Core Logic (Java):**
  ```java
  void insertAtEnd(int x) {
      if (head == null) {
          insertAtBegin(x);
          return;
      }
      Node temp = new Node(x);
      Node t1 = head;
      while (t1.next != null) {
          t1 = t1.next;
      }
      t1.next = temp;
  }
  ```
* **Complexity:** $TC = O(n)$

### D. Insert at Given Position (`pos`, 1-based)
* **Intuition (How to Remember):** **"To insert at `pos`, stop at node `pos - 1` (`pos - 2` steps)."** Then link `temp.next = t1.next` and `t1.next = temp`.
* **Dry Run (PDF Page 3–4):**
  * List: `1 -> 5 -> 7 -> 11 -> 12 -> 19 -> 18 -> NULL`, insert `100` at `pos = 6`:
    * Need to access `5th` node (`12`) $\rightarrow$ `steps = 6 - 2 = 4` jumps from `head`.
    * `temp.next = t1.next` (`100 -> 19`), `t1.next = temp` (`12 -> 100`).
    * Result: `1 -> 5 -> 7 -> 11 -> 12 -> 100 -> 19 -> 18 -> NULL`.
  * **Edge Cases on a 5-node list ($n = 5$, valid `pos` $\in [1, 6]$):**
    * `pos = 1`: `pos - 2 = -1` $\rightarrow$ handled by `if (pos == 1) insertAtBegin(x)`.
    * `pos = 2`: `pos - 2 = 0` steps $\rightarrow$ loop doesn't run, `t1` stays at `head`, inserts as 2nd node.
    * `pos = 5`: `access = 4`, `steps = 3`.
    * `pos = 6`: `access = 5`, `steps = 4` (inserts at end).
    * `pos = 7` (or `< 1`): `t1` becomes `NULL` $\rightarrow$ **Invalid position**.
* **Core Logic (Java):**
  ```java
  void insertAtPos(int x, int pos) {
      if (pos == 1) {
          insertAtBegin(x);
          return;
      }
      if (pos < 1) {
          System.out.println("Invalid position to insert new node");
          return;
      }
      Node temp = new Node(x);
      Node t1 = head;
      for (int i = 1; i <= pos - 2; i++) {
          if (t1 == null) break;
          t1 = t1.next;
      }
      if (t1 == null) {
          System.out.println("Invalid position to insert");
          return;
      }
      temp.next = t1.next;
      t1.next = temp;
  }
  ```
* **Complexity:** $TC = O(n)$

---

## 3. Deletion Operations

### A. Delete at Beginning
* **Intuition (How to Remember):** Shift `head` to `head.next` (in C/C++, save old `head` in `temp` and `free(temp)`).
* **Dry Run (PDF Page 4):**
  * `head` is at address `1000`, `head.next` is at `2000`.
  * `head = head.next` $\rightarrow$ `head` now points to `2000`.
* **Core Logic (Java):**
  ```java
  void deleteAtBegin() {
      if (head == null) return;
      head = head.next;
  }
  ```
* **Complexity:** $TC = O(1)$

### B. Delete at End
* **Intuition (How to Remember):** Stop at the **second-to-last node** (`temp.next.next == null`) and set `temp.next = null`.
* **Dry Run (PDF Page 4–5):**
  * **Edge Case 1:** `head == NULL` $\rightarrow$ return.
  * **Edge Case 2 (Single node):** `head -> 10 -> NULL` (`head.next == NULL`) $\rightarrow$ call `deleteAtBegin()` and `return`.
  * **Normal Case:** `head -> 7 -> 10 -> NULL`: `temp` stops at `7` (`temp.next.next == NULL`) $\rightarrow$ `temp.next = NULL`.
* **Core Logic (Java):**
  ```java
  void deleteAtEnd() {
      Node temp = head;
      if (head == null) return;
      if (head.next == null) {
          deleteAtBegin();
          return;
      }
      while (temp.next.next != null) {
          temp = temp.next;
      }
      temp.next = null;
  }
  ```
* **Complexity:** $TC = O(n)$

### C. Delete at Given Position (`pos`, 1-based)

![Delete at Given Position Dry Run](images/delete_at_pos.png)

* **Intuition (How to Remember):** **"Stop at `pos - 1` (`pos - 2` steps) and bypass `temp.next` via `temp.next = temp.next.next`."**
* **Dry Run on a 5-node list (PDF Page 5 — valid `pos` $\in [1, 5]$):**
  * `pos = 5`: `access = 4`, `steps = 3` $\rightarrow$ `temp` at 4th node, `temp.next` is 5th node $\rightarrow$ valid, bypasses 5th node.
  * `pos = 6`: `access = 5`, `steps = 4` $\rightarrow$ `temp` at 5th node, `temp.next == NULL` $\rightarrow$ **Invalid!**
  * `pos = 7`: `access = 6`, `steps = 5` $\rightarrow$ loop breaks early when `temp.next == NULL` $\rightarrow$ **Invalid!**
  * `pos < 1` or `pos >= 6` $\rightarrow$ **Invalid!**
* **Core Logic (Java):**
  ```java
  void deleteAtPos(int pos) {
      if (pos == 1) {
          deleteAtBegin();
          return;
      }
      if (pos < 1) {
          System.out.println("Invalid position for delete");
          return;
      }
      Node temp = head;
      for (int i = 1; i <= pos - 2; i++) {
          if (temp.next == null) break;
          temp = temp.next;
      }
      if (temp.next == null) {
          System.out.println("Invalid position to delete");
          return;
      }
      temp.next = temp.next.next;
  }
  ```
* **Complexity:** $TC = O(n)$

---

## 4. Remove Duplicates from a Sorted Linked List

* **Intuition (How to Remember):** **"Bypass if equal, advance if different."** Because duplicates are adjacent in a sorted list, if `temp.data == temp.next.data`, skip `temp.next` and **stay** on `temp` (in case there are 3+ identical nodes in a row). Only move `temp = temp.next` when values differ.
* **Dry Run (PDF Page 6):**
  * List: `2 -> 2 -> 2 -> 5 -> 7 -> 7 -> NULL`
  * `temp` at `2`: `2 == 2` $\rightarrow$ bypass 2nd `2` (`2 -> 2 -> 5...`), stay on 1st `2`.
  * `temp` at `2`: `2 == 2` $\rightarrow$ bypass 3rd `2` (`2 -> 5...`), stay on 1st `2`.
  * `temp` at `2`: `2 != 5` $\rightarrow$ advance `temp` to `5`.
  * `temp` at `5`: `5 != 7` $\rightarrow$ advance `temp` to `7`.
  * `temp` at `7`: `7 == 7` $\rightarrow$ bypass 2nd `7` (`7 -> NULL`). Loop ends.
  * Result: `2 -> 5 -> 7 -> NULL`.
* **Core Logic (Java):**
  ```java
  Node removeDuplicates(Node head) {
      Node temp = head;
      while (temp != null && temp.next != null) {
          if (temp.data == temp.next.data)
              temp.next = temp.next.next;
          else
              temp = temp.next;
      }
      return head;
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(1)$

---

## 5. Complete Runnable Java Implementation (`SLL.java`)

```java
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

class singlyLL {
    Node head;

    singlyLL() {
        head = null;
    }

    void insertAtBegin(int x) {
        Node temp = new Node(x);

        temp.next = head;
        head = temp;
    }

    void traverse() {
        Node temp = head;
        // never use head for traversing the linked list
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void insertAtEnd(int x) {
        if (head == null) {
            insertAtBegin(x);
            return;
        }

        Node temp = new Node(x);
        Node t1 = head;

        while (t1.next != null) {
            t1 = t1.next;
        }
        t1.next = temp;
    }

    void insertAtPos(int x, int pos) {
        if (pos == 1) {
            insertAtBegin(x);
            return;
        }
        if (pos < 1) {
            System.out.println("Invalid position to insert new node");
            return;
        }
        Node temp = new Node(x);
        Node t1 = head;

        for (int i = 1; i <= pos - 2; i++) {
            if (t1 == null) {
                break;
            }
            t1 = t1.next;
        }

        if (t1 == null) {
            System.out.println("Invalid position to insert");
            return;
        }
        temp.next = t1.next;
        t1.next = temp;
    }

    void deleteAtBegin() {
        if (head == null)
            return;
        head = head.next;
    }

    void deleteAtEnd() {
        Node temp = head;

        if (head == null)
            return;

        if (head.next == null) {
            deleteAtBegin();
            return;
        }

        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    void deleteAtPos(int pos) {
        if (pos == 1) {
            deleteAtBegin();
            return;
        }
        if (pos < 1) {
            System.out.println("Invalid position for delete");
            return;
        }
        Node temp = head;

        for (int i = 1; i <= pos - 2; i++) {
            if (temp.next == null) {
                break;
            }
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Invalid position to delete");
            return;
        }

        temp.next = temp.next.next;
    }
}

public class SLL {
    public static void main(String[] args) {
        singlyLL l1 = new singlyLL();

        l1.insertAtBegin(10);
        l1.insertAtBegin(20);
        l1.insertAtBegin(30);
        l1.insertAtBegin(40);
        l1.insertAtBegin(50);
        l1.insertAtBegin(60);
        l1.insertAtBegin(70);

        l1.traverse();

        l1.insertAtEnd(100);
        l1.traverse();

        l1.insertAtPos(2000, 6);
        l1.traverse();

        l1.insertAtPos(543, 1);
        l1.traverse();

        l1.insertAtPos(543, -1);
        l1.traverse();

        l1.insertAtPos(543, 12);
        l1.traverse();

        l1.deleteAtBegin();
        l1.traverse();

        l1.deleteAtEnd();
        l1.traverse();

        l1.deleteAtPos(5);
        l1.traverse();

        l1.deleteAtPos(1);
        l1.traverse();

        l1.deleteAtPos(7);
        l1.traverse();
    }
}
```
