# 5. Stack - 2 & Queues - 1

A structured study guide covering Parenthesis Checker, Stock Span, Queue fundamentals, implementing a Stack using a Queue, and Deque (Double-Ended Queue) with visual diagrams, dry runs, Java core logic, and quick intuition tips.

---

## 1. Parenthesis Checker (Balanced Brackets)

Given a string containing `(`, `)`, `[`, `]`, `{`, `}`, determine if the brackets are balanced.

* **Intuition (How to Remember):** **"Last Opened, First Closed" (LIFO).** Push every opening bracket onto the stack. Whenever you see a closing bracket, it *must* match the most recent opening bracket sitting at `st.peek()`. If the stack is empty when you see a closing bracket, or they don't match, it's unbalanced. At the very end, the stack must be completely empty.

### Valid vs. Invalid Examples
* **Valid (`true`):** `(2+3) * [4+5] / {2-1}`, `({[]})`
* **Invalid (`false`):** `([)]` *(wrong order)*, `((3)` *(unclosed)*, `)(` *(closing before opening)*

### Core Logic (Java)
```java
Stack<Character> st = new Stack<>();
for (int i = 0; i < s.length(); i++) {
    char c = s.charAt(i);
    if (c == '(' || c == '[' || c == '{') {
        st.push(c);
    } else {
        if (st.isEmpty()) return false;
        char top = st.peek();
        if ((top == '(' && c == ')') || (top == '[' && c == ']') || (top == '{' && c == '}')) {
            st.pop();
        } else {
            return false;
        }
    }
}
return st.isEmpty();
```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 2. Stock Span Problem

Given an array of daily stock prices, find the **span** of the stock's price for every day `i`—defined as the maximum number of consecutive days (up to and including day `i`) where the price was $\le a[i]$.

* **Example 1:** $a = [10, 4, 5, 90, 120, 80] \rightarrow ans = [1, 1, 2, 4, 5, 1]$
* **Example 2:** $a = [42, \underline{53}, 49, 18, 32, 25, \boxed{50}]$
  * For `50` (index `6`), the **Previous Greater Element** is `53` (index `1`).
  * Span $= 6 - 1 = \underline{5}$ days (`49, 18, 32, 25, 50`).

### M-I: Brute Force
* **Intuition:** For each day `i`, walk backwards (`j = i` down to `0`) counting days while `a[j] <= a[i]`, and `break` as soon as you hit a strictly greater price.
* **Core Logic (Java):**
  ```java
  for (int i = 0; i < n; i++) {
      int c = 0;
      for (int j = i; j >= 0; j--) {
          if (a[j] <= a[i]) c++;
          else break;
      }
      ans[i] = c;
  }
  ```
* **Complexity:** $TC = O(n^2)$

### M-II: Efficient (Monotonic Stack — Previous Greater Element Index)
* **Intuition (How to Remember):** **"Distance to the Previous Greater Element."** Store **indices** in the stack instead of values. Pop everything $\le a[i]$ (note: `<=`, not just `<`, so equal prices are included in the span!). The index left on top is `pgei[i]`.
  * **Formula:** `span[i] = i - pgei[i]`
  * *(If the stack is empty, `pgei[i] = -1`, which automatically gives `i - (-1) = i + 1`!)*

### Dry Runs
* **Dry Run 1:** $a = [9, 1, 5, 2, 7, 13]$
  * `pgei`: $[-1, 0, 0, 2, 0, -1]$
  * `ans`: $[1, 1, 2, 1, 4, 6]$
* **Dry Run 2 (Equal Prices Edge Case):** $a = [80, 50, 20, \boxed{50}]$
  * At index `3` (`50`): pop `20` and pop `50` (because `50 <= 50`). Stack top is index `0` (`80`).
  * Span $= 3 - 0 = 3$.

### Core Logic (Java)
```java
Stack<Integer> st = new Stack<>();
int[] pgei = new int[n];
for (int i = 0; i < n; i++) {
    while (!st.isEmpty() && a[st.peek()] <= a[i]) {
        st.pop();
    }
    pgei[i] = st.isEmpty() ? -1 : st.peek();
    st.push(i);
}
for (int i = 0; i < n; i++) {
    ans.add(i - pgei[i]);
}
```
* **Complexity:** $TC = O(n)$, $AS = O(n)$

---

## 3. Queue Data Structure

A **Queue** is a linear data structure open from **two ends**, following the **FIFO (First In, First Out)** principle (like a real-life line).

* **Types of Queues:** Normal Queue (FIFO), Deque (Double-Ended Queue), Priority Queue (Min / Max).

