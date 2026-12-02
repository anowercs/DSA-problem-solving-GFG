# 4. Arrays - 3 & Stack - 1

A structured study guide covering 2D Arrays (Matrices), Boundary & Spiral Traversals, Stack fundamentals, and classic Stack problems with visual diagrams, dry runs, Java core logic, and quick intuition tips.

---

## 1. 2D Arrays / Matrix Basics

A 2D array `int[][] a = new int[4][3]` is stored in memory sequentially (Row-Major Order).

### Visualization (Grid & Memory Layout)

```text
Col ->   0     1     2
Row 0 |  a  |  b  |  c  |   (1000, 1004, 1008)
Row 1 |  d  |  e  |  f  |   (1012, 1016, 1020)
Row 2 |  .  |  .  |  4  |   --> a[2][2] = 4
Row 3 |  .  |  .  |  .  |   --> a[3][0]
```

* **Row-Wise Access ($n$ rows, $m$ cols):**
  ```java
  for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
          // access a[i][j]
      }
  }
  ```
* **Column-Wise Access:**
  ```java
  for (int j = 0; j < m; j++) {
      for (int i = 0; i < n; i++) {
          // access a[i][j]
      }
  }
  ```

---

## 2. Boundary Traversal

Traverse only the outermost border of an $n \times m$ matrix in clockwise order.

* **Intuition (How to Remember):** Walk around the 4 edges clockwise: **Top $\rightarrow$ Right $\rightarrow$ Bottom $\rightarrow$ Left**.
  * **Crucial Edge Cases:** Always guard the Bottom row with `if (n > 1)` and the Left column with `if (m > 1)` so a single-row matrix (e.g., `[1, 3, 2, 5]`) or single-column matrix doesn't get printed twice!

### 4-Step Breakdown
1. **Top row (`0`):** `j` from `0` to `m - 1`
2. **Right col (`m - 1`):** `i` from `1` to `n - 1`
3. **Bottom row (`n - 1`):** `j` from `m - 2` down to `0` *(only if `n > 1`)*
4. **Left col (`0`):** `i` from `n - 2` down to `1` *(only if `m > 1`)*

* **Core Logic (Java):**
  ```java
  for (int j = 0; j < m; j++) ans.add(mat[0][j]);
  for (int i = 1; i < n; i++) ans.add(mat[i][m - 1]);
  if (n > 1) {
      for (int j = m - 2; j >= 0; j--) ans.add(mat[n - 1][j]);
  }
  if (m > 1) {
      for (int i = n - 2; i >= 1; i--) ans.add(mat[i][0]);
  }
  ```
* **Complexity:** $TC = O(n + m)$

---

## 3. Spiral Traversal

Traverse the entire $n \times m$ matrix in a clockwise spiral from the outside in.

* **Intuition (How to Remember):** **"Repeated Boundary Traversal."** Maintain 4 shrinking walls: `sr` (start row), `er` (end row), `sc` (start col), `ec` (end col). After peeling off one outer layer, shrink all 4 walls inward (`sr++, sc++, er--, ec--`) until they cross.

### Visualization (Peeling Layers)

```text
       sc -------------------> ec
  sr  [  1,   8,   3,   4,   6 ]  |
      [ 12, ( 9,  13,   8),  9 ]  |
      [  4, ( 1,  [3], 12),  5 ]  v
      [  7, ( 6,  [8], 10), 14 ]
      [ 10, (12,  14,  18), 26 ]
  er  [ 14,   9,   2,   7,   4 ]
       <-----------------------
```
* **Output:** `1, 8, 3, 4, 6, 9, 5, 14, 26, 4, 7, 2, 9, 14, 10, 7, 4, 12, 9, 13, 8, 12, 10, 18, 14, 12, 6, 1, 3, 8`

* **Core Logic (Java):**
  ```java
  int sr = 0, er = n - 1, sc = 0, ec = m - 1;
  while (sr <= er && sc <= ec) {
      for (int j = sc; j <= ec; j++) ans.add(mat[sr][j]);
      for (int i = sr + 1; i <= er; i++) ans.add(mat[i][ec]);
      if (sr < er) {
          for (int j = ec - 1; j >= sc; j--) ans.add(mat[er][j]);
      }
      if (sc < ec) {
          for (int i = er - 1; i >= sr + 1; i--) ans.add(mat[i][sc]);
      }
      sr++; sc++; er--; ec--;
  }
  ```
* **Complexity:** $TC = O(n \times m)$

---

## 4. Stack Fundamentals

A **Stack** is a linear data structure open from only one end, following the **LIFO (Last In, First Out)** principle (like a stack of books).

### Visualization

```text
    push(B4)   pop() -> B4
       |         ^
       v         |
      +-----------+
      |    B4     | <-- top / peek()
      +-----------+
      |    B3     |
      +-----------+
      |    B2     |
      +-----------+
      |    B1     |
      +-----------+
```

