# 🔗➕ 10. Linked Lists - 3 & Maths - 1 (Complete PDF Notes + Simple Explanations)

A detailed, revision-ready guide built directly from **`10_linked_lists_3_maths_1.pdf`**. Every topic contains:
1. **📄 Exact PDF Data, Dry Runs & Code** (exact numbers, formulas, dry runs, and code from your notes).
2. **🧠 Simple Explanation** (plain, super-easy language so you can recall the core idea instantly).

---

## 📋 Quick Reference Cheat Sheet

| # | Topic | Optimal Approach | Time Complexity | Auxiliary Space |
|---|---|---|---|---|
| 1 | **Add Two Number LLs** | Strip zeros $\rightarrow$ Reverse $\rightarrow$ Add in-place in longer LL $\rightarrow$ Reverse | $O(n + m)$ | $O(1)$ |
| 2 | **Reverse a Doubly LL** | Swap `curr.prev` and `curr.next` for every node | $O(n)$ | $O(1)$ |
| 3 | **Check Prime Number** | Check divisors from $2$ to $\sqrt{n}$ (`i * i <= n`) | $O(\sqrt{n})$ | $O(1)$ |
| 4 | **Sieve of Eratosthenes** | Mark multiples of primes starting from $i^2$ | $O(n \log \log n)$ | $O(n)$ |
| 5 | **GCD (Euclid's Algo)** | `gcd(a, b) = gcd(b, a % b)` until `b == 0` | $O(\log_2(\min(a, b)))$ | $O(1)$ |
| 6 | **GCD of an Array** | Pairwise `ans = gcd(ans, arr[i])` | $O(n \log(\max(arr)))$ | $O(1)$ |
| 7 | **LCM of Two Numbers** | $\text{lcm}(a, b) = \frac{a \times b}{\text{gcd}(a, b)}$ | $O(\log_2(\min(a, b)))$ | $O(1)$ |
| 8 | **LCM of an Array** | Pairwise `ans = lcm(ans, a[i])` *(NOT $\frac{a \times b \times c}{\text{gcd}}$!)* | $O(n \log(\text{val}))$ | $O(1)$ |

---

## 1. Add Two Number Linked Lists

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:**
  * `h1`: `9 -> 9 -> 2 -> 7` ($9927$)
  * `h2`: `7 -> 4 -> 3` ($743$)
  * **Answer:** `1 -> 0 -> 6 -> 7 -> 0` ($10670$)
* **Method 1 (Convert to `int`):** Convert `h1` to $n_1 = 9927$, `h2` to $n_2 = 743$, add $n_1 + n_2 = 10670$, convert back to LL.
  * ❌ **Fails** if the number has too many digits (e.g., $10^5$ digits causes integer overflow).
* **Method 2 (Optimal — Store Answer in Longer LL):**
  * If we store the answer in a separate linked list, auxiliary space will not be constant ($O(n)$).
  * Instead, **store the answer in the longer linked list itself** $\rightarrow$ $AS = O(1)$!
  * **Steps:**
    1. Remove leading zeros from both lists (`removeZeros`).
    2. If both become `null`, return `new Node(0)`.
    3. Reverse both lists (`head1` and `head2`).
    4. Find lengths `n1` and `n2`. Pass the longer list first to `sumLL(longer, shorter)`.
    5. Add digit-by-digit: `sum = c1.data + c2.data + carry`, `c1.data = sum % 10`, `carry = sum / 10`.
    6. If `carry != 0 && c1.next == null`, attach `c1.next = new Node(carry)`.
    7. Reverse the result list and return it.
* **Complexity:** `TC = O(n + m)`, `AS = O(1)`

#### 💻 Exact Java Code from PDF
```java
class Solution {
    Node reverse(Node head) {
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

    Node removeZeros(Node head) {
        while (head != null && head.data == 0) {
            head = head.next;
        }
        return head;
    }

    int findLen(Node head) {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        return count;
    }

    Node sumLL(Node h1, Node h2) {
        int carry = 0;
        Node c1 = h1;
        Node c2 = h2;
        int sum;
        while (c1 != null) {
            if (c2 != null) {
                sum = c1.data + c2.data + carry;
            } else {
                sum = c1.data + carry;
            }
            c1.data = (sum % 10);
            carry = (sum / 10);

            if (carry != 0 && c1.next == null) {
                c1.next = new Node(carry);
                carry = 0;
            }
            c1 = c1.next;
            if (c2 != null) {
                c2 = c2.next;
            }
        }
        return h1;
    }

    public Node addTwoLists(Node head1, Node head2) {
        head1 = removeZeros(head1);
        head2 = removeZeros(head2);
        Node ans = null;
        if (head1 == null && head2 == null) {
            ans = new Node(0);
            return ans;
        }
        head1 = reverse(head1);
        head2 = reverse(head2);
        int n1 = findLen(head1);
        int n2 = findLen(head2);
        if (n1 >= n2) {
            ans = sumLL(head1, head2);
        } else {
            ans = sumLL(head2, head1);
        }
        ans = reverse(ans);
        return ans;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Think about how you add `9927 + 743` on paper: you always start from the **rightmost digit** (ones place: `7 + 3 = 10`).
* Since a Singly Linked List only moves left-to-right, we **reverse both lists** so the ones place is at the front!
* To save memory (`AS = O(1)`), we overwrite the digits directly inside the **longer** list instead of building a brand-new list.
* If there's still a `carry` left at the very last node (like `999 + 1 = 1000`), we create just 1 extra node for it, then **reverse the final list** back to normal order.

---

## 2. Basics of Doubly Linked List (DLL) & Reverse a DLL

### 📄 Exact PDF Notes & Dry Run
* **DLL Node Structure:** Has `data`, `next`, and `prev`.
* **Example from PDF:** `h -> 3 <-> 2 <-> 5 <-> 7 <-> 8 -> null`
  * Normally for node `2`: `next of 2 -> 5`, `prev of 2 -> 3`.
  * In a **reversed DLL**: `next of 2 -> 3`, `prev of 2 -> 5`.
* **Core Idea:** For every node, swap `curr.prev` and `curr.next`.
* **Complexity:** `TC = O(n)`, `AS = O(1)`

#### 💻 Exact Java Code from PDF
```java
/* Structure of Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;
    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
} */

class Solution {
    public Node reverse(Node head) {
        Node temp = null;
        Node curr = head;
        if (head == null || head.next == null)
            return head;

        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev; // Move to the next node (which is now in curr.prev)
        }
        head = temp.prev;
        return head;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Every node in a Doubly Linked List has two hands: a left hand (`prev`) and a right hand (`next`).
* To reverse the whole list, just walk down the line and tell every node to **swap its left and right hands**.
* **Watch out for 2 tiny tricks:**
  1. Because you just swapped `prev` and `next`, to move forward to the next node you must write **`curr = curr.prev`** (not `curr.next`).
  2. When the loop finishes, `temp` is sitting on the second-to-last node, so the new `head` is **`temp.prev`**.

---

## 3. Mathematics: Prime Number

### 📄 Exact PDF Notes & Dry Run
* **Definition:** A number greater than $1$ which is only divisible by $1$ and itself.
  * Examples: `2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37...`
  * Non-prime example: `10` (divisors: `1, 2, 5, 10`).
* **Method 1 (Brute Force):** Loop `i = 2` to `n - 1`, check `(n % i) == 0`. `TC = O(n)`.
* **Method 2 (Optimal — $\sqrt{n}$ Property):**
  * Divisors always occur in pairs: $n = a \times b$, where $a \le \sqrt{n}$ and $b \ge \sqrt{n}$.
  * **Example (`n = 100`):** `1 x 100`, `2 x 50`, `4 x 25`, `5 x 20`, `10 x 10`.
  * If $n$ has no divisor $\le \sqrt{n}$, it cannot have any divisor $> \sqrt{n}$ either.
  * For $n = 10^{12}$, $\sqrt{n} = 10^6$ operations (runs in milliseconds!).
* **Complexity:** `TC = O(\sqrt{n})`, `AS = O(1)`

#### 💻 Exact Java Code from PDF
```java
class Solution {
    static boolean isPrime(int n) {
        if (n == 1)
            return false;
        for (int i = 2; i * i <= n; i++) {
            if ((n % i) == 0)
                return false;
        }
        return true;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Factors of a number always come in **partners** (one small, one big). For `100`, `2` is partnered with `50`, `4` with `25`, and `10` with `10` ($\sqrt{100}$).
* You never need to check past $\sqrt{n}$ (`i * i <= n`) because if a big partner existed, you would have already found its small partner before reaching $\sqrt{n}$!

---

## 4. Sieve of Eratosthenes

### 📄 Exact PDF Notes & Dry Run
* **Purpose:** Helps find **all prime numbers in $[1, n]$** in $O(n \log \log n)$ time. Great when you need to check primality again and again (e.g., `prime(100)`, `prime(19)`, `prime(22)`).
* **Steps:**
  1. Create `boolean prime[n + 1]`, mark all `true`.
  2. Mark `prime[0] = prime[1] = false`.
  3. Traverse `i` from `2` to $\sqrt{n}$ (`i * i <= n`). For every prime `i`, mark all its multiples in the range **`(i * i, n)`** as `false`.
* **PDF Example (`n = 38`):**
  * Check `i` in $[2, \sqrt{38}]$ (i.e., `2, 3, 5`).
  * Why start at `i * i`? For `i = 3`, `2 * 3 = 6` was *already* crossed out by `2`, so we start at `3 * 3 = 9`.
* **Complexity:** `TC = O(n \log \log n)`, `AS = O(n)`

#### 💻 Exact Java Code from PDF
```java
class Solution {
    public ArrayList<Integer> sieve(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        boolean prime[] = new boolean[n + 1];
        int i, j;

        for (i = 0; i <= n; i++) {
            prime[i] = true;
        }
        prime[0] = prime[1] = false;

        for (i = 2; i * i <= n; i++) {
            if (prime[i] == true) {
                for (j = i * i; j <= n; j += i) {
                    prime[j] = false;
                }
            }
        }

        for (i = 2; i <= n; i++) {
            if (prime[i] == true) {
                ans.add(i);
            }
        }
        return ans;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Instead of checking every number one-by-one, assume **everyone is prime** (`true`) and then **cross out multiples**:
1. Start at `2` (prime) $\rightarrow$ cross out `4, 6, 8, 10...`
2. Next uncrossed number is `3` (prime) $\rightarrow$ cross out `9, 12, 15...` (starting at $3^2 = 9$).
3. Next uncrossed number is `5` (prime) $\rightarrow$ cross out `25, 30, 35...` (starting at $5^2 = 25$).
Whatever is still marked `true` at the end is a prime number!

---

## 5. GCD (Greatest Common Divisor) & Euclid's Algorithm

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:**
  * Divisors of `100`: `{1, 2, 4, 5, 10, 20, 25, 50, 100}`
  * Divisors of `24`: `{1, 2, 3, 4, 6, 8, 12, 24}`
  * Common = `{1, 2, 4}` $\implies$ `gcd(100, 24) = 4`.
* **Method 1 (Brute Force):** Since $\text{gcd}(a, b) \le \min(a, b)$, loop `i` from `min(a, b)` down to `1`. The first `i` that divides both `a` and `b` is the GCD. `TC = O(\min(a, b))`.
* **Method 2 (Euclid's GCD Algorithm — Optimal):**
  * **Formula:** $\text{gcd}(a, b) = \text{gcd}(b, a \bmod b)$. Repeat until $b = 0$; then $a$ is the GCD.
  * **PDF Dry Runs:**
    * `gcd(100, 24)` $\rightarrow$ `gcd(24, 4)` $\rightarrow$ `gcd(4, 0)` $\implies$ **`4`**
    * `gcd(992, 236)` $\rightarrow$ `gcd(236, 48)` $\rightarrow$ `gcd(48, 44)` $\rightarrow$ `gcd(44, 4)` $\rightarrow$ `gcd(4, 0)` $\implies$ **`4`**
    * `gcd(1074, 98)` $\rightarrow$ `gcd(98, 94)` $\rightarrow$ `gcd(94, 4)` $\rightarrow$ `gcd(4, 2)` $\rightarrow$ `gcd(2, 0)` $\implies$ **`2`**
    * Works even if $a < b$: `gcd(20, 24)` $\rightarrow$ `gcd(24, 20)` $\rightarrow$ `gcd(20, 4)` $\rightarrow$ `gcd(4, 0)` $\implies$ **`4`**
* **Complexity:** `TC = O(\log_2(\min(a, b)))`, `AS = O(1)` *(Even for $10^{18}$, it takes only $\approx 60\text{–}72$ steps!)*

#### 💻 Exact Code from PDF
```java
class Solution {
    public int gcd(int a, int b) {
        int c;
        while (b != 0) {
            c = a;
            a = b;
            b = (c % b);
        }
        return a;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Euclid's trick says: **the GCD of two numbers doesn't change if you replace the bigger number with the remainder of dividing them (`a % b`)**.
* You keep shrinking the numbers (`a = b`, `b = a % b`) until `b` hits `0`. The moment `b` becomes `0`, `a` is your answer!

---

## 6. GCD of an Array

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:** `arr = [24, 32, 80, 12]`
  * `gcd(24, 32) = 8` $\rightarrow$ `gcd(8, 80) = 8` $\rightarrow$ `gcd(8, 12) = 4`.
* **Complexity:** `TC = O(n \log(\text{max element}))`, `AS = O(1)`

#### 💻 Exact Java Code from PDF
```java
class Solution {
    int gcdFun(int a, int b) {
        int c;
        while (b != 0) {
            c = a;
            a = b;
            b = (c % b);
        }
        return a;
    }

    public int gcd(int arr[]) {
        int n = arr.length, i;
        int ans = arr[0];
        for (i = 1; i < n; i++) {
            ans = gcdFun(ans, arr[i]);
        }
        return ans;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Just like adding an array (`sum = sum + arr[i]`), you take `ans = arr[0]` and fold each next element into it using `ans = gcd(ans, arr[i])`.

---

## 7. LCM (Lowest Common Multiple)

### 📄 Exact PDF Notes & Dry Run
* **Definition:** Smallest number that is a multiple of both `a` and `b`.
* **Example from PDF (`lcm(8, 14)`):**
  * Multiples of `8`: `8, 16, 24, 32, 40, 48, 56, 64, 72...`
  * Multiples of `14`: `14, 28, 42, 56, 70, 84...`
  * `lcm(8, 14) = 56`.
* **Range:** $\max(a, b) \le \text{lcm}(a, b) \le a \times b$.
* **Method 1 (Brute Force):** Swap so $a \ge b$. Loop through multiples of $a$ (`i = a; i <= a * b; i += a`). The first `i` divisible by `b` is the LCM. `TC = O(\min(a, b))`.
* **Method 2 (Optimal — Using GCD):**
  * **Prime Factorization Proof from PDF:**
    * Let $a = p_1^2 p_2^3 p_3^1$ and $b = p_1^1 p_2^4 p_4^2$.
    * $\text{gcd}(a, b) = p_1^1 p_2^3$ (min powers).
    * $\text{lcm}(a, b) = p_1^2 p_2^4 p_3^1 p_4^2$ (max powers).
    * Therefore:
      $$\text{lcm}(a, b) = \frac{a \times b}{\text{gcd}(a, b)}$$
* **Complexity:** `TC = O(\log_2(\min(a, b)))`, `AS = O(1)`

#### 💻 Exact Java Code from PDF (Optimal)
```java
class Solution {
    int findGcd(int a, int b) {
        int c;
        while (b != 0) {
            c = a;
            a = b;
            b = (c % b);
        }
        return a;
    }

    public int lcm(int a, int b) {
        int gcd = findGcd(a, b);
        int ans = (a * b) / gcd;
        return ans;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Never search for multiples manually when you already know Euclid's GCD!
* Just multiply `a * b` and divide by `gcd(a, b)`. *(Pro tip for large numbers: write `(a / gcd) * b` to avoid integer overflow!)*

---

## 8. LCM of an Array

### 📄 Exact PDF Notes & Dry Run
* **⚠️ Critical Note from PDF (Page 10):**
  * $\text{lcm}(a, b) = \frac{a \times b}{\text{gcd}(a, b)}$ is **ONLY true for 2 elements**.
  * ❌ $\text{lcm}(a, b, c) \neq \frac{a \times b \times c}{\text{gcd}(a, b, c)}$
  * Always compute LCM **pairwise** across the array!
* **Complexity:** `TC = O(n \log(\text{element}))`, `AS = O(1)`

#### 💻 Exact Java Code from PDF
```java
class Solution {
    int gcd(int a, int b) {
        int c;
        while (b != 0) {
            c = a;
            a = b;
            b = (c % b);
        }
        return a;
    }

    int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public int lcmOfArray(int[] a) {
        int n = a.length;
        int i, ans;
        ans = a[0];
        for (i = 1; i < n; i++) {
            ans = lcm(ans, a[i]);
        }
        return ans;
    }
}
```

### 🧠 Simple Explanation (Easy to Understand)
Just like GCD of an array, start with `ans = a[0]` and update `ans = lcm(ans, a[i])` one element at a time. Never try to multiply the whole array together and divide by the array's GCD—that formula only works for 2 numbers at a time!
