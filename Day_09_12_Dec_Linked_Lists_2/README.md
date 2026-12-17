# 🔗 9. Linked Lists - 2 (Complete PDF Notes + Simple Explanations)

A detailed, revision-ready guide built directly from **`9_linked_lists_2.pdf`**. Every topic contains:

1. **📄 Exact PDF Data, Dry Runs & Code** (exact examples, node values, memory addresses like `1K, 2K, 3K`, and Java code from the notes).

2. **🧠 Simple Explanation** (broken down in plain, super-easy language so you can recall it instantly).

## 📋 Quick Reference Cheat Sheet

| \# | Topic | Optimal Approach | Time Complexity | Auxiliary Space | 
| ----- | ----- | ----- | ----- | ----- | 
| 1 | **Insert at Given Position** | Traverse `pos - 2` steps to reach `pos - 1` | $O(n)$ | $O(1)$ | 
| 2 | **Merge 2 Sorted LLs** | Dummy Node + Two Pointers (`c1`, `c2`) | $O(n + m)$ | $O(1)$ | 
| 3 | **Middle of a LL** | Slow & Fast Pointers (1-pass) | $O(n)$ | $O(1)$ | 
| 4 | **Reverse a LL** | Iterative 3-Pointer (`prev`, `curr`, `next`) | $O(n)$ | $O(1)$ | 
| 5 | **Detect Loop in LL** | Floyd's Cycle Detection (`slow` & `fast`) | $O(n)$ | $O(1)$ | 
| 6 | **Remove Cycle in LL** | Floyd's Detection + Reset `slow = head` | $O(n)$ | $O(1)$ | 

## 1. Insert at Given Position

### 📄 Exact PDF Notes & Dry Run

* **Example from PDF:** Insert `val = 100` at `Pos = 6`.

* **Pointer Setup:**

  * `t = head` (e.g., address `1000`)

  * `Pos = 6` $\rightarrow$ we need to reach `Pos - 1 = 5` $\rightarrow$ requires `Pos - 2 = 4` jumps.

* **Loop & Pointer Rewiring:**

  ```
  t = head;
  for (int i = 1; i <= pos - 2; i++) {
      t = t.next;
  }
  // Create new node temp with val = 100
  temp.next = t.next;
  t.next = temp;
  
  ```

### 🧠 Simple Explanation (Easy to Understand)

Think of a linked list like a chain of people holding hands. If you want to stand at **position 6**, you have to walk up to the person at **position 5** (`pos - 1`).

* Since you start at person 1 (`head`), you take **`pos - 2` steps** (4 steps) to reach person 5.

* **Golden Rule of Linking:** First, grab the hand of person 6 (`temp.next = t.next`). Only *after* that should person 5 let go of person 6 and grab your hand (`t.next = temp`). If person 5 lets go first, the rest of the chain floats away and is lost in memory!

## 2. Merge 2 Sorted Linked Lists

### 📄 Exact PDF Notes & Dry Run

* **Example from PDF:**

  * `h1`: `2 -> 5 -> 12 -> 15 -> 20 -> 22 -> 24 -> null`

  * `h2`: `3 -> 4 -> 11 -> 13 -> 17 -> null`

* **Key Idea:** Create a `dummy` node (`-1`) and a `tail` pointer pointing to `dummy`. Use `c1 = head1` and `c2 = head2` to compare values and attach the smaller node to `tail.next`.

* **Complexity:** `TC = O(n + m)`, `AS = O(1)`

#### 💻 Exact Java Code from PDF

```
/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        Node dummy = new Node(-1);
        Node tail = dummy;
        Node c1 = head1;
        Node c2 = head2;

        while (c1 != null && c2 != null) {
            if (c1.data <= c2.data) {
                tail.next = c1;
                c1 = c1.next;
            } else {
                tail.next = c2;
                c2 = c2.next;
            }
            tail = tail.next;
        }

        if (c1 == null)
            tail.next = c2;
        else
            tail.next = c1;

        return dummy.next;
    }
}

```

