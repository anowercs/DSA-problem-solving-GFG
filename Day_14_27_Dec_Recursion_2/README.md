# 📚 Recursion, Recurrence Relations & Complexity Analysis — Complete Study Guide

A comprehensive, detailed reference guide covering **Recurrence Relations (Subtracting & Dividing)**, **Master Theorem**, **Time & Space Complexity of Recursive Functions**, and **Classic Recursion/Backtracking Problems**.

---

## 📑 Table of Contents

* [Part 1: Recurrence Relations & Master Theorem](#part-1-recurrence-relations--master-theorem)
  * [1.1 Subtracting Recurrence: T(n) = T(n-1) + 1](#11-subtracting-recurrence-tn--tn-1--1)
  * [1.2 Subtracting Recurrence: T(n) = T(n-1) + n](#12-subtracting-recurrence-tn--tn-1--n)
  * [1.3 Subtracting Recurrence: T(n) = T(n-1) + log n](#13-subtracting-recurrence-tn--tn-1--log-n)
  * [1.4 Quick Shortcut & Branching Recurrence: T(n) = 2T(n-1) + 1](#14-quick-shortcut--branching-recurrence-tn--2tn-1--1)
  * [1.5 Master Theorem for Subtracting Functions](#15-master-theorem-for-subtracting-functions)
  * [1.6 Dividing Recurrence: T(n) = T(n/2) + 1](#16-dividing-recurrence-tn--tn2--1)
  * [1.7 Dividing Recurrence: T(n) = T(n/2) + n](#17-dividing-recurrence-tn--tn2--n)
  * [1.8 Dividing Recurrence: T(n) = 2T(n/2) + n](#18-dividing-recurrence-tn--2tn2--n)
  * [1.9 Master Theorem for Dividing Functions](#19-master-theorem-for-dividing-functions)
* [Part 2: Time & Space Complexity of Recursive Functions](#part-2-time--space-complexity-of-recursive-functions)
  * [2.1 Calculating Time Complexity](#21-calculating-time-complexity)
  * [2.2 Calculating Space Complexity (Call Stack)](#22-calculating-space-complexity-call-stack)
* [Part 3: Classic Recursion & Backtracking Problems](#part-3-classic-recursion--backtracking-problems)
  * [3.1 Fibonacci Numbers](#31-fibonacci-numbers)
  * [3.2 Subset Sum Problem](#32-subset-sum-problem)
  * [3.3 Rat in a Maze (Java, Python, C++)](#33-rat-in-a-maze-java-python-c)

---

# Part 1: Recurrence Relations & Master Theorem

## 1.1 Subtracting Recurrence: T(n) = T(n-1) + 1

### Code Example

```c
void test(int n) {            // T(n)
    if (n > 0) {
        print(n);             // 1 unit of time
        test(n - 1);          // T(n - 1)
    }
}
```

### Call Trace Indicator (for $n = 3$)

```text
test(3) ──► prints 3 ──► calls test(2)
test(2) ──► prints 2 ──► calls test(1)
test(1) ──► prints 1 ──► calls test(0)
test(0) ──► condition false (returns)

Total calls = 3 + 1 = 4 calls  ⟹  f(n) = n + 1
```

### Recurrence Relation

```math
T(n) = \begin{cases} 
  1 & \qquad \text{if } n = 0 \\[12pt]
  T(n-1) + 1 & \qquad \text{if } n > 0 
\end{cases}
```

### Substitution / Induction Method


$$T(n) = T(n-1) + 1$$

> *(এখানে প্রথমে n ছিল তাই first iteration এ n থেকে n-1 হয়েছে)*

$$T(n-1) = T(n-2) + 1$$

> *(এখানে n-1 হলে, এখানেও চেঞ্জ হওয়া উচিত তাই n-2 হয়েছে)*

$$T(n-2) = T(n-3) + 1$$

> *(একইভাবে n-2 থেকে এক কমে n-3 হয়েছে)*


**Step 1: Start with the recurrence**

$$
T(n) = T(n-1) + 1
$$

**Step 2: Substitute $T(n-1)$**

$$
T(n) = [T(n-2) + 1] + 1 = T(n-2) + 2
$$

**Step 3: Substitute $T(n-2)$**

$$
T(n) = [T(n-3) + 1] + 2 = T(n-3) + 3
$$

**Step 4: Continue for $k$ times**

$$
T(n) = T(n-k) + k
$$

**Step 5: Assume $n - k = 0 \implies n = k$**

$$
T(n) = T(n-n) + n = T(0) + n = 1 + n
$$

**Step 6: Final Time Complexity**

$$
O(n)
$$

---

## 1.2 Subtracting Recurrence: T(n) = T(n-1) + n

### Code Example

```c
void Test(int n) {                    // T(n)
    if (n > 0) {
        for (int i = 0; i < n; i++) { // n + 1
            print(n);                 // n
        }
        Test(n - 1);                  // T(n - 1)
    }
}
```

> **Important Asymptotic Indicator:**
> Exact work is:
> $$T(n) = T(n-1) + (2n + 2)$$
> However, we must take the **Asymptotic Notation** and drop constants. Since $(2n + 2)$ is linear, we write:
> $$T(n) = T(n-1) + n$$

### Recurrence Relation

```math
T(n) = \begin{cases} 
  1 & \qquad \text{if } n = 0 \\[12pt]
  T(n-1) + n & \qquad \text{if } n > 0 
\end{cases}
```

### Recursion Tree Method

```text
T(n)   ──► work: n
  │
T(n-1) ──► work: n - 1
  │
T(n-2) ──► work: n - 2
  │
  ⋮
T(2)   ──► work: 2
  │
T(1)   ──► work: 1
  │
T(0)   ──► work: 1 (base case)
```

**Total Work:**

$$
T(n) = n + (n-1) + (n-2) + \dots + 2 + 1 = \frac{n(n+1)}{2} = O(n^2)
$$

### Substitution / Induction Method

**Step 1: Start with the recurrence**

$$
T(n) = T(n-1) + n
$$

**Step 2: Substitute $T(n-1) = T(n-2) + (n-1)$**

$$
T(n) = T(n-2) + (n-1) + n
$$

> **⚠️ Warning Indicator:** Do **NOT** simplify $(n-1) + n$ into $2n - 1$! Keep it as a sequence so you can recognize the pattern.

**Step 3: Substitute $T(n-2) = T(n-3) + (n-2)$**

$$
T(n) = T(n-3) + (n-2) + (n-1) + n
$$

**Step 4: Continue for $k$ times**

$$
T(n) = T(n-k) + (n-(k-1)) + (n-(k-2)) + \dots + (n-1) + n
$$

**Step 5: Assume $n - k = 0 \implies n = k$**

$$
T(n) = T(0) + 1 + 2 + 3 + \dots + (n-1) + n = 1 + \frac{n(n+1)}{2}
$$

**Step 6: Final Time Complexity**

$$
O(n^2)
$$

---

## 1.3 Subtracting Recurrence: T(n) = T(n-1) + log n

### Code Example

```c
void Test(int n) {                          // T(n)
    if (n > 0) {
        for (int i = 1; i < n; i = i * 2) { // log n
            print(i);
        }
        Test(n - 1);                        // T(n - 1)
    }
}
```

### Recurrence Relation

$$
T(n) = \begin{cases} 1 & \text{if } n = 0 \\ T(n-1) + \log n & \text{if } n > 0 \end{cases}
$$

### Recursion Tree Method

```text
T(n)   ──► log(n)
  │
T(n-1) ──► log(n-1)
  │
T(n-2) ──► log(n-2)
  │
  ⋮
T(2)   ──► log(2)
  │
T(1)   ──► log(1)
```

**Summing all levels:**

$$
\log n + \log(n-1) + \dots + \log 2 + \log 1 = \log(n \times (n-1) \times \dots \times 2 \times 1) = \log(n!)
$$

Since $\log(n!) = \Theta(n \log n)$:

$$
\text{Time Complexity} = O(n \log n)
$$

### Induction / Substitution Method

**Step 1:**

$$
T(n) = T(n-1) + \log n
$$

**Step 2:**

$$
T(n) = [T(n-2) + \log(n-1)] + \log n = T(n-2) + \log(n-1) + \log n
$$

**Step 3:**

$$
T(n) = T(n-3) + \log(n-2) + \log(n-1) + \log n
$$

**Step 4: Continue for $k$ times**

$$
T(n) = T(n-k) + \log(n-(k-1)) + \dots + \log(n-1) + \log n
$$

**Step 5: Assume $n - k = 0 \implies n = k$**

$$
T(n) = T(0) + \log 1 + \log 2 + \dots + \log n = 1 + \log(n!)
$$

**Step 6: Final Time Complexity**

$$
O(n \log n)
$$

---

## 1.4 Quick Shortcut & Branching Recurrence: T(n) = 2T(n-1) + 1

### Quick Pattern Summary

> **Bangla Shortcut Note:** *(মানে সবাইকে $n$ দ্বারা গুণ করলেই হচ্ছে!)*

$$
T(n) = T(n-1) + 1 \implies O(n)
$$

$$
T(n) = T(n-1) + \log n \implies O(n \log n)
$$

$$
T(n) = T(n-1) + n \implies O(n^2)
$$

$$
T(n) = T(n-1) + n^2 \implies O(n^3)
$$

$$
T(n) = T(n-2) + 1 \implies \frac{n}{2} \implies O(n)
$$

$$
T(n) = T(n-100) + n \implies O(n^2)
$$

### Branching Code Example: $T(n) = 2T(n-1) + 1$

```c
void Algorithm(int n) {       // T(n)
    if (n > 0) {
        print(n);             // 1
        Algorithm(n - 1);     // T(n - 1)
        Algorithm(n - 1);     // T(n - 1)
    }
}
```

### Recurrence Relation

$$
T(n) = \begin{cases} 1 & \text{if } n = 0 \\ 2T(n-1) + 1 & \text{if } n > 0 \end{cases}
$$

### Recursion Tree Method

```text
Level 0:              T(n)                   ──► 1       (2^0)
                    /      \
Level 1:        T(n-1)      T(n-1)           ──► 2       (2^1)
                /   \       /    \
Level 2:    T(n-2) T(n-2) T(n-2) T(n-2)      ──► 4       (2^2)
              ⋮      ⋮      ⋮      ⋮
Level k:                                     ──► 2^k
```

**Sum of Geometric Progression (G.P.):**

$$
a + ar + ar^2 + \dots + ar^k = \frac{a(r^{k+1} - 1)}{r - 1}
$$

**With $a = 1, r = 2$:**

$$
1 + 2 + 2^2 + 2^3 + \dots + 2^k = \frac{1(2^{k+1} - 1)}{2 - 1} = 2^{k+1} - 1
$$

**Assume $n - k = 0 \implies n = k$:**

$$
T(n) = 2^{n+1} - 1 = \Theta(2^n)
$$

### Substitution Method

**Step 1:**

$$
T(n) = 2T(n-1) + 1
$$

**Step 2:**

$$
T(n) = 2[2T(n-2) + 1] + 1 = 2^2 T(n-2) + 2 + 1
$$

**Step 3:**

$$
T(n) = 2^2[2T(n-3) + 1] + 2 + 1 = 2^3 T(n-3) + 2^2 + 2 + 1
$$

**Step 4: Continue for $k$ times**

$$
T(n) = 2^k T(n-k) + (2^{k-1} + 2^{k-2} + \dots + 2^2 + 2 + 1)
$$

**Step 5: Assume $n - k = 0 \implies n = k$**

$$
T(n) = 2^n T(0) + (2^n - 1) = 2^n(1) + 2^n - 1 = 2^{n+1} - 1
$$

**Step 6: Final Time Complexity**

$$
O(2^n)
$$

---

## 1.5 Master Theorem for Subtracting Functions

For recurrences of the form:

$$
T(n) = aT(n-b) + f(n)
$$

where $a > 0$, $b > 0$, and $f(n) = O(n^k)$ with $k \ge 0$:

| Case | Condition | Time Complexity | Alternative Form |
| :--- | :--- | :--- | :--- |
| **Case 1** | $a < 1$ | $O(n^k)$ | $O(f(n))$ |
| **Case 2** | $a = 1$ | $O(n^{k+1})$ *(এটাও হয়)* | $O(n \cdot f(n))$ *(এইটাও হয়)* |
| **Case 3** | $a > 1$ | $O(n^k \cdot a^{n/b})$ | $O(f(n) \cdot a^{n/b})$ |

### Solved Examples

**Example 1:**

$$
T(n) = T(n-1) + 1 \quad (a=1, b=1, k=0) \implies O(n)
$$

**Example 2:**

$$
T(n) = T(n-1) + n \quad (a=1, b=1, k=1) \implies O(n^2)
$$

**Example 3:**

$$
T(n) = T(n-1) + \log n \quad (a=1, f(n)=\log n) \implies O(n \log n)
$$

**Example 4:**

$$
T(n) = 2T(n-1) + 1 \quad (a=2, b=1, k=0) \implies O(2^n)
$$

**Example 5:**

$$
T(n) = 3T(n-1) + 1 \quad (a=3, b=1, k=0) \implies O(3^n)
$$

**Example 6:**

$$
T(n) = 2T(n-1) + n \quad (a=2, b=1, k=1) \implies O(n \cdot 2^n)
$$

---

## 1.6 Dividing Recurrence: T(n) = T(n/2) + 1

### Code Example

```c
void Algorithm(int n) {       // T(n)
    if (n > 1) {
        print(n);             // 1
        Algorithm(n / 2);     // T(n / 2)
    }
}
```

### Recurrence Relation

$$
T(n) = \begin{cases} 1 & \text{if } n = 1 \\ T(n/2) + 1 & \text{if } n > 1 \end{cases}
$$

> **Logarithm Rule Reminder:**
> $$a^b = c \iff b = \log_a c$$
> *(Example: $2^5 = 32 \iff 5 = \log_2 32$)*

### Substitution Method

**Step 1:**

$$
T(n) = T\left(\frac{n}{2}\right) + 1
$$

**Step 2:**

$$
T(n) = \left[T\left(\frac{n}{2^2}\right) + 1\right] + 1 = T\left(\frac{n}{2^2}\right) + 2
$$

**Step 3:**

$$
T(n) = T\left(\frac{n}{2^3}\right) + 3
$$

**Step 4: Continue for $k$ steps**

$$
T(n) = T\left(\frac{n}{2^k}\right) + k
$$

**Step 5: Assume $\frac{n}{2^k} = 1 \implies n = 2^k \implies k = \log_2 n$**

$$
T(n) = T(1) + \log_2 n = 1 + \log_2 n
$$

**Step 6: Final Time Complexity**

$$
O(\log n)
$$

---

## 1.7 Dividing Recurrence: T(n) = T(n/2) + n

### Recursion Tree Method

```text
T(n)     ──► work: n
  │
T(n/2)   ──► work: n / 2
  │
T(n/2^2) ──► work: n / 2^2
  │
  ⋮
T(n/2^k) ──► work: n / 2^k
```

**Total Work:**

$$
T(n) = n + \frac{n}{2} + \frac{n}{2^2} + \frac{n}{2^3} + \dots + \frac{n}{2^k} = n\left(1 + \frac{1}{2} + \frac{1}{2^2} + \frac{1}{2^3} + \dots + \frac{1}{2^k}\right)
$$

Since the infinite geometric series $\frac{1}{2} + \frac{1}{2^2} + \frac{1}{2^3} + \dots = 1$:

$$
T(n) = n(1 + 1) = 2n = O(n)
$$

### Substitution Method

**Step 1:**

$$
T(n) = T\left(\frac{n}{2}\right) + n
$$

**Step 2:**

$$
T(n) = \left[T\left(\frac{n}{2^2}\right) + \frac{n}{2}\right] + n = T\left(\frac{n}{2^2}\right) + \frac{n}{2} + n
$$

**Step 3:**

$$
T(n) = T\left(\frac{n}{2^3}\right) + \frac{n}{2^2} + \frac{n}{2} + n
$$

**Step 4: Continue for $k$ steps**

$$
T(n) = T\left(\frac{n}{2^k}\right) + \frac{n}{2^{k-1}} + \dots + \frac{n}{2} + n
$$

**Step 5: Assume $\frac{n}{2^k} = 1 \implies n = 2^k \implies k = \log_2 n$**

$$
T(n) = T(1) + n\left[\left(\frac{1}{2^{k-1}} + \dots + \frac{1}{2}\right) + 1\right] = 1 + n(1 + 1) = 1 + 2n
$$

**Step 6: Final Time Complexity**

$$
O(n)
$$

---

## 1.8 Dividing Recurrence: T(n) = 2T(n/2) + n

### Code Example

```c
void Test(int n) {                // T(n)
    if (n > 1) {
        for (int i = 0; i < n; i++) {
            print(i);             // n
        }
        Test(n / 2);              // T(n / 2)
        Test(n / 2);              // T(n / 2)
    }
}
```

> **Bangla Note:** Base case এখানে $n = 1$ (কারণ এটা ডিভিশন মেথড, এক সময় ভাগ হতে হতে $n = 1$ হয়ে থামবে)।

### Recursion Tree Method

```text
Level 0:              n                       ──► n
                   /     \
Level 1:         n/2     n/2                  ──► n/2 + n/2 = n
                /  \     /  \
Level 2:      n/4  n/4 n/4  n/4               ──► 4 * (n/4) = n
               ⋮    ⋮   ⋮    ⋮
Level k:      (n / 2^k) ...                   ──► n
```

- Work per level = $n$
- Number of levels = $k$, where:

$$
\frac{n}{2^k} = 1 \implies k = \log_2 n
$$

- Total work:

$$
T(n) = n \cdot k = n \log_2 n \implies O(n \log n)
$$

### Substitution Method

**Step 1:**

$$
T(n) = 2T\left(\frac{n}{2}\right) + n
$$

**Step 2:**

$$
T(n) = 2\left[2T\left(\frac{n}{2^2}\right) + \frac{n}{2}\right] + n = 2^2 T\left(\frac{n}{2^2}\right) + 2n
$$

**Step 3:**

$$
T(n) = 2^2\left[2T\left(\frac{n}{2^3}\right) + \frac{n}{2^2}\right] + 2n = 2^3 T\left(\frac{n}{2^3}\right) + 3n
$$

**Step 4: Continue for $k$ steps**

$$
T(n) = 2^k T\left(\frac{n}{2^k}\right) + kn
$$

**Step 5: Assume $\frac{n}{2^k} = 1 \implies n = 2^k \implies k = \log_2 n$**

$$
T(n) = n \cdot T(1) + n \log_2 n = n + n \log_2 n
$$

**Step 6: Final Time Complexity**

$$
O(n \log n)
$$

---

## 1.9 Master Theorem for Dividing Functions

For recurrences of the form:

$$
T(n) = aT\left(\frac{n}{b}\right) + f(n)
$$

where $a \ge 1$, $b > 1$, and $f(n) = \Theta(n^k \log^p n)$:

| Case | Condition | Sub-condition | Time Complexity |
| :--- | :--- | :--- | :--- |
| **Case 1** | $\log_b a > k$ | — | $\Theta(n^{\log_b a})$ |
| **Case 2** | $\log_b a = k$ | $p > -1$ | $\Theta(n^k \log^{p+1} n)$ |
| | | $p = -1$ | $\Theta(n^k \log \log n)$ |
| | | $p < -1$ | $\Theta(n^k)$ |
| **Case 3** | $\log_b a < k$ | $p \ge 0$ | $\Theta(n^k \log^p n)$ |
| | | $p < 0$ | $O(n^k)$ |

### Solved Examples (Case 1)

**Example 1:**

$$
T(n) = 2T\left(\frac{n}{2}\right) + 1
$$

- $a = 2, b = 2, f(n) = \Theta(1) = \Theta(n^0 \log^0 n) \implies k = 0, p = 0$
- *Bangla Note:* তাহলে $\log_2 2 = 1 > k = 0$, first condition satisfies:

$$
\Theta(n^{\log_2 2}) = \Theta(n)
$$

**Example 2:**

$$
T(n) = 4T\left(\frac{n}{2}\right) + n \quad (a=4, b=2, k=1 \implies \log_2 4 = 2 > 1) \implies \Theta(n^2)
$$

**Example 3:**

$$
T(n) = 8T\left(\frac{n}{2}\right) + n^2 \quad (a=8, b=2, k=2 \implies \log_2 8 = 3 > 2) \implies \Theta(n^3)
$$

**Example 4:**

$$
T(n) = 9T\left(\frac{n}{3}\right) + 1 \quad (a=9, b=3, k=0 \implies \log_3 9 = 2 > 0) \implies \Theta(n^2)
$$

**Example 5:**

$$
T(n) = 8T\left(\frac{n}{2}\right) + \log n \quad (a=8, b=2, k=0, p=1 \implies \log_2 8 = 3 > 0) \implies \Theta(n^3)
$$

### Solved Examples (Case 2)

**Example 1:**

$$
T(n) = 2T\left(\frac{n}{2}\right) + n
$$

- $\log_2 2 = 1, k = 1$, *($\log$ নাই তাই $p = 0$)*:

$$
\Theta(n \log n)
$$

**Example 2:**

$$
T(n) = 4T\left(\frac{n}{2}\right) + n^2 \quad (\log_2 4 = 2, k = 2, p = 0) \implies \Theta(n^2 \log n)
$$

**Example 3:**

$$
T(n) = 4T\left(\frac{n}{2}\right) + n^2 \log n
$$

- $\log_2 4 = 2, k = 2, p = 1$
- *Bangla Note:* মানে $\log_b a = k$ এবং নরমাল ($p > -1$), মানে সহজেই $f(n) \times \log n$:

$$
\Theta(n^2 \log^2 n)
$$

**Example 4:**

$$
T(n) = 2T\left(\frac{n}{2}\right) + \frac{n}{\log n} \quad (\text{or } n \log^{-1} n)
$$

- $\log_2 2 = 1, k = 1, p = -1$:

$$
\Theta(n \log \log n)
$$

**Example 5:**

$$
T(n) = 2T\left(\frac{n}{2}\right) + n \log^{-2} n
$$

- $\log_2 2 = 1, k = 1, p = -2$ *(if $p < -1$, তাহলেই হল $\Theta(n^k)$)*:

$$
\Theta(n)
$$

---

# Part 2: Time & Space Complexity of Recursive Functions

## 2.1 Calculating Time Complexity

**Definition:** The time complexity of a recursive function is the **sum of time taken by all the function calls** in the entire recursion.

It can be calculated using 3 methods:
1. Master's Theorem
2. Recursion Tree
3. Substitution Method

### Example 1: Print `"GFG"` $n$ times

```c
void A(int n) {
    if (n == 0) return;     // O(1)
    printf("GFG\n");        // O(1)
    A(n - 1);
}
```

**Recursion Tree (for $n = 4$):**

```text
A(4) [c] ──► A(3) [c] ──► A(2) [c] ──► A(1) [c] ──► A(0) [c]
```

$$
\text{Total Time} = (n + 1)c = O(n)
$$

**Substitution Method:**

$$
T(0) = c \quad (\text{base case})
$$

$$
T(n) = T(n-1) + c = T(n-k) + kc
$$

Put $n - k = 0 \implies k = n$:

$$
T(n) = T(0) + nc = (n + 1)c = O(n)
$$

### Example 2: Generate All Subsequences

```java
void rec(int i, int n) {
    if (i == n) {
        ans.add(curr);
        return;
    }
    // Take s[i]
    curr.append(s.charAt(i));
    rec(i + 1, n);
    // Not take s[i] (Backtrack)
    curr.deleteCharAt(curr.length() - 1);
    rec(i + 1, n);
}
```

**Substitution Method:**

$$
T(0) = c
$$

$$
T(n) = 2T(n-1) + c
$$

$$
T(n) = 2^k T(n-k) + (2^k - 1)c
$$

Put $n - k = 0 \implies k = n$:

$$
T(n) = 2^n c + (2^n - 1)c = (2^{n+1} - 1)c = O(2^n)
$$

**Recursion Tree (for `s = "abc"`, $n = 3$):**

```text
Level 0:                  f(0,3) [""]                     ──► c
                        /             \
Level 1:         f(1,3) ["a"]      f(1,3) [""]            ──► 2c
                 /        \         /        \
Level 2:   f(2,3)["ab"] f(2,3)["a"] f(2,3)["b"] f(2,3)[""] ──► 4c
             /    \      /    \      /    \      /    \
Level 3:  "abc"  "ab"  "ac"   "a"  "bc"   "b"   "c"   ""  ──► 8c
```

- Height $h = n + 1$

$$
TC = c + 2c + 4c + 8c + \dots \text{ ($(n+1)$ terms)} = \frac{c(2^{n+1} - 1)}{2 - 1} = O(2^n)
$$

---

## 2.2 Calculating Space Complexity (Call Stack)

```text
Total Space Complexity = Space taken to store Input + Auxiliary Space
```

- **Auxiliary Space** includes the space occupied by the **recursion call stack**.
- **Formula:**

$$
\text{Auxiliary Space} = (\text{Max no. of functions in call stack}) \times (\text{Space taken by each stack frame})
$$

$$
\text{Auxiliary Space} = (\text{Height of the recursion tree}) \times (\text{Space per stack frame})
$$

### Call Stack Visualization (Print `"GFG"`, $n = 4$)

```text
Call Stack Growth:
                ┌──────┐
                │ A(0) │ ◄── Max depth = n + 1 = 5
         ┌──────┼──────┤
         │ A(1) │ A(1) │
  ┌──────┼──────┼──────┤
  │ A(2) │ A(2) │ A(2) │
  ├──────┼──────┼──────┤
  │ A(3) │ A(3) │ A(3) │
  ├──────┼──────┼──────┤
  │ A(4) │ A(4) │ A(4) │
  └──────┴──────┴──────┘
```

- Height $h = n + 1$, each frame takes $O(1)$ space:

$$
\text{Auxiliary Space} = O((n + 1) \cdot c) = O(n)
$$

### Subsequences Space Complexity

- Even though there are $2^n$ total calls, only **one branch** is active in the call stack at any time.
- Height $h = n + 1$:

$$
\text{Auxiliary Space} = O(n)
$$

*(Note: For a complete binary tree with $N = 2^m$ total nodes, height $h = \log_2 N = m$.)*

---

# Part 3: Classic Recursion & Backtracking Problems

*(Other related topics in syllabus: Combination Sum, N-Queen Problem)*

## 3.1 Fibonacci Numbers

### Definition

$$
F(0) = 0, \quad F(1) = 1, \quad F(n) = F(n-1) + F(n-2) \quad \text{for } n \ge 2
$$

Sequence: `0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, ...`

### Java Implementation

```java
class Solution {
    static int nthFibonacci(int n) {
        if (n <= 1)
            return n;
        return nthFibonacci(n - 1) + nthFibonacci(n - 2);
    }
}
```

### Recursion Tree (for $n = 5$)

```text
                    f(5)                    ──► c
                  /      \
               f(4)      f(3)               ──► 2c
              /   \      /   \
           f(3)  f(2)  f(2)  f(1)           ──► 4c
           /  \   / \   / \
        f(2) f(1) ... ... ...
        /  \
      f(1) f(0)
```

### Complexity Analysis

**Recursion Tree (assuming full binary tree of height $n$):**

$$
TC = c + 2c + 4c + \dots \text{ ($n$ terms)} = c(2^n - 1) = O(2^n)
$$

**Tighter Bound (Golden Ratio $\phi^n$):**

$$
TC = O(1.61^n)
$$

**Substitution Method:**

$$
T(n) = T(n-1) + T(n-2) + c
$$

Upper bound by replacing $T(n-2)$ with $T(n-1)$:

$$
T(n) \le 2T(n-1) + c \implies O(2^n)
$$

**Auxiliary Space Complexity:** Height of tree is $n$:

$$
AS = O(n)
$$

---

## 3.2 Subset Sum Problem

**Problem:** Given an array `a[]` and a target `sum`, return `true` if there exists a subset whose elements add up to `sum`, else `false`.

- Example 1: `a = [3, 34, 4, 12, 5, 2]`, `sum = 9` $\implies$ `TRUE` (`{4, 5}` or `{3, 4, 2}`).
- Example 2: `a = [3, 34, 4, 12, 5, 2]`, `sum = 30` $\implies$ `FALSE`.

**Approach:** Generate subsets using **Take / Not Take** and prune dead ends early.

### Recursion Tree Indicator (`a = [3, 6, 4]`, `target = 7`)

![Subset Sum Recursion Tree](images/Code_Generated_Image.png)

### Approach 1: Accumulating `sum` (Java)

```java
class Solution {
    static boolean subsetSumRec(int i, int n, int sum, int tar, int a[]) {
        if (sum > tar) return false;   // Dead end (pruning)
        if (sum == tar) return true;   // Valid solution found
        if (i == n) return false;      // Base case (no elements left)

        boolean p1 = subsetSumRec(i + 1, n, sum + a[i], tar, a); // Take
        boolean p2 = subsetSumRec(i + 1, n, sum, tar, a);        // Not Take
        return p1 || p2;
    }

    static boolean isSubsetSum(int arr[], int sum) {
        return subsetSumRec(0, arr.length, 0, sum, arr);
    }
}
```

### Approach 2: Decrementing `rem` (Java)

State: `f(i, n, rem)` starting from `f(0, 3, 7)` $\to$ `f(1, 3, 4)` (Take 3) $\to$ `f(2, 3, -2)` (Dead end) / `f(2, 3, 4)` (Not Take 6) $\to$ `f(3, 3, 0)` (Valid!).

```java
class Solution {
    static boolean subsetSumRec(int i, int n, int rem, int a[]) {
        if (rem < 0) return false;     // Dead end
        if (rem == 0) return true;     // Valid solution found
        if (i == n) return false;      // Base case

        return subsetSumRec(i + 1, n, rem - a[i], a) ||
               subsetSumRec(i + 1, n, rem, a);
    }

    static boolean isSubsetSum(int arr[], int sum) {
        return subsetSumRec(0, arr.length, sum, arr);
    }
}
```

**Complexity:**

$$
\text{Time Complexity} = O(2^n)
$$

$$
\text{Auxiliary Space} = O(n)
$$

---

## 3.3 Rat in a Maze (Java, Python, C++)

**Problem:** Given an $n \times n$ matrix where `1` = open cell and `0` = closed cell, find all paths from `(0, 0)` to `(n-1, n-1)` without visiting the same cell twice in a single path.

- Example output: `ans = ["DDRDRR", "DRDDRR"]`.

### Key Indicators & Tricks

1. **Lexicographical Order:** Either sort the final answer list OR generate moves directly in lexicographical order: **`D`, `L`, `R`, `U`**.
2. **Offset Arrays:**
   - `dir = {'D', 'L', 'R', 'U'}`
   - `off = {{1, 0}, {0, -1}, {0, 1}, {-1, 0}}`
   - Next cell: `nr = r + off[i][0]`, `nc = c + off[i][1]`
3. **Backtracking:** Mark `vis[r][c] = true` before exploring neighbors, and reset `vis[r][c] = false` after returning.
4. **Complexity:**

$$
\text{Time Complexity} = O(3^{n \times n}) \quad \text{(at most 3 unvisited directions from each cell)}
$$

$$
\text{Auxiliary Space} = O(n \times n) \quad \text{(visited matrix + max recursion stack depth)}
$$

### Java Implementation (Using Offset Array)

```java
class Solution {
    void rec(int r, int c, int n, boolean[][] vis, int[][] maze,
             StringBuilder path, ArrayList<String> ans,
             int[][] off, char[] dir) {
        if (r == n - 1 && c == n - 1) {
            ans.add(path.toString());
            return;
        }

        vis[r][c] = true;
        for (int i = 0; i < 4; i++) {
            int nr = r + off[i][0];
            int nc = c + off[i][1];
            if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                if (!vis[nr][nc] && maze[nr][nc] == 1) {
                    path.append(dir[i]);
                    rec(nr, nc, n, vis, maze, path, ans, off, dir);
                    path.deleteCharAt(path.length() - 1);
                }
            }
        }
        vis[r][c] = false;
    }

    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> ans = new ArrayList<>();
        StringBuilder path = new StringBuilder("");
        int n = maze.length;
        boolean[][] vis = new boolean[n][n];
        int[][] off = {{1, 0}, {0, -1}, {0, 1}, {-1, 0}};
        char[] dir = {'D', 'L', 'R', 'U'};

        if (maze[0][0] == 1)
            rec(0, 0, n, vis, maze, path, ans, off, dir);
        return ans;
    }
}
```

### Python Implementation

```python
class Solution:
    def fun(self, r, c, maze, ans, path, vis):
        n = len(maze)
        if r == n - 1 and c == n - 1:
            ans.append(path)
            return

        vis[r][c] = True

        # Down (r+1, c)
        if r + 1 < n and not vis[r + 1][c] and maze[r + 1][c] == 1:
            self.fun(r + 1, c, maze, ans, path + 'D', vis)
        # Left (r, c-1)
        if c - 1 >= 0 and not vis[r][c - 1] and maze[r][c - 1] == 1:
            self.fun(r, c - 1, maze, ans, path + 'L', vis)
        # Right (r, c+1)
        if c + 1 < n and not vis[r][c + 1] and maze[r][c + 1] == 1:
            self.fun(r, c + 1, maze, ans, path + 'R', vis)
        # Up (r-1, c)
        if r - 1 >= 0 and not vis[r - 1][c] and maze[r - 1][c] == 1:
            self.fun(r - 1, c, maze, ans, path + 'U', vis)

        vis[r][c] = False

    def ratInMaze(self, maze: list[list[int]]) -> list[str]:
        ans = []
        path = ""
        n = len(maze)
        vis = [[False] * n for _ in range(n)]
        if maze[0][0] == 1:
            self.fun(0, 0, maze, ans, path, vis)
        return ans
```

### C++ Implementation

```cpp
class Solution {
public:
    void fun(int r, int c, int n, vector<vector<int>>& maze, string& path,
             vector<string>& ans, vector<vector<bool>>& vis) {
        if (r == n - 1 && c == n - 1) {
            ans.push_back(path);
            return;
        }

        vis[r][c] = true;

        // Down
        if (r + 1 < n && maze[r + 1][c] == 1 && !vis[r + 1][c]) {
            path += 'D';
            fun(r + 1, c, n, maze, path, ans, vis);
            path.pop_back();
        }
        // Left
        if (c - 1 >= 0 && maze[r][c - 1] == 1 && !vis[r][c - 1]) {
            path += 'L';
            fun(r, c - 1, n, maze, path, ans, vis);
            path.pop_back();
        }
        // Right
        if (c + 1 < n && maze[r][c + 1] == 1 && !vis[r][c + 1]) {
            path += 'R';
            fun(r, c + 1, n, maze, path, ans, vis);
            path.pop_back();
        }
        // Up
        if (r - 1 >= 0 && maze[r - 1][c] == 1 && !vis[r - 1][c]) {
            path += 'U';
            fun(r - 1, c, n, maze, path, ans, vis);
            path.pop_back();
        }

        vis[r][c] = false;
    }

    vector<string> ratInMaze(vector<vector<int>>& maze) {
        vector<string> ans;
        int n = maze.size();
        string path = "";
        vector<vector<bool>> vis(n, vector<bool>(n, false));

        if (maze[0][0] == 1)
            fun(0, 0, n, maze, path, ans, vis);
        return ans;
    }
};
```
