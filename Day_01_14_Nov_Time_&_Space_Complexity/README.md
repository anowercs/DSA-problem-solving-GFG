# 1. Time and Space Complexity

A structured study guide covering Asymptotic Analysis, Big-O notation, Best/Worst/Average cases, standard loop complexities, Space vs. Auxiliary Space, and Array terminology (Subarray, Subsequence, Prefix, Suffix) with visual diagrams, dry runs, Java core logic, and quick intuition tips.

## 1. Foundations: Why Time & Space Complexity?

* **Data Structure:** A way to organize and store data efficiently (e.g., an array `int[100]` for student heights, a Graph for a city map).
* **Algorithm:** A well-defined sequence of steps that takes an input and produces an output (e.g., sorting an unsorted array).
* **Why not measure exact execution time (e.g., `0.0312 sec`)?**
  * It is **machine-dependent** (varies by CPU, hardware specs, and current RAM load).
  * You get different values on every run, and you waste time actually executing the program.
* **Solution:** Measure time as a function of **input size ($n$)** by counting the number of elementary operations executed.

---

## 2. Example: Sum of First $n$ Natural Numbers

* **Intuition (How to Remember):** Compare how the number of operations scales as $n$ grows. Always aim for fewer operations!

### M-I: Mathematical Formula ($TC = O(1)$)
```java
int ans = n * (n + 1) / 2;
```
* Operations: constant ($c = a \cdot n^0$).

### M-II: Single Loop ($TC = O(n)$)
```java
int ans = 0;
for (int i = 1; i <= n; i++) {
    ans += i;
}
```
* Operations: linear ($an + b$).

### M-III: Nested Loop ($TC = O(n^2)$)
```java
int ans = 0;
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) {
        ans++;
    }
}
```
* **Dry Run ($n = 4$):** $1 + 2 + 3 + 4 = 10$ increments.
* Operations: $1 + 2 + \dots + n = \frac{n(n+1)}{2} = an^2 + bn + c$.
* **Efficiency Ranking:** $\text{M-I} < \text{M-II} < \text{M-III}$

---

## 3. Order of Growth & Asymptotic Analysis

* **Asymptotic Analysis:** Evaluating how an algorithm's runtime behaves when the input size $n$ becomes **very large** ($n \to \infty$).
* **Order of Growth:** The highest-degree (fastest-growing) term in the complexity equation.
  * **Rule of Thumb:** Drop all **constants** and **lower-order terms**.
  * *Examples:* $3n^2 + 5n + 7 \rightarrow n^2$, $\quad 30n + 40 \rightarrow n$.

### Big-O Notation ($O$) — Upper Bound (Worst Case)
* **Formal Definition:** $f(n) \in O(g(n))$ if there exist positive constants $c$ and $n_0$ such that:
  $$0 \le f(n) \le c \cdot g(n) \quad \forall n \ge n_0$$
* **Proof Dry Run:** Is $f(n) = 3n^2 + 5n + 7 \in O(n^2)$?
  * Test $c = 6$:
    * At $n = 2$: $\text{LHS} = 29$, $\text{RHS} = 24$ (Fails)
    * At $n = 3$: $\text{LHS} = 49 \le \text{RHS} = 54$ (Holds for all $n \ge 3$)
  * Thus, valid with $c = 6, n_0 = 3$ (or $c = 15, n_0 = 1$).
* **Tight vs. Loose Upper Bound:**
  * $3n^2 + 5n + 7 \in O(n^4)$ is mathematically true, but it is a **loose** bound. We always state the **tight** upper bound: $O(n^2)$.
  * $3n^2 + 5n + 7 \notin O(n)$ because a quadratic function will eventually overtake *any* linear function $c \cdot n$ (even if $c = 10^5$).
  * *Notation note:* $O(g(n))$ represents a **set** of functions, so $f(n) \in O(g(n))$ (often written loosely as $f(n) = O(g(n))$, never backwards as $O(n^2) = 3n^2 + 5n + 7$).

### Visualization: Quadratic vs. Linear Growth (Page 5 Diagram)
```text
Time
  ^                         /  f(n) = 3n^2 + 5n + 7 (grows faster)
  |                        /
  |                   ...-/--- c * n (linear, eventually overtaken)
  |             ...---   /
  |       ...---       _/
  | ...---         __--
  +---------------------------------> Input Size (n)
```

---

## 4. Best, Worst, and Average Case

* **Example:** Check if `0` is present in an array `a[]`.
  ```java
  boolean ans = false;
  for (int i = 0; i < n; i++) {
      if (a[i] == 0) {
          ans = true;
          break;
      }
  }
  ```