### 🧠 Simple Explanation (Easy to Understand)

Imagine two sorted lines of students (`h1` and `h2`) merging into one single sorted line.

* **Why the `dummy` node?** It acts like a fake "line leader" at the very front. Without it, you'd have to write extra `if/else` code just to decide whether `head1` or `head2` starts the new list. With `dummy`, you just attach everyone behind `tail`, and at the end, return `dummy.next` (ignoring the fake leader).

* **Leftover Nodes:** When one line runs out (`c1 == null` or `c2 == null`), you don't need a loop for the other line—just attach the entire remaining chain in one single line (`tail.next = c2` or `c1`) because it's already sorted!

## 3. Middle of a Linked List

### 📄 Exact PDF Notes & Dry Run

* **Examples from PDF:**

  * **Even (`total = 8`, `middle = 5`):** `1 -> 3 -> 5 -> 7 -> [10] -> 4 -> 12 -> 15 -> null` $\rightarrow$ `(8 / 2) + 1 = 5th` node (`10`).

  * **Odd (`total = 7`, `middle = 4`):** `1 -> 3 -> 5 -> [7] -> 10 -> 4 -> 12 -> null` $\rightarrow$ `(7 / 2) + 1 = 4th` node (`7`).

#### Approach 1: Count Total Nodes (2-Pass)

* Count total number of nodes by traversing (`total`).

* Calculate `middle = (total / 2) + 1`.

* Traverse `middle - 1` steps from `head` and return `temp.data`.

* **Complexity:** `TC = O(n)`, `AS = O(1)`

```
class Solution {
    int getMiddle(Node head) {
        int total = 0, middle, i;
        Node temp = head;

        while (temp != null) {
            total++;
            temp = temp.next;
        }

        middle = (total / 2) + 1;
        temp = head;
        for (i = 1; i <= middle - 1; i++) {
            temp = temp.next;
        }

        return temp.data;
    }
}

```

#### Approach 2: Slow & Fast Pointer (1-Pass)

* **PDF Visual Dry Run (Even - 8 nodes):** `1 -> 3 -> 5 -> 7 -> 10 -> 4 -> 12 -> 15 -> null`

  * Start: `s = 1, f = 1`

  * Step 1: `s1 = 3, f1 = 5`

  * Step 2: `s2 = 5, f2 = 10`

  * Step 3: `s3 = 7, f3 = 12`

  * Step 4: `s4 = 10, f4 = null` $\rightarrow$ **Stop!** Middle is `10`.

* **PDF Visual Dry Run (Odd - 7 nodes):** `1 -> 3 -> 5 -> 7 -> 10 -> 4 -> 12 -> null`

  * Start: `s = 1, f = 1`

  * Step 1: `s1 = 3, f1 = 5`

  * Step 2: `s2 = 5, f2 = 10`

  * Step 3: `s3 = 7, f3 = 12` (`f.next == null`) $\rightarrow$ **Stop!** Middle is `7`.

* **PDF Runner Analogy:**

  * Track = `100m`.

  * `R1` runs at `2 mtr/sec`, `R2` runs at `1 mtr/sec`.

  * After `50 sec`: `R1` finishes `100m`, while `R2` is at `50m` (exact middle!).

```
class Solution {
    int getMiddle(Node head) {
        Node fast = head;
        Node slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }
}

```

* **Complexity:** `TC = O(n)`, `AS = O(1)` *(Note: PDF had a small typo writing `AS = O(n)`, it is actually* $O(1)$ *since only 2 pointers are used).*

### 🧠 Simple Explanation (Easy to Understand)

If two people start racing on a track and Person A runs **twice as fast** as Person B, then the exact moment Person A hits the finish line, Person B is guaranteed to be **halfway**.

