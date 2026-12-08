# 7. Hashing - 2

A structured study guide covering Hash Map problem patterns—Pair Sum (Distinct, Duplicates, Count), Election Winner, Zero Sum Subarrays (Exists & Count), and Longest Subarray with Sum K—with visual diagrams, dry runs, Java core logic, and quick intuition tips.

---

## 1. Pair Sum in Distinct Array

Given an array of **distinct** elements and a target `sum`, check if there exist two indices $i \neq j$ such that $a[i] + a[j] == \text{sum}$.

* **Example:** $a = [3, 9, 1, 5, 7, 12, 6]$, $\text{sum} = 13 \rightarrow 12 + 1 = \underline{13} \implies \text{true}$

### M-I: Brute Force
* Check all pairs $(i, j)$ with $j > i$.
* **Complexity:** $TC = O(n^2)$

### M-II: Efficient (HashMap)
* **Intuition (How to Remember):** **"Store all, look up the complement (`rem = sum - a[i]`)."**
  * **Crucial Edge Case:** If $a = [3, 1, 2, 4]$ and $\text{sum} = 8$, at `a[i] = 4`, `rem = 4` will match itself in the map! Always check `rem != a[i]`.
* **Core Logic (Java):**
  ```java
  HashMap<Integer, Boolean> mp = new HashMap<>();
  for (int x : a) mp.put(x, true);

  for (int x : a) {
      int rem = sum - x;
      if (rem != x && mp.containsKey(rem)) return true;
  }
  return false;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 2. Pair Sum in Array (With Duplicates)

Same as above, but the array **can contain duplicate elements** (e.g., $a = [3, 4, 2, 4]$, $\text{sum} = 8 \implies \text{true}$).

* **Intuition (How to Remember):** Store **frequencies** instead of booleans.
  * If `rem != a[i]`: just check if `rem` exists in the map.
  * If `rem == a[i]`: check if `mp.get(rem) >= 2` (meaning it appears at least twice).
* **Core Logic (Java):**
  ```java
  HashMap<Integer, Integer> mp = new HashMap<>();
  for (int x : a) mp.put(x, mp.getOrDefault(x, 0) + 1);

  for (int x : a) {
      int rem = target - x;
      if (rem != x) {
          if (mp.containsKey(rem)) return true;
      } else {
          if (mp.get(rem) >= 2) return true;
      }
  }
  return false;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 3. Election Winner

Given an array of candidate names (votes), return the name of the candidate with the maximum votes and their vote count. In case of a tie, return the **lexicographically smallest** name.

* **Intuition (How to Remember):** Count frequencies in a `HashMap<String, Integer>`. Update `winner` if a candidate gets strictly more votes, OR if they tie `maxc` and `name.compareTo(winner) < 0`.
* **Core Logic (Java):**
  ```java
  HashMap<String, Integer> mp = new HashMap<>();
  String winner = "";
  int maxc = 0;

  for (String name : arr) {
      int count = mp.getOrDefault(name, 0) + 1;
      mp.put(name, count);

      if (count > maxc) {
          maxc = count;
          winner = name;
      } else if (count == maxc && name.compareTo(winner) < 0) {
          winner = name;
      }
  }
  ```
* **Complexity:** $TC = O(n \times \text{len})$, $AS = O(n)$

---

## 4. Count Pairs with Given Sum

Count the total number of pairs $(i, j)$ with $i < j$ such that $a[i] + a[j] == \text{target}$.

* **Example:** $a = [1, 5, 7, -1, 5]$, $\text{target} = 6 \rightarrow (1,5), (7,-1), (1,5) \implies \text{ans} = 3$
* **Intuition (How to Remember):** **"Look back, then insert."** Traverse left to right in a single pass. For each `a[i]`, add `mp.getOrDefault(target - a[i], 0)` to `ans` (counting how many valid partners appeared *before* `i`), and *then* increment `a[i]`'s frequency in the map. This naturally avoids double-counting and self-pairing!
* **Dry Run ($t = 10$, array of `4`s and `6`s):**
  * `ans` $= 0 + 1 + 1 + 2 + 2 = \underline{6}$
* **Core Logic (Java):**
  ```java
  HashMap<Integer, Integer> mp = new HashMap<>();
  int ans = 0;
  for (int x : a) {
      int rem = target - x;
      ans += mp.getOrDefault(rem, 0);
      mp.put(x, mp.getOrDefault(x, 0) + 1);
  }
  return ans;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 5. Subarray with Zero Sum (Exists?)

Check if there exists any contiguous subarray whose sum is `0`.

* **Intuition (How to Remember):** **"Repeating Prefix Sum = Zero-Sum Subarray."**
  * If the prefix sum up to `l - 1` is $x$ (say `20`), and the prefix sum up to `r` is *also* $x$ (`20`), then the subarray in between `[l, r]` must sum to `0` ($20 + 0 = 20$).
  * **Edge Case:** If the prefix sum itself becomes `0` (`sum == 0`), the subarray `[0, i]` has sum `0`!

### Visualization (Pages 5–6 Diagram)
```text
Index:  0 ---------> l-1 | l ---------> r |
                         |    sum = 0     |
        |<-- ps = 20 --->|<--- + 0 ------>|
        |<----------- ps = 20 ----------->|
