# 2. Arrays - 1

A structured study guide covering fundamental array techniques, dry runs, Java core logic, and quick intuition tips to remember each algorithm.

---

## 1. Prefix Sum & Suffix Sum

### Prefix Sum
* **Intuition (How to Remember):** Think of a running total from left to right. Instead of re-adding from the start every time, just take the previous total and add the current element.
* **Array:** $a = [\underline{\underline{3, 1}}, 5, 2, 9]$
* **Result:** $PS = [3, 4, 9, 11, 20]$
* **Subarray Sums:**
  * $[3] \rightarrow 3$
  * $[3, 1] \rightarrow 4$
  * $[\underline{3, 1, 5}] \rightarrow 9$
  * $[\underline{3, 1, 5, (2)}] \rightarrow \underline{11}$
  * $[\underline{3, 1, 5, 2, 9}] \rightarrow \underline{20}$
* **Formulas:**
  * $ps[i] = a[0] + a[1] + \dots + a[i]$
  * $ps[i+1] = ps[i] + a[i+1]$
  * $ps[i] = ps[i-1] + a[i]$
* **Dry Run:**
  * $ps[0] = \underline{a[0]} = 3$
  * $ps[1] = ps[0] + a[1] = 4$
  * $ps[2] = ps[1] + a[2] = 9$
  * $ps[3] = ps[2] + a[3] = 11$
  * $ps[4] = ps[3] + a[4] = 20$
* **Core Logic (Java):**
  ```java
  ps[0] = a[0];
  for (int i = 1; i < n; i++) {
      ps[i] = ps[i - 1] + a[i];
  }
  ```
* **Complexity:** $TC = O(n)$

---

### Suffix Sum
* **Intuition (How to Remember):** The exact mirror of Prefix Sum—accumulate a running total from right to left ($n-1$ down to $0$).
* **Array:** $a = [\underline{3}, \underline{1}, \underline{9}, \underline{5}, \underline{2}]$
* **Result:** $SS = [\boxed{20, 17, 16, 7, \underline{2}}]$
* **Subarray Sums:**
  * $[2] \rightarrow 2$
  * $[5, 2] \rightarrow 7$
  * $[9, 5, 2] \rightarrow 16$
  * $[1, 9, 5, 2] \rightarrow 17$
  * $[3, 1, 9, 5, 2] \rightarrow 20$
* **Formulas:**
  * $ss[i] = a[i] + a[i+1] + \dots + a[n-1]$
  * $ss[n-1] = a[n-1]$
  * $ss[i] = ss[i+1] + a[i]$
* **Core Logic (Java):**
  ```java
  ss[n - 1] = a[n - 1];
  for (int i = n - 2; i >= 0; i--) {
      ss[i] = ss[i + 1] + a[i];
  }
  ```
* **Complexity:** $TC = O(n)$

---

## 2. Equilibrium Point

Find an index $i$ where the sum of elements strictly to its left equals the sum of elements strictly to its right.
* **Array:** $a = [3, 1, 5, \boxed{7}, 2, 1, 1, 1, 3, 1]$
* Left sum $= 9$, Right sum $= 9 \rightarrow ans = 3$

### M-I: Brute Force
* **Intuition:** For every element, manually loop left to get $ls$ and loop right to get $rs$, then compare.
* **Dry Run:**
  * $i = 0 \rightarrow ls = 0, \ rs = 22$
  * $i = 1 \rightarrow ls = 3, \ rs = 21$
  * $i = 2 \rightarrow ls = 4, \ rs = 16$
  * $i = 3 \rightarrow ls = 9, \ rs = 9 \rightarrow ans = 3$
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      int ls = 0, rs = 0;
      for (int j = 0; j <= i - 1; j++) ls = ls + a[j];
      for (int j = i + 1; j < n; j++) rs = rs + a[j];
      if (ls == rs) return i;
  }
  return -1;
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Using Prefix & Suffix Sum
* **Intuition:** Precompute $PS$ and $SS$ so you can look up the left sum ($ps[i-1]$) and right sum ($ss[i+1]$) in $O(1)$ time.
* **Dry Run:**
  * $PS = [\boxed{3}, \underline{4}, \underline{9}, \underline{16}, 18, 19, 20, 21, 24, 25]$
  * $SS = [25, \underline{22}, \underline{21}, \underline{16}, \underline{9}, \underline{7}, 6, 5, 4, 1]$
  * Comparisons $(ls, rs)$: $(0, 22), \ (3, 21), \ (4, 16), \ (9, 9)$

