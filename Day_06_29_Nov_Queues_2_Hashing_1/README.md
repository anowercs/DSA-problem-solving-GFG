# 6. Queues - 2 & Hashing - 1

A structured study guide covering Queue problems (Reverse First K, Generate Binary Numbers, Sliding Window Maximum) and Hashing fundamentals (DAT, Hash Maps, Collisions, String Hashing) with visual diagrams, dry runs, Java core logic, and quick intuition tips.

## 1. Reverse First K Elements of a Queue

Given a queue `q` of size `n` and an integer `k`, reverse the order of the first `k` elements while leaving the remaining `n - k` elements in their original relative order.

* **Intuition (How to Remember):** **"Pop K to Stack, Push Back, Rotate the Rest."**
  1. Move the first `k` elements from the Queue into a Stack (this reverses them).
  2. Pop all `k` elements from the Stack back into the rear of the Queue.
  3. Move the remaining `n - k` elements from the front of the Queue to the rear so the reversed `k` elements sit at the front.

### Dry Run ($k = 4$)

```text
Initial q:   [3, 5, 9, 7, 2, 8, 4]
Step 1 (Stack): st = [3, 5, 9, 7] (top=7),   q = [2, 8, 4]
Step 2 (Push):  q = [2, 8, 4, 7, 9, 5, 3]
Step 3 (Rotate n-k=3 elements):
                q = [7, 9, 5, 3, 2, 8, 4]
```

### Core Logic (Java)

```java
int n = q.size();
if (n < k) return q;

Stack<Integer> st = new Stack<>();
for (int i = 0; i < k; i++) st.push(q.poll());
while (!st.isEmpty()) q.add(st.pop());
for (int i = 0; i < n - k; i++) q.add(q.poll());
return q;
```

* **Complexity:** $TC = O(n)$, $AS = O(k)$

---

## 2. Generate Binary Numbers (1 to N)

Generate binary representations of all integers from `1` to `n`.

