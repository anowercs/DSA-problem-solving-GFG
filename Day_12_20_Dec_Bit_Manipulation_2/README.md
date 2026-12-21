# 12. Bit Manipulation - 2 & Maths - 2 (Complete PDF Notes + Deep Explanations)

A complete, nothing-missed revision guide built directly from **`class_12_bit_manipulation_2_maths_2.pdf`** (Pages 1–17). Every topic contains:
1. **📄 Exact PDF Data, Dry Runs & Code** (every example, number, dry run, formula, and code from the PDF).
2. **🧠 Detailed, Easy-to-Remember Explanation** (the *why* behind every trick so you never forget it).

---

## 📋 Quick Reference Cheat Sheet

| # | Topic | Optimal Formula / Approach | Time Complexity |
|---|---|---|---|
| 1 | **Set K-th Bit** | `n \| (1 << k)` | $O(1)$ |
| 2 | **Toggle K-th Bit** | `n ^ (1 << k)` | $O(1)$ |
| 3 | **Unset K-th Bit** | `n & (~(1 << k))` | $O(1)$ |
| 4 | **Smallest Set Bit Value** | `n & (-n)` | $O(1)$ |
| 5 | **Power of 2** | `(n & (n - 1)) == 0 && n > 0` | $O(1)$ |
| 6 | **First Set Bit Position (1-based)** | `(log(n & (-n)) / log(2)) + 1` | $O(1)$ |
| 7 | **Find Unique Number** | XOR all elements (`ans ^= arr[i]`) | $O(n)$, $AS = O(1)$ |
| 8 | **Toggle Bits in Range `[l, r]`** | `n ^ ((1 << r) - (1 << (l - 1)))` | $O(1)$ |
| 9 | **Modular Addition** | `((a % m) + (b % m)) % m` | $O(1)$ |
| 10 | **Modular Multiplication** | `((a % m) * (b % m)) % m` *(use `long`!)* | $O(1)$ |
| 11 | **Modular Subtraction** | `(((a % m) - (b % m)) % m + m) % m` | $O(1)$ |
| 12 | **Modular Exponentiation** | Binary Exponentiation (`x^n % M`) | $O(\log_2 n)$ |
| 13 | **Modular Division** | `((a % m) * (b^(m-2) % m)) % m` *(if `m` is prime)* | $O(\log_2 m)$ |

---

## 1. Set, Toggle & Unset K-th Bit (Pages 1–2)

### 📄 Exact PDF Notes & Dry Runs (0-indexed from right, `n = 22` $\rightarrow$ `010110`)

#### A. Set K-th Bit (`ans = n | (1 << k)`)
* `n = 22` (`010110`), `k = 2` $\rightarrow$ `010110 | 000100 = 010110` $\rightarrow$ **`22`**
* `n = 22` (`010110`), `k = 3` $\rightarrow$ `010110 | 001000 = 011110` $\rightarrow$ **`30`**
* **Complexity:** `TC = O(1)`

#### B. Toggle K-th Bit (`ans = n ^ (1 << k)`)
* **Rule:** XOR with `1` toggles the bit; XOR with `0` keeps it the same.
* `n = 22` (`010110`), `k = 2` $\rightarrow$ `010110 ^ 000100 = 010010` $\rightarrow$ **`18`**
* `n = 22` (`010110`), `k = 3` $\rightarrow$ `010110 ^ 001000 = 011110` $\rightarrow$ **`30`**
* **Complexity:** `TC = O(1)`