### Visualization
```text
  dequeue() (remove)                  enqueue(x) (add)
       ^                                     |
       |                                     v
     +----+----+----+----+----+----+
     | 10 | 20 | 30 | 40 | .. | .. |
     +----+----+----+----+----+----+
     Head                            Tail
    (Front)                         (Back)
```

### Operations Comparison ($TC = O(1)$ for all)
| Operation | Java (`Queue<T>` / `LinkedList`) | C++ (`std::queue`) | Python (`queue.Queue`) |
| :--- | :--- | :--- | :--- |
| Insert at tail | `q.add(x)` / `q.offer(x)` | `q.push(x)` | `q.put(x)` |
| Remove from head | `q.poll()` / `q.remove()` | `q.pop()` | `q.get()` |
| View front | `q.peek()` | `q.front()` | `q.queue[0]` |
| Get size | `q.size()` | `q.size()` | `q.qsize()` |
| Check empty | `q.isEmpty()` | `q.empty()` | `q.empty()` |

---

## 4. Implement Stack using Queue

Simulate Stack behavior (`push`, `pop`, `top`, `size` — LIFO) using only a single Queue (FIFO).

* **Intuition (How to Remember):** **"Push to back, then rotate everyone else behind it."** Since a Queue only lets you remove from the front, whenever you `push(x)` to the back of the queue, immediately move all `size - 1` previous elements from the front to the back. Now `x` sits right at the front, ready for $O(1)$ `pop()` and `top()`!

### Dry Run (Costly `push`: $O(n)$, Fast `pop` & `top`: $O(1)$)
```text
push(10) --> [10]
push(20) --> add 20: [10, 20]     --> rotate 1: [20, 10]
push(30) --> add 30: [20, 10, 30] --> rotate 2: [30, 20, 10]
pop()    --> removes 30 from front              [20, 10]
push(40) --> add 40: [20, 10, 40] --> rotate 2: [40, 20, 10]
```

### Core Logic (Java)
```java
Queue<Integer> q = new LinkedList<>();

void push(int x) {          // TC = O(n)
    q.add(x);
    int n = q.size() - 1;
    for (int i = 0; i < n; i++) {
        q.add(q.poll());
    }
}

void pop() {                // TC = O(1)
    if (!q.isEmpty()) q.poll();
}

int top() {                 // TC = O(1)
    return q.isEmpty() ? -1 : q.peek();
}

int size() {                // TC = O(1)
    return q.size();
}
```

---

## 5. Deque (Double-Ended Queue)

A **Deque** allows insertion and deletion from **both** the front (head) and the back (tail) in $O(1)$ time.

### Visualization
```text
  addFirst(x)  pollFirst()              addLast(x)  pollLast()
       |            ^                        |           ^
       v            |                        v           |
     +----+----+----+----+
     | 40 | 10 | 20 | 50 |
     +----+----+----+----+
     Head             Tail
    (Front)          (Back)
```

### Dry Run
* `addLast(10)` $\rightarrow$ `[10]`
* `addLast(20)` $\rightarrow$ `[10, 20]`
* `addFirst(40)` $\rightarrow$ `[40, 10, 20]`
* `addLast(50)` $\rightarrow$ `[40, 10, 20, 50]`
* `peekFirst()` $\rightarrow 40$, `peekLast()` $\rightarrow 50$, `size()` $\rightarrow 4$
* `pollFirst()` removes `40` $\rightarrow$ `[10, 20, 50]`
* `pollLast()` removes `50` $\rightarrow$ `[10, 20]`

### Operations Comparison ($TC = O(1)$ for all)
| Operation | Java (`Deque<T>` / `LinkedList`) | C++ (`std::deque`) | Python (`collections.deque`) |
| :--- | :--- | :--- | :--- |
| Insert front | `dq.addFirst(x)` | `dq.push_front(x)` | `dq.appendleft(x)` |
| Insert back | `dq.addLast(x)` | `dq.push_back(x)` | `dq.append(x)` |
| Remove front | `dq.pollFirst()` | `dq.pop_front()` | `dq.popleft()` |
| Remove back | `dq.pollLast()` | `dq.pop_back()` | `dq.pop()` |
| View front | `dq.peekFirst()` | `dq.front()` | `dq[0]` |
| View back | `dq.peekLast()` | `dq.back()` | `dq[-1]` |
| Size / Empty | `dq.size()` / `dq.isEmpty()` | `dq.size()` / `dq.empty()` | `len(dq)` / `len(dq) == 0` |