* `while (fast != null && fast.next != null)` handles both cases safely:

  * `fast != null` stops the loop for **even** lists (when `fast` jumps off the end to `null`).

  * `fast.next != null` stops the loop for **odd** lists (when `fast` lands on the very last node).

## 4. Reverse a Linked List

### 📄 Exact PDF Notes & Dry Run

* **Example from PDF (with memory addresses):**

  * **Original:** `h -> [2 (1K)] -> [5 (2K)] -> [3 (3K)] -> [4 (4K)] -> null`

  * **Reversed:** `h -> [4 (4K)] -> [3 (3K)] -> [5 (2K)] -> [2 (1K)] -> null`

* **Why not just swap data? (Page 5 note):** A node contains `data` and `next`. In real systems, `data` can be a massive object/record. Swapping data is slow and heavy, whereas changing `next` pointers is instant.

#### Approach 1: Using a Queue (Extra Space)

* Push all nodes into a `Queue`: `1K, 2K, 3K, 4K`.

* Set `head = null`.

* **Remove one by one and add at head:**

  * Poll `1K`: `h -> 1K -> null`

  * Poll `2K`: `h -> 2K -> 1K -> null`

  * Poll `3K`: `h -> 3K -> 2K -> 1K -> null`

  * Poll `4K`: `h -> 4K -> 3K -> 2K -> 1K -> null`

* *(PDF also mentions **Approach 2: Stack** as Homework).*

* **Complexity:** `TC = O(n)`, `AS = O(n)`

```
class Solution {
    Node reverseList(Node head) {
        Queue<Node> q = new LinkedList<>();
        Node temp = head;
        while (temp != null) {
            q.add(temp);
            temp = temp.next;
        }

        head = null;
        while (q.isEmpty() == false) {
            temp = q.peek();
            q.poll();
            temp.next = head;
            head = temp;
        }
        return head;
    }
}

```

#### Approach 3: Iterative 3-Pointer (Optimal / In-Place)

* **Pseudocode from PDF:**

  ```
  curr = head; prev = NULL;
  while (curr != NULL) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
  }
  head = prev;
  
  ```

* **Complexity:** `TC = O(n)`, `AS = O(1)`

```
class Solution {
    Node reverseList(Node head) {
        Node prev = null, curr = head, next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
        return head;
    }
}

```

### 🧠 Simple Explanation (Easy to Understand)

To reverse a linked list in-place without extra memory, you just flip every arrow backwards one by one. You need **3 fingers** (`prev`, `curr`, `next`):

1. **`next = curr.next;`** $\rightarrow$ Save the next node so you don't lose the rest of the list when you break the link.

2. **`curr.next = prev;`** $\rightarrow$ Flip the arrow backwards to point to `prev`.

3. **`prev = curr;`** $\rightarrow$ Slide `prev` one step forward.

4. **`curr = next;`** $\rightarrow$ Slide `curr` one step forward.
   When `curr` becomes `null`, `prev` is standing on the new `head`!

## 5. Detect Loop in a Linked List

### 📄 Exact PDF Notes & Dry Run

* **Task:** Return `true` if a loop exists, else `false`.

#### Approach 1: Hashing (`HashMap`)

* **Example from PDF:** `h -> [1K] -> [2K] -> [3K] -> [4K] -> [5K] -> [6K] -> (points back to 3K)`

* Store each visited node's address in a `HashMap`. When we reach `3K` a second time, `mp.containsKey(temp)` is `true` $\rightarrow$ Loop detected!

* **Complexity:** `TC = O(n)`, `AS = O(n)`

```
class Solution {
    public boolean detectLoop(Node head) {
        HashMap<Node, Boolean> mp = new HashMap<>();
        Node temp = head;
        while (temp != null) {
            if (mp.containsKey(temp) == true)
                return true;
            mp.put(temp, true);
            temp = temp.next;
        }
        return false;
    }
}

```

#### Approach 2: Floyd's Cycle Detection Algorithm (Optimal)