#### C. Unset K-th Bit (`ans = n & (~(1 << k))`)
* **Rule:** Take 1's complement of `2^k` (so only the k-th bit is `0` and all others are `1`), then `AND` with `n`.
* `n = 22` (`010110`), `k = 2` $\rightarrow$ `010110 & 111011 = 010010` $\rightarrow$ **`18`**
* `n = 22` (`010110`), `k = 3` $\rightarrow$ `010110 & 110111 = 010110` $\rightarrow$ **`22`**
* **Complexity:** `TC = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
Think of `(1 << k)` as a laser pointed strictly at bit `k`:
* **Set (turn ON):** Use **`|`** (OR) — `1` forces bit `k` ON, `0`s leave everything else untouched.
* **Toggle (flip):** Use **`^`** (XOR) — `1` flips bit `k`, `0`s leave everything else untouched.
* **Unset (turn OFF):** Flip the laser first with **`~`** (so bit `k` is `0` and everything else is `1`), then use **`&`** (AND) — `0` forces bit `k` OFF, `1`s preserve everything else.

---

## 2. Smallest Set Bit Value & First Set Bit Position (Pages 2–4)

### 📄 Exact PDF Notes & Dry Runs

#### A. Smallest Set Bit Value (`ans = n & (-n)`)
* **Examples from PDF:**
  * `n = 22` (`010110`) $\rightarrow$ `ans = 2` (`000010`)
  * `n = 16` (`010000`) $\rightarrow$ `ans = 16` (`010000`)
* **Dry Run (`n = 0101100`):**
  * `n`  = `0101100`
  * `-n` = `1010100` *(2's complement: keep rightmost `1` & trailing `0`s, flip everything to the left)*
  * `n & (-n)` = `0000100`
* **Complexity:** `TC = O(1)`

#### B. First Set Bit Position (1-indexed from right)
* **Example from PDF:** `n = 40` (`0101000`)
  * `val = n & (-n)` = `0001000` = `8` ($2^3$).
  * `pos = log2(8) + 1 = log2(2^3) + 1 = 3 + 1 = 4`.
  * *(PDF Base-10 Analogy: For $10^5 = 100000$, position of `1` from right is $\log_{10}(10^5) + 1 = 6$.)*
* **Change of Base Formula:** $\log_2(v) = \frac{\log(v)}{\log(2)}$.

#### 💻 Exact C++ Code from PDF
```cpp
class Solution {
public:
    int getFirstSetBit(int n) {
        if (n == 0)
            return 0;
        int v = (n & (-n));
        int ans = (log(v) / log(2)) + 1;
        return ans;
    }
};
```
* **Complexity:** `TC = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
Remember the **2's complement shortcut** from Class 11: `-n` keeps the rightmost `1` and its trailing `0`s identical, and flips every single bit to the left.
* When you do **`n & (-n)`**, the flipped left side cancels out to `0`, leaving **only the rightmost `1`**!
* Because that result `v` is a pure power of 2 ($2^k$), taking $\log_2(v) + 1$ immediately tells you its 1-based position!

---

## 3. Power of 2 (Page 3)

### 📄 Exact PDF Notes & Dry Run
* **Observation:** Every power of 2 has **exactly 1 set bit**:
  * `1` ($2^0$) = `01`, `2` = `010`, `4` = `0100`, `8` = `01000`, `16` = `010000`, `32` = `0100000`.
  * `n = 6` $\rightarrow$ `false`.
* **Edge Case:** `n = 0` $\rightarrow$ `0 & (-1) == 0`, so we **must** also check `n > 0`!
* **Dry Run (`n = 8`):** `01000 & 00111 = 00000` $\rightarrow$ `true`.
* **Formula:**
  ```java
  if ((n & (n - 1)) == 0 && n > 0)
      return true;
  else
      return false;
  ```
* **Complexity:** `TC = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
Remember **Brian Kernighan's trick**: `n & (n - 1)` erases the rightmost set bit. If `n` is a power of 2, it only has **one** set bit—so erasing it leaves **`0`**! Just don't forget `n > 0` so `0` doesn't sneak through as a false positive.

---

## 4. Find the Unique Number (Pages 4–5)

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:** `a = [3, 9, 26, 54, 26, 54, 3]` $\rightarrow$ Output: **`9`** (every other element appears twice).
* **Method 1 (Brute Force):** 2 nested loops counting occurrences `c == 1` $\rightarrow$ `TC = O(n^2)`.
* **Method 2 (Hashing):** Store frequency of each element in a HashMap $\rightarrow$ `TC = O(n)`, `AS = O(n)`.
* **Method 3 (XOR — Optimal):**
  * **Key XOR Properties:**
    1. `a ^ 0 = a`
    2. `a ^ a = 0`
    3. Order doesn't matter (Commutative & Associative): `a ^ b ^ c = a ^ c ^ b = ...`
  * **Dry Run:** `3 ^ 9 ^ 26 ^ 54 ^ 26 ^ 54 ^ 3 = (3^3) ^ (26^26) ^ (54^54) ^ 9 = 0 ^ 0 ^ 0 ^ 9 = 9`.

#### 💻 Exact Java Code from PDF
```java
class Solution {
    public int findUnique(int[] arr) {
        int n = arr.length, i, ans = 0;
        for (i = 0; i < n; i++) {
            ans = ans ^ arr[i];
        }
        return ans;
    }
}
```
* **Complexity:** `TC = O(n)`, `AS = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
XOR is a **duplicate-destroyer**. Any number XORed with itself vanishes into `0`, and `0` XORed with the single survivor leaves the survivor untouched.

---

## 5. Toggle Bits in a Given Range `[l, r]` (Pages 6–7)