### Operations Comparison ($TC = O(1)$ for all)

| Operation | Java (`Stack<T>`) | C++ (`std::stack`) | Python (`list`) |
| :--- | :--- | :--- | :--- |
| Insert at top | `st.push(x)` | `st.push(x)` | `st.append(x)` |
| Remove top | `st.pop()` | `st.pop()` | `st.pop()` |
| View top | `st.peek()` | `st.top()` | `st[-1]` |
| Get size | `st.size()` | `st.size()` | `len(st)` |
| Check empty | `st.isEmpty()` | `st.empty()` | `len(st) == 0` |

---

## 5. Remove Consecutive Two Same (Remove Pair)

Repeatedly remove pairs of adjacent identical characters until no such pairs remain.

* **Intuition (How to Remember):** **"Match & Pop."** Walk through the string. If the current character matches the top of the stack, they cancel each other out (`pop()`). Otherwise, `push()` it. Because popping exposes the previous character, cascading removals (like `"abba"` $\rightarrow$ `"aa"` $\rightarrow$ `""`) happen automatically!

### Dry Runs
* $s = \text{"aaa\underline{bb}\underline{aa}ccd"} \rightarrow \text{"aaaa\underline{cc}d"} \rightarrow \text{"\underline{aa}\underline{aa}d"} \rightarrow \underline{\text{"ad"}}$
* $s = \text{"aba\underline{cc}ddap"} \rightarrow \text{"ab\underline{aa}p"} \rightarrow \text{"abp"}$
* $s = \text{"a\underline{bb}a"} \rightarrow \text{"\underline{aa}"} \rightarrow \text{""}$

* **Core Logic (Java):**
  ```java
  Stack<Character> st = new Stack<>();
  for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (!st.isEmpty() && st.peek() == c) {
          st.pop();
      } else {
          st.push(c);
      }
  }
  StringBuilder ans = new StringBuilder();
  while (!st.isEmpty()) ans.append(st.pop());
  ans.reverse();
  return ans.length() == 0 ? "-1" : ans.toString();
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 6. Next Greater Element (NGE)

For every element in an array, find the first element to its right that is strictly greater than it. If none exists, output `-1`.

* **Example 1:** $a = [3, 1, 5, 9, 7, 4, 2, 12, 6] \rightarrow ans = [5, 5, 9, 12, 12, 12, 12, -1, -1]$
* **Example 2:** $a = [5, 1, 31, 12, 7, 6, 8, 15, 9] \rightarrow ans = [31, 31, -1, 15, 8, 8, 15, -1, -1]$

### M-I: Brute Force
* **Intuition:** For each `i`, scan right (`j = i + 1` to `n - 1`) and `break` at the first `a[j] > a[i]`.
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      ans[i] = -1;
      for (int j = i + 1; j < n; j++) {
          if (a[j] > a[i]) {
              ans[i] = a[j];
              break;
          }
      }
  }
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Efficient (Monotonic Stack — Right to Left)
* **Intuition (How to Remember):** **"Pop the shorter ones."** Traverse from right to left (`n - 1` down to `0`). Any element on the stack that is $\le a[i]$ is completely blocked by $a[i]$ and can never be the NGE for $a[i]$ or anything to its left—so `pop()` it! Whatever remains at `st.peek()` is your answer. Then `push(a[i])`.

* **Core Logic (Java):**
  ```java
  Stack<Integer> st = new Stack<>();
  int[] ans = new int[n];
  for (int i = n - 1; i >= 0; i--) {
      while (!st.isEmpty() && st.peek() <= a[i]) {
          st.pop();
      }
      ans[i] = st.isEmpty() ? -1 : st.peek();
      st.push(a[i]);
  }
  ```
* **Complexity:** $TC = O(n)$ *(each element is pushed and popped at most once)*, $AS = O(n)$

---

## 7. Reverse String using Stack

* **Intuition (How to Remember):** Push all characters onto the stack, then pop them all out—LIFO naturally reverses the order.
* **Dry Run:** $s = \text{"abcd"} \xrightarrow{\text{push}} [a, b, c, d] \xrightarrow{\text{pop}} \text{"dcba"}$

* **Core Logic (Java):**
  ```java
  Stack<Character> st = new Stack<>();
  for (int i = 0; i < s.length(); i++) st.push(s.charAt(i));

  StringBuilder ans = new StringBuilder();
  while (!st.isEmpty()) ans.append(st.pop());
  return ans.toString();
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

### Performance Note (Page 7): `StringBuilder` vs `String` Concatenation
* **Good ($O(n)$):** `ans.append(st.pop())` (or C++ `ans += st.top()`) appends in $O(1)$ amortized time.
* **Bad ($O(n^2)$):** `ans = ans + st.pop()` creates a brand-new string copy on every iteration ($1 + 2 + 3 + \dots + n = \frac{n(n+1)}{2} \implies O(n^2)$).