# Finding Equilibrium Index (Prefix & Suffix Sum Approach)

An **equilibrium index** (or pivot index) in an array is an index `i` such that the sum of elements strictly to its left equals the sum of elements strictly to its right.

---

## 📌 Example Input & Precomputed Arrays

Given the input array:

```text
Index:   0   1   2   3   4   5   6   7   8   9
arr   = [3,  1,  5,  7,  2,  1,  1,  1,  3,  1]
```

* **Prefix Sum (`PS`)**: Cumulative sum from left to right (`PS[i] = arr[0] + ... + arr[i]`).
* **Suffix Sum (`SS`)**: Cumulative sum from right to left (`SS[i] = arr[i] + ... + arr[n-1]`).

```text
PS    = [3,  4,  9, 16, 18, 19, 20, 21, 24, 25]
SS    = [25, 22, 21, 16,  9,  7,  6,  5,  4,  1]
```

---

## 🧠 Core Logic

At any index `i`:
* **Left Sum (`ls`)**: Sum of elements before `i` $\rightarrow$ `PS[i - 1]` (or `0` when `i == 0`).
* **Right Sum (`rs`)**: Sum of elements after `i` $\rightarrow$ `SS[i + 1]` (or `0` when `i == n - 1`).

We check for the first index where **`ls == rs`**.

---

## 🔍 Step-by-Step Dry Run

| Index `i` | `arr[i]` | Left Sum `ls` (`PS[i-1]`) | Right Sum `rs` (`SS[i+1]`) | Comparison `(ls, rs)` | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`0`** | `3` | `0` *(no elements on left)* | `22` (`SS[1]`) | `(0, 22)` | ❌ Not equal |
| **`1`** | `1` | `3` (`PS[0]`) | `21` (`SS[2]`) | `(3, 21)` | ❌ Not equal |
| **`2`** | `5` | `4` (`PS[1]`) | `16` (`SS[3]`) | `(4, 16)` | ❌ Not equal |
| **`3`** | `7` | `9` (`PS[2]`) | `9` (`SS[4]`) | **`(9, 9)`** | ✅ **Equilibrium Found!** |

### Why It Stops at Index `3`
At index `3` (`arr[3] = 7`):
* **Left subarray:** `[3, 1, 5]` $\rightarrow$ Sum = **`9`** (`PS[2]`)
* **Right subarray:** `[2, 1, 1, 1, 3, 1]` $\rightarrow$ Sum = **`9`** (`SS[4]`)

Since `ls == rs`, the algorithm returns **`3`** and terminates early.

---

## ⏱️ Complexity Analysis

* **Time Complexity:** $\mathcal{O}(n)$ — Single pass to build `PS`, single pass to build `SS`, and up to one pass to compare.
* **Space Complexity:** $\mathcal{O}(n)$ — Extra space used to store the `PS` and `SS` arrays.

    
* **Core Logic (Java):**