### 📄 Exact PDF Notes & Dry Run
* **Examples from PDF (1-indexed from right):**
  * `n = 50` (`0110010`), `l = 2, r = 5` $\rightarrow$ `0101100` = $2^5 + 2^3 + 2^2 = \mathbf{44}$.
  * `n = 84` (`01010100`), `l = 3, r = 5` $\rightarrow$ `01001000` = $64 + 8 = \mathbf{72}$.
* **Method 1:** Convert to binary, toggle bits `l` to `r`, convert back $\rightarrow$ `TC = O(\log_2 n)`.
* **Method 2 (Optimal — Masking in $O(1)$):**
  * **Continuous `1`s trick:** $2^x - 1$ produces `x` continuous `1`s:
    * $2^1 - 1 = 1$ (`01`), $2^2 - 1 = 3$ (`011`), $2^3 - 1 = 7$ (`0111`), $2^4 - 1 = 15$ (`01111`), $2^5 - 1 = 31$ (`011111`).
  * **Building the mask for `l = 3, r = 5` (`00011100`):**
    $$00011100 = (2^5 - 1) - (2^2 - 1) = 2^5 - 1 - 2^2 + 1 = 2^5 - 2^2 = 2^r - 2^{l-1}$$
  * **Final Formula:**
    ```java
    ans = n ^ ((1 << r) - (1 << (l - 1)));
    ```
* **Complexity:** `TC = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
To toggle bits from position `l` to `r`, you need a mask with `1`s **only** from `l` to `r` (like `00011100`).
* Take `r` ones (`00011111` = $2^r - 1$) and subtract `l - 1` ones (`00000011` = $2^{l-1} - 1$).
* The `-1` and `+1` cancel out cleanly, leaving **`(1 << r) - (1 << (l - 1))`**! Then just `XOR` it with `n`.

---

## 6. Concept of Modulo (`%`) — Addition, Multiplication & Subtraction (Pages 8–12)

### 📄 Exact PDF Notes & Dry Runs
* **Why Modulo?** When answers are huge (e.g., $10^{15}$), they overflow integer variables. Taking `ans % mod` (usually `mod = 10^9 + 7`) brings the result safely into **`[0, mod - 1]`**.
  * Basics: `10 % 7 = 3`, `8 % 4 = 0`, `12 % 17 = 12`.

#### A. Modulo in Addition
$$(a + b) \bmod m = ((a \bmod m) + (b \bmod m)) \bmod m$$
* **PDF Example (`a = 13, b = 12, m = 7`):** `(13 + 12) % 7 = 4` and `((13 % 7) + (12 % 7)) % 7 = (6 + 5) % 7 = 4`.
* **Sum of Array:**
  ```java
  ans = (ans + (a[i] % mod)) % mod;
  ```

#### B. Modulo in Multiplication
$$(a \times b) \bmod m = ((a \bmod m) \times (b \bmod m)) \bmod m$$
* **⚠️ Overflow Warning from PDF:** If `a = 10^9`, `b = 10^6`, `mod = 10^9 + 7`, then `(a % mod) * (b % mod) = 10^{15}`—which **overflows `int`**! Always use a **`long`** intermediate variable.

#### 💻 Exact Java Code from PDF (Product of Array)
```java
class Solution {
    public int product(int arr[]) {
        long ans = 1;
        int n = arr.length, i;
        int mod = 1000000007;
        for (i = 0; i < n; i++) {
            ans = (ans * (((long) arr[i]) % mod)) % mod;
        }
        return (int) ans;
    }
}
```

#### C. Modulo in Subtraction
* **Language Difference shown in PDF (`a = 10, b = 17, mod = 23`):**
  * **Python:** `(10 - 17) % 23` $\rightarrow$ **`16`**
  * **C++ / Java:** `(10 - 17) % 23` $\rightarrow$ **`-7`** *(Negative!)*
* **Rule:** Always return the answer in **`[0, mod - 1]`**.
* **Universal Safe Formula:**
  $$(a - b) \bmod m = (((a \bmod m) - (b \bmod m)) \bmod m + m) \bmod m$$
* **PDF Check:**
  * If intermediate is `-7`: `(-7 + 23) % 23 = 16`.
  * If intermediate is `+16`: `(16 + 23) % 23 = 16`.

### 🧠 Detailed Explanation (How to Understand & Remember)
* For **addition & multiplication**, apply `% mod` at **every single step** so the running total never explodes. Cast to `long` before multiplying two `int`s!
* For **subtraction**, C++ and Java can give you a negative remainder (between `-(m-1)` and `-1`). Adding `+ m` shifts it into the positive range, and the final `% m` keeps already-positive numbers unchanged!

---

## 7. Modular Exponentiation — `(x^n) % M` (Pages 12–13)

### 📄 Exact PDF Notes & Dry Runs
* **Example from PDF:** `x = 3, n = 4, M = 7` $\rightarrow$ `3^4 % 7 = 81 % 7 = 4`.
* **Method 1 (Repeated Multiplication):** Multiply `ans = (ans * y) % M` `n` times $\rightarrow$ `TC = O(n)`.
* **Method 2 (Binary Exponentiation — Optimal):**
  * **PDF Dry Run (`x^22`):** `22` in binary is `010110` ($16 + 4 + 2$).
  * So $x^{22} = x^{16} \times x^4 \times x^2$.
  * **Rule:** Keep dividing `n` by `2` (`n = n >> 1`) and keep squaring `y` (`y = (y * y) % M`) until `n == 0`. Whenever `n` is odd (`(n & 1) == 1`), multiply `ans` by `y`!

#### 💻 Exact Java Code from PDF
```java
class Solution {
    public int powMod(int x, int n, int M) {
        long ans = 1;
        long y = (x % M);
        while (n > 0) {
            if ((n & 1) == 1) {
                ans = (ans * y) % M;
            }
            n = n >> 1;
            y = (y * y) % M;
        }
        return (int) ans;
    }
}
```
* **Complexity:** `TC = O(\log_2 n)`, `AS = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
Instead of multiplying `x` by itself 22 times, we build powers of 2 on the fly (`x^1, x^2, x^4, x^8, x^16`) by squaring `y` every step. Looking at the binary bits of `n` (`010110`), we only multiply `y` into `ans` when the current bit of `n` is `1`!