* **Intuition (How to Remember):** **"BFS Tree: Append `'0'` and `'1'`."** Start by pushing `"1"` into a Queue. Repeatedly poll the front string `s`, add it to `ans`, and push `s + "0"` and `s + "1"` to the back of the queue (stopping once you've generated `n` numbers).

### Visualization ($n = 6$)

```text
             "1"
           /     \
       "10"       "11"
       /  \       /
    "100" "101" "110"

Output: ["1", "10", "11", "100", "101", "110"]
```

### Core Logic (Java)

```java
Queue<String> q = new LinkedList<>();
ArrayList<String> ans = new ArrayList<>();
q.add("1");
int c = 1;

while (!q.isEmpty()) {
    String str = q.poll();
    ans.add(str);
    if (c < n) { q.add(str + "0"); c++; }
    if (c < n) { q.add(str + "1"); c++; }
}
return ans;
```

* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 3. K-Sized Subarray Maximum (Sliding Window Maximum)

Find the maximum element in every contiguous subarray (window) of size `k`.

* **Example 1:** $a = [3, 1, 9, 5, 7, 12, 14, 16, 8]$, $k = 4 \rightarrow ans = [9, 9, 12, 14, 16, 16]$
* **Example 2:** $a = [3, 5, 1, 7, 4, 0, -1, 6, 12, 14]$, $k = 4 \rightarrow ans = [7, 7, 7, 7, 6, 12, 14]$

### M-I: Brute Force

* **Intuition:** For every window starting at `i` (`0` to `n - k`), scan all `k` elements to find the maximum.
* **Core Logic (Java):**
  ```java
  for (int i = 0; i <= n - k; i++) {
      int max_e = a[i];
      for (int j = i + 1; j <= i + k - 1; j++) {
          max_e = Math.max(max_e, a[j]);
      }
      ans.add(max_e);
  }
  ```
* **Complexity:** $TC = O(nk)$

### M-II: Efficient (Monotonic Deque)

* **Intuition (How to Remember):** **"Keep the Deque strictly decreasing (store indices)."**
  1. **Kick out smaller elements from the back:** If a new element `a[i]` is $\ge$ elements at the back of the deque, those older smaller elements can *never* be the max anymore—`pollLast()`.
  2. **Add current index `i` to the back.**
  3. **Kick out expired element from the front:** If `dq.peekFirst() == i - k`, it has slid out of the window—`pollFirst()`.
  4. **Record answer:** Once `i >= k - 1`, the front of the deque (`a[dq.peekFirst()]`) is always the current window's maximum!

### Core Logic (Java)

```java
Deque<Integer> dq = new LinkedList<>();
ArrayList<Integer> ans = new ArrayList<>();

for (int i = 0; i < n; i++) {
    while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
        dq.pollLast();
    }
    dq.addLast(i);

    if (dq.peekFirst() == i - k) {
        dq.pollFirst();
    }
    if (i >= k - 1) {
        ans.add(a[dq.peekFirst()]);
    }
}
return ans;
```

* **Complexity:** $TC = O(2n) = O(n)$, $AS = O(k)$

---

## 4. Hashing Fundamentals

**Hashing** is a technique to convert a variable-sized input into a fixed-sized output by passing it through a **hash function**.

```text
[ Variable-sized Input ] ---> ( Hash Function ) ---> [ Fixed-sized Output ]
```

* **Key Property:** Hashing is **non-reversible** (one-way).
* **Applications:** Storing passwords, Security, Database Indexing, Hash Maps / Hash Tables.

### A. Direct Address Table (DAT)

Uses the input value **directly as an array index** (`c[x]++`).
* **Operations:** `insert()`, `search()`, `delete()` all take $O(1)$ time.
* **Limitations:**
  1. **Memory wastage** (e.g., storing `[1, 100, 1000, 10000]` needs an array of size `10001`).
  2. **Cannot handle very large values** (e.g., $10^{12}, 10^{18} \rightarrow$ Segmentation/Memory error).
  3. **Cannot handle negative integers.**
  4. **Cannot handle string inputs.**

### B. Hash Map / Hash Table

Solves DAT's limitations by passing keys through a hash function $h(k)$ to map them into small valid indices $[0, m-1]$.
* **Operations:** `insert()`, `search()`, `delete()` take **$O(1)$ on average**.
* **Dry Run ($h(k) = k \bmod 10$):**
  * Input: `13, 92, 77, 13, 46, 28, 53, 92, 77`
  * `h(13) = 3`, `h(53) = 3` $\rightarrow$ **Collision!**

```text
Bucket | Key-Value Pairs (Chaining)
-------+----------------------------
  2    | (92, 2)
  3    | (13, 2) -> (53, 1)   <-- Collision handled via Chaining
  4    | (54, 1) -> (94, 1)
  6    | (46, 1)
  7    | (77, 2)
  8    | (28, 1)
```

### C. Collisions & Handling Techniques

* **Collision:** When two or more distinct inputs produce the same hash output.
* **Handling Techniques:**
  1. **Chaining** (linked list / bucket at each index)
  2. **Open Addressing:**
     * Linear Probing
     * Quadratic Probing
     * Double Hashing

### D. String Hashing Example (Weighted Sum)

* **Formula:** $h(s) = \left(\sum_{i=0}^{n-1} (s[i] - \text{'a'} + 1) \times (i + 1)\right) \bmod 17$
* **Dry Run (`s = "dbdac"`):**
  * $\text{'d'}(4) \times 1 + \text{'b'}(2) \times 2 + \text{'d'}(4) \times 3 + \text{'a'}(1) \times 4 + \text{'c'}(3) \times 5$
  * $= (4 + 4 + 12 + 4 + 15) \bmod 17 = 39 \bmod 17 = \underline{5}$

### E. Desired Characteristics of a Good Hash Function

1. **Deterministic:** Same input must always produce the same output.
2. **Minimal Collisions:** Distribute keys as uniformly as possible.
3. **Fast:** $O(1)$ for numbers, $O(\text{len})$ for strings.
4. **Bounded Output:** Must stay within $[0, m-1]$ for a table of size $m$.

### F. Frequency Counter Core Logic (Java `HashMap`)

```java
HashMap<String, Integer> mp = new HashMap<>();
for (int i = 0; i < n; i++) {
    String s = sc.next();
    mp.put(s, mp.getOrDefault(s, 0) + 1);
}
```