// Build ps[] and ss[] (prefix and suffix sums) beforehand
```java 
for (int i = 0; i < n; i++) {
    int ls;   // left sum
    int rs;   // right sum

    // Calculate left sum (sum of elements before index i)
    if (i > 0) {
        ls = ps[i - 1];   // use the prefix sum up to the previous index
    } else {
        ls = 0;           // no elements on the left side
    }

    // Calculate right sum (sum of elements after index i)
    if (i < n - 1) {
        rs = ss[i + 1];   // use the suffix sum starting from the next index
    } else {
        rs = 0;           // no elements on the right side
    }

    // Check if this index is an equilibrium point
    if (ls == rs) {
        return i;         // found the equilibrium index
    }
}

// No equilibrium index found
return -1;
```

  ```java  
  // Build ps[] and ss[]
  for (int i = 0; i < n; i++) {
      int ls = (i > 0) ? ps[i - 1] : 0;
      int rs = (i < n - 1) ? ss[i + 1] : 0;
      if (ls == rs) return i;
  }
  return -1;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

### M-III: Space-Optimized Running Sum
* **Intuition:** Start with `rs` holding the total array sum and `ls = 0`. As you step onto an element, subtract it from `rs`, check if `ls == rs`, and then add it to `ls` before moving on.
* **Dry Run:**
  * $a = [\underline{3}, \underline{1}, \underline{5}, \boxed{7}, 2, 1, 1, 1, 3, 1]$
  * $ls = \underline{0, 3, 4, 9}$
  * $rs = 22, 21, 16, \underline{9}$
* **Core Logic (Java):**
  ```java
  int rs = 0, ls = 0;
  for (int x : a) rs += x;
  for (int i = 0; i < n; i++) {
      rs -= a[i];
      if (ls == rs) return i;
      ls += a[i];
  }
  return -1;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(1)$

---

## 3. Prefix Max & Suffix Max

### Prefix Max
* **Intuition (How to Remember):** Keep track of the "tallest element seen so far" as you walk from left to right.
* **Array:** $a = [\underline{\underline{3, 1, 7}, 9}, 5]$
* **Result:** $pm = [3, \underline{3}, 7, \underline{9}, 9]$
* **Subarray Maxes:** $[3] \rightarrow 3$, $[3, 1] \rightarrow 3$, $[3, 1, 7] \rightarrow 7$, $[3, 1, 7, 9] \rightarrow 9$, $[3, 1, 7, 9, 5] \rightarrow 9$
* **Formula:** $pm[i] = \max(pm[i-1], a[i])$
* **Core Logic (Java):**
  ```java
  pm[0] = a[0];
  for (int i = 1; i < n; i++) {
      pm[i] = Math.max(pm[i - 1], a[i]);
  }
  ```
* **Complexity:** $TC = O(n)$

---

### Suffix Max
* **Intuition (How to Remember):** Keep track of the "tallest element seen so far" as you walk backwards from right to left.
* **Array:** $a = [\underline{3}, \underline{9}, \underline{1}, \underline{7}, \underline{2}]$
* **Result:** $sm = [\underline{9}, \underline{9}, \underline{7}, \underline{7}, \underline{2}]$
* **Subarray Maxes:** $[2] \rightarrow 2$, $[7, 2] \rightarrow 7$, $[1, 7, 2] \rightarrow 7$, $[9, 1, 7, 2] \rightarrow 9$, $[3, 9, 1, 7, 2] \rightarrow 9$
* **Formula:** $sm[i] = \max(sm[i+1], a[i])$
* **Core Logic (Java):**
  ```java
  sm[n - 1] = a[n - 1];
  for (int i = n - 2; i >= 0; i--) {
      sm[i] = Math.max(sm[i + 1], a[i]);
  }
  ```
* **Complexity:** $TC = O(n)$

---

## 4. Array Leaders

An element is a **leader** if it is greater than or equal to all elements to its right: $a[i] \ge \max(a[i+1], \dots, a[n-1])$.
* **Array:** $a = [16, \underline{17}, 4, 3, \underline{5}, \underline{2}] \rightarrow ans = [17, 5, 2]$