* **Rules from PDF:**

  * If `f == null` OR `f.next == null` $\rightarrow$ **No loop**.

  * If `s == f` (after at least one move) $\rightarrow$ **There is a loop**.

* **Complexity:** `TC = O(n)`, `AS = O(1)`

```
class Solution {
    public boolean detectLoop(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }
}

```

### 🧠 Simple Explanation (Easy to Understand)

Imagine two runners on a track:

* **If it's a straight road (no loop):** The faster runner (`fast`) simply reaches the end (`null`) and stops.

* **If it's a circular track (a loop):** The faster runner (`fast`) will eventually lap the slower runner (`slow`) and they will collide (`slow == fast`). Because `fast` gains 1 step on `slow` every turn, it can never "skip over" `slow`—they are guaranteed to meet!

## 6. Remove Cycle in a Linked List

### 📄 Exact PDF Notes & Dry Run

* **Example from PDF:** `h -> 1 -> 9 -> 3 -> [7] -> 5 -> 8 -> 12 -> (back to 7)`

  * If no loop $\rightarrow$ do nothing (`return`).

* **3 Steps from PDF:**

  * **S1:** Detect the loop using `slow` and `fast`.

  * **S2:** If loop detected, set `slow = head`. Move both `slow` and `fast` at a speed of **1 unit**. They will meet at the **start of the loop** (`7`).

  * **S3:** Move `fast` around the loop until `fast.next == slow` (`fast` stops at `12`), then set `fast.next = null`.

* **Complexity:** `TC = O(n)`, `AS = O(1)`

#### 💻 Exact Java Code from PDF

```
class Solution {
    public static void removeLoop(Node head) {
        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        // S1: Detect loop
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        if (cycle == false)
            return;

        // S2: Find start of loop
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        // S3: Find last node of loop and break it
        while (fast.next != slow) {
            fast = fast.next;
        }
        fast.next = null;
    }
}

```

#### 📐 Exact Mathematical Proof from PDF (Pages 8–9)

Let:

* $d_1$ = distance from `head` to the **start of the loop**.

* $d_2$ = distance from the **start of the loop** to the **meeting point**.

* $m$ = total length of the cycle.

* $k_1, k_2$ = number of full rounds made by `slow` and `fast`.

1. Distance covered by `slow`: $S = d_1 + d_2 + k_1 m$

2. Distance covered by `fast`: $F = d_1 + d_2 + k_2 m$

3. Since `fast` moves twice as fast as `slow` ($2 \times S = F$):
   

   $$
   2(d_1 + d_2 + k_1 m) = d_1 + d_2 + k_2 m
   $$

   $$
   2d_1 + 2d_2 - d_1 - d_2 = (k_2 - 2k_1)m
   $$

   $$
   d_1 + d_2 = (k_2 - 2k_1)m
   $$

* **Result:** $d_1 + d_2$ is a **multiple of** $m$.

* **PDF Example:** If $m = 1000$ and $d_1 + d_2 = 4000$, then from the meeting point (which is already at $d_2$ inside the loop), moving $d_1$ more steps brings `fast` to $(d_1 + d_2) = 4000$, which is an exact multiple of $1000$—meaning it lands right back at the **start of the loop**!

### 🧠 Simple Explanation (Easy to Understand)

Removing a loop is just a 3-part mission:

1. **Find out if a loop exists** (using Slow & Fast pointers).

2. **Find where the loop starts:** Reset `slow` to the very beginning (`head`), keep `fast` where they met, and walk both at **normal speed (1 step)**. Because of the math above, the distance from `head` to the loop start ($d_1$) equals the remaining distance around the loop from the meeting point! So they are guaranteed to bump into each other right at the **loop's entrance**.

3. **Cut the wire:** Keep `slow` at the entrance, walk `fast` around the circle until its `.next` points to `slow` (meaning `fast` is at the very last node of the loop), and set `fast.next = null`. Loop broken!