```
* **Formula:** $ps[l-1] + \text{sum}(l \dots r) = ps[r] \implies \text{if } \text{sum}(l \dots r) == 0, \text{ then } ps[l-1] == ps[r]$.

### Dry Runs
* **Example 1:** $a = [3, 9, \boxed{5, -1, 6, 2, -12}, 8, 13]$
  * $PS = [3, \underline{12}, 17, 16, 22, 24, \underline{12}, 20, 33]$ $\rightarrow$ `12` repeats $\implies \text{true}$
* **Example 2 (Edge Case):** $a = [\underline{3, 1, 2, -1, -5}, 7]$
  * $PS = [3, 4, 6, 5, \underline{0}, 7]$ $\rightarrow$ `sum == 0` $\implies \text{true}$

### Core Logic (Java)
```java
HashSet<Integer> set = new HashSet<>();
int sum = 0;
for (int x : a) {
    sum += x;
    if (sum == 0 || set.contains(sum)) return true;
    set.add(sum);
}
return false;
```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 6. Zero Sum Subarrays (Count)

Count the **total number** of subarrays whose sum equals `0`.

* **Intuition (How to Remember):** At index `i`, the number of zero-sum subarrays ending at `i` equals **how many times the current prefix sum `sum` has occurred before** (plus `1` if `sum == 0`). Store prefix sum frequencies in a `HashMap`.
* **Dry Run:** $a = [6, -1, -3, 4, -2, 2, 4, 6, -12, -7]$
  * $PS = [\underline{6}, 5, 2, \underline{6}, \underline{4}, \underline{6}, 10, 16, \underline{4}, -3]$
  * Matches: `6` (1st repeat: `+1`), `6` (2nd repeat: `+2`), `4` (1st repeat: `+1`) $\implies \text{ans} = 1 + 2 + 1 = \underline{4}$.
* **Core Logic (Java):**
  ```java
  HashMap<Integer, Integer> mp = new HashMap<>();
  int sum = 0, ans = 0;
  for (int x : a) {
      sum += x;
      ans += mp.getOrDefault(sum, 0);
      if (sum == 0) ans++;
      mp.put(sum, mp.getOrDefault(sum, 0) + 1);
  }
  return ans;
  ```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 7. Longest Subarray with Sum K

Find the **maximum length** of a contiguous subarray whose sum equals `k` (works with positive, negative, and zero elements).

* **Intuition (How to Remember):** **"Look for `sum - k`, and only store the FIRST occurrence."**
  * If current prefix sum is `sum`, we need an earlier prefix sum of `sum - k` so that the subarray between them sums to `k`.
  * Length = `i - mp.get(sum - k)`.
  * **Crucial Rule:** Only put `sum` into the map if `!mp.containsKey(sum)`. Keeping the **earliest** index guarantees the **longest** subarray!

### Visualization (Page 9 Diagram)
```text
Index:  0 ---------> j | j+1 ---------> i |
        |<-- sum - k ->|<------ k ------->|
        |<------------ sum -------------->|
        Length = i - j
```

* **Dry Run:** $a = [3, 1, 9, 2, 7, 5]$, $k = 12$
  * $PS = [3, 4, 13, \underline{15}, 22, \underline{27}]$
  * At index `5` (`ps = 27`): look for $27 - 12 = 15$ (found at index `3`) $\rightarrow$ length $= 5 - 3 = 2$ (`[7, 5]`).

### Core Logic (Java)
```java
HashMap<Integer, Integer> mp = new HashMap<>();
int sum = 0, ans = 0;
for (int i = 0; i < n; i++) {
    sum += a[i];
    if (sum == k) {
        ans = i + 1;
    }
    if (mp.containsKey(sum - k)) {
        ans = Math.max(ans, i - mp.get(sum - k));
    }
    // Only store the first occurrence to maximize length
    if (!mp.containsKey(sum)) {
        mp.put(sum, i);
    }
}
return ans;
```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

### Quick Recap Note (Page 10)
* **Sliding Window of Fixed Size $K$:** On $a = [2, 9, 5, 7, 12, 6, 19, 8]$ with $k = 4$:
  * Window 0 (`[2, 9, 5, 7]`): `sum = 23`
  * Slide 1: `23 + 12 - 2 = 33`
  * Slide 2: `33 + 6 - 9 = 30`
