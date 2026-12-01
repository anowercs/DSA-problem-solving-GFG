# 3. Arrays - 2

A structured study guide covering classic array problems, dry runs, visual diagrams, Java core logic, and quick intuition tips to remember each algorithm.

## 1. Trapping Rain Water

Given an array representing elevation bar heights, calculate the total amount of rainwater trapped between the bars.

* **Array:** $a = [3, 0, 1, 0, 4, 0, 2]$
* **Water per block:** $[0, 3, \underline{2}, 3, 0, 2, 0]$
* **Total Water:** $3 + 2 + 3 + 2 = \underline{10}$

### Visualization (Elevation & Trapped Water)

```text
Height
  4 |                 [█]
  3 | [█] ~ ~ ~ ~ ~ ~ [█]
  2 | [█] ~ ~ ~ ~ ~ ~ [█] ~ ~ [█]
  1 | [█] ~ ~ [█] ~ ~ [█] ~ ~ [█]
  0 +-----------------------------
Idx:   0   1   2   3   4   5   6
Bar:   3   0   1   0   4   0   2
Water: 0   3   2   3   0   2   0   --> Total = 10
```
*(Legend: `[█]` = solid bar, `~` = trapped rainwater)*

### Boundary Wall Intuition (Page 2 Diagram)

The outermost bars (index `0` and `n-1`) can never hold water on top of them because there is no support wall outside them. Water is always bounded between the tallest walls on the left and right:

```text
      x                                     x
          [█] <---------------------> [█]
     [█]  [█]                         [█]  [█]
     [█]  [█]           [█]           [█]  [█]
    -------------------------------------------
     0  --->                           <--- n-1
```

* **Core Formula:**
  $$\text{water}[i] = \min(\text{left support}, \text{right support}) - a[i]$$
  * $\text{left support} = \max(a[0 \dots i])$ *(Prefix Max)*
  * $\text{right support} = \max(a[i \dots n-1])$ *(Suffix Max)*

### Dry Runs

* **Example 1:** $a = [3, 0, 1, 0, 4, 0, 2]$
  * `left` (`pmax`): $[3, 3, 3, 3, 4, 4, 4]$
  * `right` (`smax`): $[4, 4, 4, 4, 4, 2, 2]$
  * `min(l, r)`: $[3, 3, 3, 3, 4, 2, 2]$
  * `water`: $[0, 3, 2, 3, 0, 2, 0] \rightarrow \text{Sum} = \underline{10}$

* **Example 2:** $a = [0, 0, 1, 0, 4, 0, 2]$
  * `left`: $[0, 0, 1, 1, 4, 4, 4]$
  * `right`: $[4, 4, 4, 4, 4, 2, 2]$
  * `min(l, r)`: $[0, 0, 1, 1, 4, 2, 2]$
  * `water`: $[0, 0, 0, 1, 0, 2, 0] \rightarrow \text{Sum} = 3$

### M-I: Brute Force

* **Intuition:** For every block $i$, scan left to find the tallest wall (`ls`) and scan right to find the tallest wall (`rs`). The water level is capped by the shorter of the two walls.
* **Core Logic (Java):**
  ```java
  int ans = 0;
  for (int i = 0; i < n; i++) {
      int ls = a[0], rs = a[n - 1];
      for (int j = 0; j <= i; j++) ls = Math.max(ls, a[j]);
      for (int j = i; j < n; j++) rs = Math.max(rs, a[j]);
      ans += Math.min(ls, rs) - a[i];
  }
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Efficient (Using Prefix Max & Suffix Max)

* **Intuition (How to Remember):** Water above any bar depends on the **tallest bar to its left** and the **tallest bar to its right**. Precompute `pmax[]` and `smax[]` so you can get both walls in $O(1)$ time.
* **Core Logic (Java):**
  ```java
  int[] pmax = new int[n], smax = new int[n];
  pmax[0] = a[0];
  for (int i = 1; i < n; i++) pmax[i] = Math.max(pmax[i - 1], a[i]);

  smax[n - 1] = a[n - 1];
  for (int i = n - 2; i >= 0; i--) smax[i] = Math.max(smax[i + 1], a[i]);

  int ans = 0;
  for (int i = 0; i < n; i++) {
      ans += Math.min(pmax[i], smax[i]) - a[i];
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 2. Indexes of Subarray Sum (Non-Negative Elements)

Given an array of **non-negative** integers ($a[i] \ge 0$) and a `target`, find the **1-based** start and end indexes `[l+1, r+1]` of the first contiguous subarray whose sum equals `target`. Return `[-1]` if not found.

* **Total Subarrays:** $\frac{n(n+1)}{2}$
* **Example:** $a = [3, \underline{1, 0, 5, 12}, 9, 8, 14]$, $t = 18 \rightarrow$ 0-based $[1, 4]$, 1-based $[2, 5]$

### M-I: Brute Force

* **Intuition:** Fix a starting index `i`, keep adding elements with `j`, and check if `sum == target`.
* **Dry Run ($a = [1, 3, 0, 2]$):**
  * $i = 0$: $[1]=1, \ [1, 3]=4, \ [1, 3, 0]=4, \ [1, 3, 0, 2]=6$
  * $i = 1$: $[3]=3, \ [\underline{3, 0}]=3, \ [\underline{3, 0, 2}]=5$
  * $i = 2$: $[0]=0, \ [0, 2]=2$
  * $i = 3$: $[2]=2$
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      int sum = 0;
      for (int j = i; j < n; j++) {
          sum += a[j];
          if (sum == target) {
              ans.add(i + 1);
              ans.add(j + 1);
              return ans;
          }
      }
  }
  ans.add(-1);
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Efficient (2 Pointers / Variable-Size Sliding Window)

