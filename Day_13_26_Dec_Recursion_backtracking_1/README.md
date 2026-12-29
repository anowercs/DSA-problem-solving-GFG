# Class 13: Recursion & Backtracking — Part 1

> **Complete GitHub Revision Guide** — Covers every definition, call stack trace, dry run, recursion tree, and code implementation (Java, C++, Python) from `class_13_recursion_1.pdf`, paired with crystal-clear explanations so you can recall every concept in seconds.

---

## Table of Contents
1. [Function Calls & The Call Stack](#1-function-calls--the-call-stack)
2. [What is Recursion? Infinite Recursion & Stack Overflow](#2-what-is-recursion-infinite-recursion--stack-overflow)
3. [Base Condition & Problem 1: Print `"GFG"` `n` Times](#3-base-condition--problem-1-print-gfg-n-times)
4. [Problem 2: Print `n` to `1`](#4-problem-2-print-n-to-1)
5. [Problem 3: Print `1` to `n` (Two Approaches)](#5-problem-3-print-1-to-n-two-approaches)
6. [Problem 4: Count Number of Digits in `n`](#6-problem-4-count-number-of-digits-in-n)
7. [Backtracking & Problem 5: All Subsequences of a String (Take / Not Take)](#7-backtracking--problem-5-all-subsequences-of-a-string-take--not-take)
8. [Call Stack Space Complexity & Tree Depth](#8-call-stack-space-complexity--tree-depth)
9. [Quick Revision Cheat Sheet](#9-quick-revision-cheat-sheet)

---

## 1. Function Calls & The Call Stack

### Exact Notes from PDF
```text
main() {                   A() {                    B() {
    print("main1");            print("A1");             print("B");
    A();                       B();                 }
    print("main2");            print("A2");
}                          }
```

**Output:**
```text
main1
A1
B
A2
main2
```

**Call Stack Trace:**
```text
Step 1: main() starts      Step 2: main calls A()    Step 3: A calls B()
+--------+                 +--------+                +--------+
|        |                 |        |                |  B()   | <-- Top (executing)
|        |                 |  A()   | <-- Top        |  A()   | (paused at B())
| main() | <-- Top         | main() | (paused)       | main() | (paused)
+--------+                 +--------+                +--------+

Step 4: B() finishes       Step 5: A() finishes      Step 6: main() finishes
(popped, prints "A2")      (popped, prints "main2")  (popped, program ends)
+--------+                 +--------+                +--------+
|        |                 |        |                |        |
|  A()   | <-- Top         |        |                |        |
| main() |                 | main() | <-- Top        |        |
+--------+                 +--------+                +--------+
```

> **Definition (PDF):** Whenever a function is invoked, that function's **stack frame** is created and pushed onto the **call stack**. This stack frame stores info like **local variables** of that function, **return address**, etc. When the function execution is over, its stack frame is **popped out** and control goes back to the return address.

### Easy Way to Remember
Think of the **Call Stack** like a stack of plates (LIFO — Last In, First Out):
- Calling a function = placing a new plate on top and **pausing** the plate underneath.
- Returning from a function = removing the top plate and **resuming** the plate right below it from the exact next line.

---

## 2. What is Recursion? Infinite Recursion & Stack Overflow

### Exact Notes from PDF
> **Recursion:** When a function calls itself, it is called recursion.

**Example of Infinite Recursion (C++ from PDF):**
```cpp
#include <iostream>
using namespace std;

void A() {
    cout << "GFG\n";
    A();
}

int main() {
    A();
}
```

**Terminal Output (PDF):**
```text
GFG
GFG
GFG
GFG
...
zsh: segmentation fault  ./a.out
```

**Why does it crash?**
```text
|  A()   |  <-- keeps pushing infinitely!
|  A()   |
|  A()   |
|  A()   |
| main() |
+--------+
```
> **Definition (PDF):** Due to infinite recursion, we keep pushing new elements onto the stack, which will ultimately try to access memory that is not allocated to itself. This is called **Stack Overflow**, and it is a kind of **segmentation error** (`StackOverflowError` in Java / `segmentation fault` in C++).

### Easy Way to Remember
Every recursive function needs a **brake pedal**. Without a stopping condition, it keeps piling stack frames until RAM runs out and the OS kills the program.

---

## 3. Base Condition & Problem 1: Print `"GFG"` `n` Times

### Exact Notes from PDF
> **Base Condition:** To make recursion useful, we add a **base condition** — a condition beyond which recursion doesn't happen.

**Code (C++ from PDF):**
```cpp
#include <iostream>
using namespace std;

void A(int n) {
    if (n == 0)          // Base condition
        return;
    cout << "GFG\n";
    A(n - 1);
}

int main() {
    A(4);
}
```

**Java Equivalent:**
```java
void A(int n) {
    if (n == 0) return;  // Base condition
    System.out.println("GFG");
    A(n - 1);
}
```

**Dry Run for `A(4)`:**
1. `A(4)` → `4 != 0` → prints `"GFG"` → calls `A(3)`
2. `A(3)` → `3 != 0` → prints `"GFG"` → calls `A(2)`
3. `A(2)` → `2 != 0` → prints `"GFG"` → calls `A(1)`
4. `A(1)` → `1 != 0` → prints `"GFG"` → calls `A(0)`
5. `A(0)` → `n == 0` → **returns** (base case hit!)
6. Stack unwinds: `A(0)` → `A(1)` → `A(2)` → `A(3)` → `A(4)` all pop cleanly.

**Call Stack at Peak Depth (`n = 4`):**
```text
| A(0) | <-- hits base case & returns
| A(1) |
| A(2) |
| A(3) |
| A(4) |
| main |
+------+
```

**Output:**
```text
GFG
GFG
GFG
GFG
```

- **Time Complexity:** $O(n)$
- **Auxiliary Space (Call Stack):** $O(n)$

---

## 4. Problem 2: Print `n` to `1`

### Exact Notes from PDF
**Example:** `n = 4` → Output: `4 3 2 1`

**C++ Code (PDF):**
```cpp
class Solution {
public:
    void printNos(int n) {
        if (n == 0)
            return;
        cout << n << " ";
        printNos(n - 1);
    }
};
```

**Java Equivalent:**
```java
class Solution {
    public void printNos(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        printNos(n - 1);
    }
}
```

### Easy Way to Remember
**Print BEFORE the recursive call** = work happens **on the way DOWN** the call stack:
`A(4)` prints `4` → `A(3)` prints `3` → `A(2)` prints `2` → `A(1)` prints `1` → `A(0)` returns.

- **Time Complexity:** $O(n)$
- **Auxiliary Space:** $O(n)$

---

## 5. Problem 3: Print `1` to `n` (Two Approaches)

### Method 1: Using a Helper Function with an Extra Counter `i` (PDF)
Pass `(i, n)` starting from `i = 1`, print `i`, and recurse with `i + 1` until `i > n`.

**C++ Code (PDF):**
```cpp
class Solution {
public:
    void printRec(int i, int n) {
        if (i > n)
            return;
        cout << i << " ";
        printRec(i + 1, n);
    }

    void printTillN(int n) {
        printRec(1, n);
    }
};
```

**Dry Run for `n = 3`:**
- `printRec(1, 3)` → prints `1` → calls `printRec(2, 3)`
- `printRec(2, 3)` → prints `2` → calls `printRec(3, 3)`
- `printRec(3, 3)` → prints `3` → calls `printRec(4, 3)`
- `printRec(4, 3)` → `4 > 3` → returns!
- **Output:** `1 2 3`

---

### Method 2: Printing AFTER the Recursive Call (No Extra Parameter!) (PDF)
Recurse all the way down to `0` first, and print `n` **while returning (unwinding the call stack)**.

**C++ Code (PDF):**
```cpp
class Solution {
public:
    void printTillN(int n) {
        if (n == 0)
            return;
        printTillN(n - 1);
        cout << n << " ";
    }
};
```

**Java Equivalent:**
```java
class Solution {
    public void printTillN(int n) {
        if (n == 0) return;
        printTillN(n - 1);
        System.out.print(n + " ");
    }
}
```

**Dry Run for `n = 4`:**
```text
Going DOWN (nothing printed yet):
A(4) -> calls A(3) [paused before print(4)]
  A(3) -> calls A(2) [paused before print(3)]
    A(2) -> calls A(1) [paused before print(2)]
      A(1) -> calls A(0) [paused before print(1)]
        A(0) -> base case! returns

Coming BACK UP (stack unwinding):
      A(1) resumes -> prints 1
    A(2) resumes   -> prints 2
  A(3) resumes     -> prints 3
A(4) resumes       -> prints 4
```
**Output:** `1 2 3 4`

### Easy Way to Remember (Print `n..1` vs Print `1..n`)
| Placement of `print(n)` | When it runs | Output for `n = 4` |
| :--- | :--- | :--- |
| **Before** `f(n - 1)` | Going **down** the stack (Pre-order) | `4 3 2 1` |
| **After** `f(n - 1)` | Coming **up** the stack (Post-order) | `1 2 3 4` |

- **Time Complexity:** $O(n)$
- **Auxiliary Space:** $O(n)$

---

## 6. Problem 4: Count Number of Digits in `n`

### Exact Notes from PDF
**Example 1:** `n = 13527` → Answer = `5`

**Recurrence Relation:**
$$f(n) = 1 + f(n / 10)$$

**Breakdown for `n = 13527`:**
```text
f(13527) = 1 + f(1352)     = 1 + 4 = 5
f(1352)  = 1 + f(135)      = 1 + 3 = 4
f(135)   = 1 + f(13)       = 1 + 2 = 3
f(13)    = 1 + f(1)        = 1 + 1 = 2
f(1)     = 1               (Base Case: n <= 9)
```

**Dry Run for `n = 312` (PDF):**
- `f(312)` → `312 <= 9` is False → returns `1 + f(31)`
- `f(31)` → `31 <= 9` is False → returns `1 + f(3)`
- `f(3)` → `3 <= 9` is True → returns `1`
- Unwinding: `f(31) = 1 + 1 = 2` → `f(312) = 1 + 2 = 3`.

**C++ Code (PDF):**
```cpp
class Solution {
public:
    int countDigits(int n) {
        if (n <= 9)
            return 1;
        return 1 + countDigits(n / 10);
    }
};
```

**Java Equivalent:**
```java
class Solution {
    public int countDigits(int n) {
        if (n <= 9) return 1;
        return 1 + countDigits(n / 10);
    }
}
```

### Easy Way to Remember
- Dividing an integer by `10` (`n / 10`) chops off its last digit.
- So: *"Total digits of `n` = `1` (for the chopped-off digit) + total digits of `n / 10`."*
- **Why `n <= 9` instead of `n == 0`?** Because `0` itself has **1 digit**! Using `if (n <= 9) return 1;` cleanly handles single-digit numbers including `n = 0`.
- **Time Complexity:** $O(\log_{10} n)$ (number of digits $d$)
- **Auxiliary Space:** $O(\log_{10} n)$ (call stack depth = $d$)

---

## 7. Backtracking & Problem 5: All Subsequences of a String (Take / Not Take)

### What is Backtracking? (Exact Definition from PDF)
> **Backtracking:** It is a technique in which we go back to the previous recursion call from the current recursion call, **undo the changes** made for the current recursion call, and explore other possible solutions. This is done upon encountering a **dead end**, a **valid solution**, or a **base case**.

### Problem Statement (PDF)
Given a string `s`, generate all its subsequences (Power Set).
- **Example:** `s = "abc"` (`n = 3`)
- **All Subsequences:** `"", "a", "ab", "abc", "ac", "b", "bc", "c"`
- **Total Subsequences:** Every character has 2 choices (Take or Not Take) $\rightarrow 2 \times 2 \times 2 = 2^3 = 8$ (in general, $2^n$).

---

### Visual Diagram: Take / Not Take Recursion Tree for `s = "abc"`

![Take / Not Take Recursion Tree for s = "abc"](./images/take_not_take_tree.jpg)

---

### How to Understand "Take / Not Take" in 30 Seconds

Think of yourself walking down a hallway with 3 doors: **`'a'`**, **`'b'`**, and **`'c'`**, holding an empty basket (`curr = ""`). At every single character `s[i]`, you have **exactly 2 choices**:

1. **Green Arrow (Take):** Put `s[i]` into your basket, then move to the next character (`i + 1`).
2. **Red Arrow (Not Take):** Leave `s[i]` behind, and move to the next character (`i + 1`).

You only collect your final answer when you walk past the last character (**Base Case: `i == n`**) — those are the **8 blue leaf boxes** at the bottom of the tree.

---

### How the 4 Lines of Code Map to the Tree

```java
// Base Case: reached Level 3 (bottom leaf node)
if (i == n) {
    ans.add(curr.toString());
    return;
}

// 1. TAKE s[i] (Go down the GREEN arrow)
curr.append(s.charAt(i));
fun(i + 1, n, curr, ans, s);

// 2. BACKTRACK (Walk back UP the green arrow & undo your choice)
curr.deleteCharAt(curr.length() - 1);

// 3. NOT TAKE s[i] (Go down the RED arrow)
fun(i + 1, n, curr, ans, s);
```

### Why Is the "Undo" Line (`deleteCharAt` / `pop_back`) Needed?

Because every recursive call shares the **same `curr` basket** (`StringBuilder` in Java / `string` by reference in C++):
- At Level 2 with `curr = "ab"`, you first **Take `'c'`** $\rightarrow$ `curr` becomes **`"abc"`** and gets saved to `ans`.
- Now you return back up to Level 2 to explore the **Red Arrow (Not Take `'c'`)**.
- If you didn't remove `'c'` first, `curr` would still be `"abc"` instead of `"ab"`.
- Deleting the last character (`'c'`) restores `curr` back to **`"ab"`**, so the Red Arrow cleanly generates **`"ab"`**.

---

### Step-by-Step DFS Generation Order (Left Before Right)

1. Take `a` → Take `b` → Take `c` → **`"abc"`** (base case, add to `ans`, backtrack)
2. Backtrack (remove `c`) → Not Take `c` → **`"ab"`** (add to `ans`, backtrack)
3. Backtrack (remove `b`) → Not Take `b` → Take `c` → **`"ac"`** (add to `ans`, backtrack)
4. Backtrack (remove `c`) → Not Take `c` → **`"a"`** (add to `ans`, backtrack)
5. Backtrack (remove `a`) → Not Take `a` → Take `b` → Take `c` → **`"bc"`**
6. Backtrack (remove `c`) → Not Take `c` → **`"b"`**
7. Backtrack (remove `b`) → Not Take `b` → Take `c` → **`"c"`**
8. Backtrack (remove `c`) → Not Take `c` → **`""`**

**Generated Order:** `["abc", "ab", "ac", "a", "bc", "b", "c", ""]`
*(Then `Collections.sort(ans)` / `sort(...)` sorts them lexicographically if required by the problem.)*

---

### Exact Code Implementations from PDF

#### Java (21)
```java
class Solution {
    void fun(int i, int n, StringBuilder curr, List<String> ans, String s) {
        if (i == n) {
            ans.add(curr.toString());
            return;
        }
        // Take s.charAt(i)
        curr.append(s.charAt(i));
        fun(i + 1, n, curr, ans, s);

        // Backtrack (undo)
        curr.deleteCharAt(curr.length() - 1);

        // Not Take s.charAt(i)
        fun(i + 1, n, curr, ans, s);
    }

    public List<String> powerSet(String s) {
        List<String> ans = new ArrayList<>();
        int n = s.length();
        StringBuilder curr = new StringBuilder("");
        fun(0, n, curr, ans, s);
        Collections.sort(ans);
        return ans;
    }
}
```

#### C++ (17)
```cpp
class Solution {
public:
    void fun(int i, int n, string& s, string sub, vector<string>& ans) {
        if (i == n) {
            ans.push_back(sub);
            return;
        }
        // Take s[i]
        sub += s[i];
        fun(i + 1, n, s, sub, ans);

        // Backtrack (undo)
        sub.pop_back();

        // Not Take s[i]
        fun(i + 1, n, s, sub, ans);
    }

    vector<string> powerSet(string& s) {
        vector<string> ans;
        int n = s.size();
        string sub = "";
        fun(0, n, s, sub, ans);
        sort(ans.begin(), ans.end());
        return ans;
    }
};
```

#### Python 3
```python
class Solution:
    def subset(self, i, n, sub, ans, s):
        if i == n:
            ans.append(sub)
            return
        # Take s[i]
        sub += s[i]
        self.subset(i + 1, n, sub, ans, s)

        # Backtrack (undo)
        sub = sub[:-1]

        # Not Take s[i]
        self.subset(i + 1, n, sub, ans, s)

    def powerSet(self, s):
        n = len(s)
        ans = []
        sub = ""
        self.subset(0, n, sub, ans, s)
        ans.sort()
        return ans
```

---

## 8. Call Stack Space Complexity & Tree Depth

### Exact Rule from PDF (Page 14)
> **Functions which are on the same path from root to leaf node in the recursion tree can be in the call stack at the same time.**
> **Hence, the maximum number of function calls in the call stack at the same time will be equal to the height / depth of the tree.**

### Easy Way to Remember
Even though the Take / Not Take recursion tree has **$2^n$ leaf nodes** (and $2^{n+1} - 1$ total nodes), they are **NOT** all in memory at the same time!
- Recursion finishes one branch all the way to a leaf, pops those frames off the stack, and then reuses that stack memory for the next branch.
- Therefore, for Power Set / Subsequences:
  - **Time Complexity:** $O(n \cdot 2^n)$ (there are $2^n$ subsequences, and copying each string of length up to $n$ takes $O(n)$; sorting takes $`O(n \cdot 2^n \log(2^n)) = O(n^2 \cdot 2^n)`$).
  - **Auxiliary Call Stack Space:** **$O(n)$** (equal to the height of the recursion tree, NOT $O(2^n)$!).

---

## 9. Quick Revision Cheat Sheet

| Problem | Core Pattern / Recurrence | Base Case | Time Complexity | Call Stack Space |
| :--- | :--- | :--- | :--- | :--- |
| **Print `"GFG"` `n` times** | Print `"GFG"`, call `A(n - 1)` | `n == 0` | $O(n)$ | $O(n)$ |
| **Print `n` to `1`** | Print `n` **before** `f(n - 1)` | `n == 0` | $O(n)$ | $O(n)$ |
| **Print `1` to `n` (M1)** | Helper `f(i, n)`: print `i`, call `f(i + 1, n)` | `i > n` | $O(n)$ | $O(n)$ |
| **Print `1` to `n` (M2)** | Call `f(n - 1)`, print `n` **after** (unwinding) | `n == 0` | $O(n)$ | $O(n)$ |
| **Count Digits in `n`** | `return 1 + f(n / 10)` | `n <= 9` → `1` | $O(\log_{10} n)$ | $O(\log_{10} n)$ |
| **All Subsequences (Power Set)** | **Take** `s[i]` → recurse → **Undo** → **Not Take** `s[i]` | `i == n` | $O(n \cdot 2^n)$ | $O(n)$ (Tree Height) |