* **Best Case:** `a[0] == 0` $\rightarrow$ loop breaks immediately $\implies TC = O(1)$.
* **Worst Case:** `0` is at `a[n-1]` or not present at all $\implies TC = O(n)$.
* **Average Case:** Expected time over all possible inputs (usually hard to compute).
* **Intuition:** In competitive programming and interviews (e.g., `TL = 1 sec`), we almost always analyze the **Worst Case** to guarantee our code passes every test case without TLE (Time Limit Exceeded).

---

## 5. Standard Loops & Their Time Complexities

| Loop Pattern (Java) | Work / Derivation | Time Complexity |
| :--- | :--- | :--- |
| `int a = 1; a = a + 5;` | Fixed number of operations ($c \cdot n^0$) | $O(1)$ |
| `for (int i = 0; i < n; i++)` | Runs $n$ times ($an + b$) | $O(n)$ |
| `for (i = 0; i < n; i++)`<br>`  for (j = 0; j < n; j++)` | $n \times n$ iterations | $O(n^2)$ |
| `for (i = 0; i < n; i++)`<br>`  for (j = 0; j <= i; j++)` | $1 + 2 + \dots + n = \frac{n(n+1)}{2}$ | $O(n^2)$ |
| Nested $O(n^2)$ loop followed by a separate $O(m)$ loop | Add sequential complexities | $O(n^2 + m)$ |
| `for (int i = 1; i <= n; i = i * 2)` | $i = 1, 2, 4, 8, \dots, 2^k \implies 2^k = n \implies k = \log_2 n$ | $O(\log_2 n)$ |
| `for (int i = n; i >= 1; i = i / 2)` | Halving $n$ until $1$ takes $\log_2 n$ steps | $O(\log_2 n)$ |
| `for (int i = 2; i <= n; i = i * i)` *(H/W)* | $i = 2, 2^2, 2^4, 2^8, \dots, 2^{2^k} \implies 2^{2^k} = n$ | $O(\log \log n)$ |

* **Intuition (How to Remember):**
  * Adding/subtracting a constant (`i++`) $\rightarrow$ **Linear** $O(n)$.
  * Multiplying/dividing by a constant (`i *= 2` or `i /= 2`) $\rightarrow$ **Logarithmic** $O(\log n)$.
  * Squaring (`i *= i`) $\rightarrow$ **Double Logarithmic** $O(\log \log n)$.

---

## 6. Space Complexity vs. Auxiliary Space

$$\text{Space Complexity} = \text{Input Space} + \text{Auxiliary Space}$$

* **Input Space:** Memory required to store the given input (e.g., input array `a[n]` takes $O(n)$).
* **Auxiliary Space ($AS$):** **Extra** memory allocated by your algorithm to solve the problem.
* **Examples:**
  1. Input `a[n]`, extra variables `i, j, sum` $\rightarrow$ Input: $O(n)$, Auxiliary: $O(1)$, Total Space: $O(n)$.
  2. Input `a[n]`, extra 2D table `dp[n][n]` $\rightarrow$ Input: $O(n)$, Auxiliary: $O(n^2)$, Total Space: $O(n^2)$.

---

## 7. Essential Array Terminology

### A. Subarray
* **Definition:** A **contiguous** segment of an array, represented by start and end indices `[l, r]`.
* **Total Subarrays:** $\frac{n(n+1)}{2}$
* **Dry Run ($a = [1, 5, 3, 2]$, $n = 4$):**
  * Length 1 ($4$): `[1], [5], [3], [2]`
  * Length 2 ($3$): `[1, 5], [5, 3], [3, 2]`
  * Length 3 ($2$): `[1, 5, 3], [5, 3, 2]`
  * Length 4 ($1$): `[1, 5, 3, 2]`
  * Total $= 4 + 3 + 2 + 1 = 10 = \frac{4 \times 5}{2}$.

### B. Subsequence
* **Definition:** Formed by deleting zero or more elements from the array while **preserving the relative order** of the remaining elements (does **not** need to be contiguous).
* **Total Subsequences:** $2^n$ *(each element has 2 choices: pick or skip)*.
* **Example ($a = [3, 1, 9, 2, 5, 7, 8, 4]$):**
  * Valid: `[3, 9, 2, 7]`, `[1, 2, 5]`, `[9, 5, 7]`, `[]`
  * Invalid: `[9, 7, 5]` *(order changed!)*.

### C. Prefix & Suffix
* **Prefix:** A subarray that **starts at index `0`** (`[0, i]`).
  * For $a = [3, 1, 2, 5, 7]$: `[3]`, `[3, 1]`, `[3, 1, 2]`, `[3, 1, 2, 5]`, `[3, 1, 2, 5, 7]`.
* **Suffix:** A subarray that **ends at index `n - 1`** (`[i, n - 1]`).
  * For $a = [3, 1, 2, 5, 7]$: `[7]`, `[5, 7]`, `[2, 5, 7]`, `[1, 2, 5, 7]`, `[3, 1, 2, 5, 7]`.