* **Intuition (How to Remember):** **"Expand right, shrink left."** Because all numbers are $\ge 0$, expanding `r` always increases (or keeps) the sum, and shrinking `l` always decreases it.
  * **Crucial Edge Case (`l <= r`):** If `target == 0` (e.g., $a = [1, 2, 3]$) or a single element exceeds `target`, the `while (sum > target)` loop can push `l` past `r` (`l > r`), making `sum == 0` falsely match `target == 0`. Always check `sum == target && l <= r`!

### Visualization: Why Sliding Window is $O(n)$ and Not $O(n^2)$ (Page 4 Diagram)

Even though there is a `while` loop inside the `for` loop, both pointers `r` and `l` **only move forward** from `0` to `n - 1`:

```text
Index:  0 -----------------------> n-1
r:      |--expand--> |--expand--> |      (Total moves <= n)
l:          |--shrink--> |--shrink-->    (Total moves <= n)

Total operations = n (for r) + n (for l) = 2n => O(n)
```

* **Dry Run 1:** $a = [3, 1, 9, 12, 52, \underline{17, 14}, 26, 18]$, $t = 31$
  * Expand `r`: `sum` $= 3, 4, 13, 25, 77 > 31$
  * Shrink `l`: `sum` $= 74, 73, 64, 52, 0 < 31$
  * Expand `r`: `sum` $= 17 < 31 \rightarrow 17 + 14 = \underline{31 == t} \rightarrow \text{Found!}$

* **Dry Run 2 (Edge Case):** $a = [1, 9, 12, 117, \boxed{4}, 3]$, $t = 25$
  * `sum` $= 1, 10, 22, 139 > 25 \rightarrow$ shrink: $138, 129, 117, 0$ *(here `l` passes `r`)* $\rightarrow$ next `r` gives `sum` $= 4$.

* **Core Logic (Java):**
  ```java
  int l = 0, sum = 0;
  for (int r = 0; r < n; r++) {
      sum += a[r];
      while (sum > target && l <= r) {
          sum -= a[l];
          l++;
      }
      if (sum == target && l <= r) {
          ans.add(l + 1);
          ans.add(r + 1);
          break;
      }
  }
  if (ans.isEmpty()) ans.add(-1);
  ```
* **Complexity:** $TC = O(n + n) = O(n)$, $AS = O(1)$

---

## 3. Kadane's Algorithm (Maximum Subarray Sum)

Given an array containing both positive and negative integers, find the contiguous subarray with the largest sum.

* **Example:** $a = [1, -3, \boxed{2}, -1] \rightarrow ans = 2$
* **All Subarrays:** $[1], [-3], [2], [-1], [1,-3], [-3,2], [2,-1], [1,-3,2], [-3,2,-1], [1,-3,2,-1]$

### M-I: Brute Force

* **Intuition:** Compute the sum of every possible subarray and track the maximum.
* **Complexity:** $TC = O(n^2)$

### M-II: Kadane's Algorithm

* **Intuition (How to Remember):** **"Drop negative baggage."** Walk through the array adding elements to `sum`. Always update `ans = max(ans, sum)` *first*. If your running `sum` ever drops to $\le 0$, carrying it forward will only drag down the next element ($-10 + y < y$), so reset `sum = 0` and start a fresh subarray at the next index.
  * **Crucial Edge Case (All Negative Numbers):** Always initialize `ans = a[0]` (never `0`!), so if all elements are negative, you still return the largest (least negative) element.

* **Dry Run 1 (Mixed):** $a = [1, 3, -2, 8, -7, -8, 4, \dots]$
  * `sum` $= 1, 4, 2, \underline{10}, 3, -5 \xrightarrow{\text{reset}} 0, 4, \dots$

* **Dry Run 2 (All Negative):** $a = [-5, -3, \boxed{-2}, -4]$
  * `ans` starts at $-5$.
  * `sum` values: $-5 \ (\text{reset}), \ -3 \ (\text{reset}), \ \underline{-2} \ (\text{reset}), \ -4 \ (\text{reset}) \rightarrow ans = \underline{-2}$.

* **Core Logic (Java):**
  ```java
  int ans = a[0]; // Always initialize with a[0], not 0
  int sum = 0;
  for (int r = 0; r < n; r++) {
      sum += a[r];
      ans = Math.max(ans, sum);
      if (sum <= 0) {
          sum = 0;
      }
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(1)$