---

## 8. Concept of Modulo in Division & Modular Inverse (Pages 14–17)

### 📄 Exact PDF Notes & Dry Runs
* **Formula:**
  $$\left(\frac{a}{b}\right) \bmod m = ((a \bmod m) \times b^{-1}) \bmod m$$
* **What is $b^{-1}$?** The **modular multiplicative inverse** of `b` under modulo `m`. It lies in **`[1, m - 1]`** and satisfies:
  $$(b \times b^{-1}) \bmod m = 1$$
* **Existence Condition:** $b^{-1}$ exists **ONLY if $\text{gcd}(b, m) = 1$**.
* **PDF Examples:**
  * `b = 5, m = 8` (`gcd = 1`) $\rightarrow$ `(5 * 5) % 8 = 1` $\implies b^{-1} = \mathbf{5}$.
  * `b = 10, m = 9` (`gcd = 1`) $\rightarrow$ `(10 * 1) % 9 = 1` $\implies b^{-1} = \mathbf{1}$.
  * `b = 8, m = 13` (`gcd = 1`) $\rightarrow$ `(8 * 5) % 13 = 40 % 13 = 1` $\implies b^{-1} = \mathbf{5}$.

#### How to Calculate $b^{-1}$:
1. **Brute Force** *(works for both prime & non-prime `m`, if `gcd(b, m) == 1`)*:
   ```java
   int ans = -1;
   for (int i = 1; i < m; i++) {
       if (((b % m) * i) % m == 1) {
           ans = i;
           break;
       }
   }
   ```
   * **Complexity:** `TC = O(m)`
2. **When `m` is Prime (Optimal — Fermat's Little Theorem):**
   $$b^{-1} = (b^{m - 2}) \bmod m$$
   * **PDF Example (`b = 8, m = 5`, prime, `gcd(8, 5) = 1`):**
     $$b^{-1} = 8^{5 - 2} \bmod 5 = 8^3 \bmod 5 = (3 \times 3 \times 3) \bmod 5 = 27 \bmod 5 = \mathbf{2}$$
     *(Check: `(8 * 2) % 5 = 16 % 5 = 1` ✅)*
   * **Final Division Formula (when `m` is prime & `gcd(b, m) == 1`):**
     $$\left(\frac{a}{b}\right) \bmod m = ((a \bmod m) \times (b^{m - 2} \bmod m)) \bmod m$$
   * **Complexity:** `TC = O(\log_2 m)` (using `powMod(b, m - 2, m)`).
3. **When `m` is NOT Prime:** Extended Euclidean Theorem *(PDF note: not helpful for interviews)*.

### 🧠 Detailed Explanation (How to Understand & Remember)
You **cannot** distribute `%` over division (`(a / b) % m != ((a % m) / (b % m)) % m`).
* Instead, turn division into multiplication: dividing by `b` is the same as multiplying by `b^{-1}`.
* In coding interviews and competitive programming, `m` is almost always prime (`10^9 + 7`), so you just compute **`b^{-1} = powMod(b, m - 2, m)`** in $O(\log m)$ time and multiply!