### M-I: Brute Force
* **Intuition:** For each element, scan everything to its right to see if it's the maximum.
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      int max_e = a[i];
      for (int j = i + 1; j < n; j++) {
          max_e = Math.max(max_e, a[j]);
      }
      if (max_e == a[i]) ans.add(a[i]);
  }
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Using Suffix Max
* **Intuition:** Precompute Suffix Max. An element is a leader if it equals the maximum of its suffix ($a[i] == sm[i]$).
* **Dry Run:** $sm = [17, \underline{17}, 5, 5, \underline{5}, \underline{2}]$
* **Core Logic (Java):**
  ```java
  // Build sm[]
  for (int i = 0; i < n; i++) {
      if (a[i] == sm[i]) ans.add(a[i]);
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

### M-III: Right-to-Left Traversal (Space Optimized)
* **Intuition (How to Remember):** Walk backwards from the right end while maintaining a single `max_e` variable. Whenever you hit a new maximum (or tie), it's a leader! Reverse the result at the end to restore left-to-right order.
* **Dry Run:**
  * $a = [\cancel{16}, \underline{17}, \cancel{3}, \cancel{4}, \underline{5}, \underline{2}]$
  * $ans = [2, 5, 17] \xrightarrow{\text{reverse}} [17, 5, 2]$
* **Core Logic (Java):**
  ```java
  int max_e = a[n - 1];
  for (int i = n - 1; i >= 0; i--) {
      max_e = Math.max(max_e, a[i]);
      if (max_e == a[i]) ans.add(a[i]);
  }
  Collections.reverse(ans);
  ```
* **Complexity:** $TC = O(n)$, $AS = O(1)$

---

## 5. Range Sum Queries

Given multiple queries $[l, r]$, return the sum of elements from index $l$ to $r$.
* **Array:** $a = [3, 1, 9, 5, 2, 7, 6]$
* **Sample Queries:** $[2, 5] \rightarrow 23$, $[1, 4] \rightarrow 17$, $[3, 6] \rightarrow 20$

### M-I: Brute Force
* **Intuition:** Loop from $l$ to $r$ for every query. Too slow for large inputs ($n = 10^6, q = 10^6 \implies \approx 1000\text{ sec}$ TLE).
* **Core Logic (Java):**
  ```java
  for (int j = 0; j < q; j++) {
      int l = queries[j][0], r = queries[j][1];
      int sum = 0;
      for (int i = l; i <= r; i++) sum = sum + a[i];
      ans.add(sum);
  }
  ```
* **Complexity:** $TC = O(nq)$

### M-II: Efficient (Using Prefix Sum)
* **Intuition (How to Remember):** To get the sum of $[l, r]$, take the total sum up to $r$ ($ps[r]$) and chop off the unwanted prefix before $l$ ($ps[l-1]$). If $l == 0$, there's nothing to chop off!
* **Formula:** $\underline{\text{sum} = ps[r] - ps[l-1]}$ (for $l > 0$)
* **Dry Run:**
  * $a = [3, 1, \boxed{9, 5, 2, 7}, 6]$, $PS = [3, 4, 13, 18, 20, 27, 33]$
  * Query $[2, 5]$: $ps[5] - ps[1] = 27 - 4 = \boxed{23}$
  * Edge case $l = 0$: Query $[0, 3]$ on $[3, 1, 9, 5, 2] \rightarrow ps[3] = 18$
* **Core Logic (Java):**
  ```java
  // Build ps[]
  for (int j = 0; j < q; j++) {
      int l = queries[j][0], r = queries[j][1];
      int sum = (l > 0) ? (ps[r] - ps[l - 1]) : ps[r];
      ans.add(sum);
  }
  ```
* **Complexity:** $TC = O(n + q)$, $AS = O(n)$ (for $n=q=10^6 \implies \approx 2\text{ msec}$)

---

## 6. Max Subarray of Size K

Find the maximum sum of any contiguous subarray of fixed size $K$.
* **Array:** $a = [3, 1, \boxed{9, 2, 5, 7}, 6, 4, 6]$, $K = 4$
* **Window Sums:** $15, \ \underline{17}, \ \underline{23}, \ 20, \ \underline{22}, \ 23$

### M-I: Brute Force
* **Intuition:** Try every possible starting index $i$ (from $0$ to $n-k$) and sum the next $k$ elements.
* **Core Logic (Java):**
  ```java
  int ans = 0;
  for (int i = 0; i < n - k + 1; i++) {
      int sum = 0;
      for (int j = i; j <= i + k - 1; j++) sum = sum + a[j];
      ans = Math.max(ans, sum);
  }
  ```
* **Complexity:** $TC = O(nk)$

### M-II: Using Prefix Sum
* **Intuition:** Treat each window $[i, i+k-1]$ as a Range Sum Query and compute its sum in $O(1)$ using $PS$.
* **Core Logic (Java):**
  ```java
  int ans = 0;
  for (int i = 0; i < n - k + 1; i++) {
      int sum = (i == 0) ? ps[k - 1] : (ps[i + k - 1] - ps[i - 1]);
      ans = Math.max(ans, sum);
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

### M-III: Sliding Window Approach
* **Intuition (How to Remember):** **"Slide, Subtract, Add."** Compute the first window's sum. Every time you slide the window 1 step right, subtract the element leaving on the left (`a[i-1]`) and add the new element entering on the right (`a[i+k-1]`).
* **Dry Run:**
  * Window 0: $15$
  * Window 1: $15 + 5 - 3 = 17$
  * Window 2: $17 - 1 + 7 = \mathbf{23}$
  * Window 3: $23 - 9 + 6 = 20$
* **Core Logic (Java):**
  ```java
  int sum = 0;
  for (int i = 0; i < k; i++) sum += a[i];
  int ans = sum;
  for (int i = 1; i < n - k + 1; i++) {
      sum = sum - a[i - 1] + a[i + k - 1];
      ans = Math.max(ans, sum);
  }
  ```
* **Complexity:** $TC = O(n)$, $AS = O(1)$

---

## 7. Pair Sum (Two Sum)

Check if there exist two distinct indices $i, j$ such that $a[i] + a[j] == t$.
* **Array:** $a = [\underline{9}, 1, 3, 5, 12, 20, 17, 36]$, Target $t = 26$
* **Total Pairs:** ${^nC_2} = \frac{n(n-1)}{2}$

### M-I: Brute Force
* **Intuition:** Check every unique pair $(i, j)$ where $j > i$.
* **Dry Run ($n = 5$):**
  * $i = 0 \rightarrow j = 1, 2, 3, 4$
  * $i = 1 \rightarrow j = 2, 3, 4$
  * $i = 2 \rightarrow j = 3, 4$
  * $i = 3 \rightarrow j = 4$
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
          if (a[i] + a[j] == t) return true;
      }
  }
  return false;
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Sorting + Two Pointers
* **Intuition (How to Remember):** Sort the array so small numbers are on the left and big numbers are on the right. Put pointers at both ends (`i = 0`, `j = n - 1`):
  * Sum too **big**? Move right pointer left (`j--`) to shrink the sum.
  * Sum too **small**? Move left pointer right (`i++`) to grow the sum.
* **Dry Run:**
  * Sorted: $a = [\underline{1, 3, 5, 9, 12, 17, 20, 36}]$, $t = 26$
  * $1 + 36 > 26 \rightarrow j--$
  * $1 + 20 < 26 \rightarrow i++$
  * $3 + 20 < 26 \rightarrow i++$
  * $5 + 20 < 26 \rightarrow i++$
  * $9 + 20 > 26 \rightarrow j--$
  * $\underline{9 + 17 = 26 == t} \rightarrow \text{Found}$
* **Core Logic (Java):**
  ```java
  Arrays.sort(a);
  int i = 0, j = n - 1;
  while (i < j) {
      if (a[i] + a[j] > target) j--;
      else if (a[i] + a[j] < target) i++;
      else return true;
  }
  return false;
  ```
* **Complexity:** $TC = O(n \log n + n) = O(n \log n)$ (due to sorting), $AS = O(1)$
