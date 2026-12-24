# 11. Bit Manipulation - 1 (+ Clone Linked List) — Complete PDF Notes + Deep Explanations

A complete, nothing-missed revision guide built directly from **`11_bit_manipulation_1.pdf`** (Pages 1–15). Every topic contains:
1. **📄 Exact PDF Data, Dry Runs & Code** (every example, number, shortcut, and note from the PDF).
2. **🧠 Detailed, Easy-to-Remember Explanation** (the *why* behind every trick so you never forget it).

---

## 📋 Quick Reference Cheat Sheet

| # | Topic / Operation | Key Formula / Trick | Time Complexity |
|---|---|---|---|
| 0 | **Clone LL with Random** | Bridge original & clone pointers $\rightarrow$ `c2.random = c2.random.random` | $O(n)$ time, $O(1)$ space |
| 1 | **2's Complement (`-x`)** | `1's comp + 1` *(Shortcut: keep rightmost `1` & trailing `0`s, flip rest)* | $O(1)$ |
| 2 | **Right Shift (`a >> b`)** | $\lfloor \frac{a}{2^b} \rfloor$ | $O(1)$ |
| 3 | **Left Shift (`a << b`)** | $a \times 2^b$ | $O(1)$ |
| 4 | **Bitwise NOT (`~a`)** | `~a = -(a + 1)` | $O(1)$ |
| 5 | **Check K-th Bit Set** | `(n & (1 << k)) == (1 << k)` (or `!= 0`) | $O(1)$ |
| 6 | **Odd or Even** | `(n & 1) == 1` $\rightarrow$ Odd, `== 0` $\rightarrow$ Even | $O(1)$ |
| 7 | **Count Set Bits** | **Brian Kernighan's:** `n = n & (n - 1)` | $O(\text{no. of set bits})$ |

---

## 0. Clone Linked List with `next` & `random` Pointers (Pages 1–2)

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:**
  * Original List (`head`): `1 -> 3 -> 5 -> 9 -> NULL`
  * Original `random` pointers: `1 -> 5`, `3 -> 5`, `5 -> NULL`, `9 -> 5`.
* **Goal:** Create an exact deep copy (`h2 -> 1 -> 3 -> 5 -> 9 -> NULL`) in **$O(n)$ time** and **$O(1)$ auxiliary space**.
* **Visual Pointer-Bridge Steps from PDF:**
  1. Create the cloned list (`h2`): `1 -> 3 -> 5 -> 9 -> NULL` (using pointer `c2`).
  2. Point each cloned node's `random` to the original node's `random` (red arrows in PDF: clone `1 -> orig 5`, clone `3 -> orig 5`, clone `5 -> NULL`, clone `9 -> orig 5`).
  3. Point each original node's `random` to its corresponding cloned node (black arrows in PDF: `orig 1 -> clone 1`, `orig 3 -> clone 3`, `orig 5 -> clone 5`, `orig 9 -> clone 9`).
  4. Now, update every cloned node's `random` pointer in $O(1)$ using:
     ```java
     c2.random = c2.random.random; // (if c2.random != null)
     ```
  5. *(Full code marked for "Tomorrow" in PDF).*

### 🧠 Detailed Explanation (How to Understand & Remember)
Why is this problem hard? Because when you clone node `1`, its `random` points to original node `5`—you need clone `1` to point to **clone `5`**, not original `5`!
* Normally, you'd use a `HashMap<OriginalNode, ClonedNode>` ($O(n)$ space) to look up `map.get(orig5) -> clone5`.
* To get **$O(1)$ space**, we use the nodes' own pointers as a **temporary HashMap**:
  * Clone `1`'s `random` points to `orig 5`.
  * `orig 5`'s `random` points to `clone 5`.
  * So `c2.random.random` jumps: `clone 1` $\rightarrow$ `orig 5` $\rightarrow$ **`clone 5`**!

---

## 1. Binary Representation — Unsigned Numbers (Pages 3–4)

### 📄 Exact PDF Notes & Dry Run
* **Decimal:** Base 10 (digits `0–9`).
  * **PDF Place-Value Comparison (`1327`):**
    $$1327 = 1\times10^3 + 3\times10^2 + 2\times10^1 + 7\times10^0$$
* **Binary:** Base 2 (digits `0, 1`).
* **Unsigned Integers ($\ge 0$):** All bits are used for magnitude (value). No sign bit.
* **Decimal to Binary — $(154)_{10}$:**
  * Divide by `2` repeatedly, write remainders, and read **bottom to top**:
    * `154 / 2 = 77` rem **`0`** *(LSB)*
    * `77 / 2 = 38` rem **`1`**
    * `38 / 2 = 19` rem **`0`**
    * `19 / 2 = 9` rem **`1`**
    * `9 / 2 = 4` rem **`1`**
    * `4 / 2 = 2` rem **`0`**
    * `2 / 2 = 1` rem **`0`**
    * `1 / 2 = 0` rem **`1`** *(MSB)*
  * **Result:** $(154)_{10} = (10011010)_2$
    * **MSB** (Most Significant Bit) = leftmost bit (highest power of 2).
    * **LSB** (Least Significant Bit) = rightmost bit ($2^0 = 1$).
* **Binary to Decimal — $(10011010)_2$:**
  $$1\times2^7 + 0\times2^6 + 0\times2^5 + 1\times2^4 + 1\times2^3 + 0\times2^2 + 1\times2^1 + 0\times2^0$$
  $$= 128 + 0 + 0 + 16 + 8 + 0 + 2 + 0 = (154)_{10}$$
* **Another PDF Example:** $(1100)_2 = 2^3 + 2^2 = 8 + 4 = 12$.

### 🧠 Detailed Explanation (How to Understand & Remember)
Think of binary as a row of lightbulbs labeled with powers of 2 from right to left: **`128, 64, 32, 16, 8, 4, 2, 1`**.
* `1` = bulb is **ON** (add its value).
* `0` = bulb is **OFF** (ignore it).
* For `10011010`, the ON bulbs are `128 + 16 + 8 + 2 = 154`.

---

## 2. Signed Numbers & 2's Complement (Pages 5–7)

### 📄 Exact PDF Notes & Dry Run
* Computers store signed (positive & negative) integers using **2's Complement**.
* **How to get `-a` (2's Complement of `a`):**
  1. **1's complement:** Toggle all bits (`0` $\leftrightarrow$ `1`).
  2. **2's complement:** `1's complement + 1`.
* **PDF Example 1 (`a = 26`):**
  * `a = 011010` ($+26$)
  * `1's comp = 100101`
  * `2's comp = 100101 + 1 = 100110` ($-26$)
* **PDF Note:** If `a = 46`, then 2's complement of `a` represents `-46`.
* **Sign Rule (MSB):**
  * `MSB = 0` $\rightarrow$ **Positive (`+ve`) or zero** (positive numbers have **leading `0`s**).
  * `MSB = 1` $\rightarrow$ **Negative (`-ve`)** (negative numbers have **leading `1`s**).
* **⚠️ Important Trap from PDF (Page 6):**
  * How do you write `(+10)_10` in signed binary?
  * ❌ `(1010)_2` is **WRONG** because its MSB is `1` (which means negative!).
  * ✅ `(01010)_2` (5-bit) or `(00001010)_2` (8-bit) is **CORRECT** (leading `0` marks it positive).
  * Similarly, `(-10)_10` = `(10110)_2` (5-bit) or `(11110110)_2` (8-bit, leading `1`s).
* **⚡ Fast 2's Complement Shortcut from PDF (Page 6):**
  * Example: `(101101000)_2` $\rightarrow$ `(010011000)_2`
  * **Rule:** Scan from right to left. Keep all trailing `0`s and the **first `1`** exactly as they are; **flip** every bit to the left of that first `1`!
* **PDF Practice Conversions (2's Complement $\rightarrow$ Decimal):**
  * `(0110111)_2` (MSB = `0`) $= 2^5 + 2^4 + 2^2 + 2^1 + 2^0 = \mathbf{55}$
  * `(1000111)_2` (MSB = `1`) $= -(0111001)_2 = \mathbf{-57}$
  * `(111000)_2` (MSB = `1`) $= -(001000)_2 = \mathbf{-8}$
  * `(1100110)_2` (MSB = `1`) $= -(0011010)_2 = \mathbf{-26}$

### 🧠 Detailed Explanation (How to Understand & Remember)
Why do computers use 2's complement? Because it lets the CPU do subtraction using the **exact same adder circuit** (`a - b` is just `a + (2's comp of b)`), and there's no weird `-0`!
* **To read any signed binary number:**
  1. Look at the **leftmost bit (MSB)**.
  2. If it's `0`, just add the powers of 2 normally.
  3. If it's `1`, it's negative! Use the **Fast Shortcut** (keep everything up to the rightmost `1`, flip everything to its left), convert that to decimal, and put a `-` sign in front.
  4. ## 🧠 The Shortcut Rule

> **Move from right to left:**
> 1. **Copy** all bits *until* you encounter the **first `1`** (keep that `1` as well).
> 2. **Flip** all the remaining bits to the left (`0` $\rightarrow$ `1`, and `1` $\rightarrow$ `0`).

*(Note: When converting a 2's complement number to decimal, only apply this shortcut if the leftmost bit (MSB) is `1`, meaning the number is negative. If the leftmost bit is `0`, the number is already positive!)*


## 📝 Step-by-Step Examples

### Example 1: `(1100110)₂`
* **MSB is `1`** $\rightarrow$ Negative number.
* **Scan right to left:**
  * Copy up to the first `1`: **`10`**
  * Remaining bits on the left: `11001` $\rightarrow$ Flip to **`00110`**
* **Combine:** `00110` + `10` = **`0011010`**
* **Decimal value:** $16 + 8 + 2 = 26 \implies \mathbf{-26}$



### Example 2: `(111000)₂`
* **MSB is `1`** $\rightarrow$ Negative number.
* **Scan right to left:**
  * Copy up to the first `1`: **`1000`**
  * Remaining bits on the left: `11` $\rightarrow$ Flip to **`00`**
* **Combine:** `00` + `1000` = **`001000`**
* **Decimal value:** $8 \implies \mathbf{-8}$


### Example 3: `(1000111)₂`
* **MSB is `1`** $\rightarrow$ Negative number.
* **Scan right to left:**
  * Copy up to the first `1`: **`1`**
  * Remaining bits on the left: `100011` $\rightarrow$ Flip to **`011100`**
* **Combine:** `011100` + `1` = **`0111001`**
* **Decimal value:** $32 + 16 + 8 + 1 = 57 \implies \mathbf{-57}$

## 3. Bitwise Operators (Pages 7–12)

Operators that work directly on individual bits: `&`, `|`, `^`, `>>`, `<<`, `~`.

### 1. Bitwise AND (`a & b`) — Binary Operator
* **Rule:** `1` **only** if both bits are `1`.
  | `a` | `b` | `a & b` |
  |---|---|---|
  | 0 | 0 | 0 |
  | 0 | 1 | 0 |
  | 1 | 0 | 0 |
  | 1 | 1 | 1 |
* **PDF Examples:**

```python
a = 23
b = 27
c = a & b
print(c)
```

---

* **Example 1: `a & b`**

```text
23 -> 010111
27 -> 011011
      ------
      010011 -> 19
```

---

* **Example 2: `d = a & b & c`**

`a = 23`, `b = 27`, `c = 6`

```text
   -> 0 1 0 1 1 1
      0 1 1 0 1 1
      0 0 0 1 1 0
      -----------
      0 0 0 0 1 0 -> 2
```
 

### 2. Bitwise OR (`a | b`) — Binary Operator
* **Rule:** `1` if **at least one** bit is `1`.
  | `a` | `b` | `a \| b` |
  |---|---|---|
  | 0 | 0 | 0 |
  | 0 | 1 | 1 |
  | 1 | 0 | 1 |
  | 1 | 1 | 1 |
* **PDF Example:**
  
```python
a = 18
b = 3
c = a | b
print(c)
```

* **Example 1: `a | b`**

```text
18 -> 0 1 0 0 1 0
 3 -> 0 0 0 0 1 1
      -----------
      0 1 0 0 1 1 -> 19
```

* **Example 2: `d = a | b | c`**

`a = 18`, `b = 3`, `c = 7`

```text
   -> 0 1 0 0 1 0
      0 0 0 0 1 1
      0 0 0 1 1 1
      -----------
      0 1 0 1 1 1 -> 23
```


### 3. Bitwise XOR (`a ^ b`) — Exclusive OR (Binary Operator)
* **Rule:** `1` if bits are **different**, `0` if bits are the **same**.
  | `a` | `b` | `a ^ b` |
  |---|---|---|
  | 0 | 0 | 0 |
  | 0 | 1 | 1 |
  | 1 | 0 | 1 |
  | 1 | 1 | 0 |
* **Multi-XOR Parity Rule from PDF:**
  * `0 ^ 1 ^ 1 ^ 0 = 0`, `1 ^ 1 = 0`, `1 ^ 1 ^ 1 = 1`, `1 ^ 1 ^ 1 ^ 1 = 0`
  * **Odd** number of `1`s $\rightarrow$ **`1`**
  * **Even** number of `1`s $\rightarrow$ **`0`**
* **PDF Examples:**
  

* **Example 1: `23 ^ 9`**

```text
23 -> 0 1 0 1 1 1
 9 -> 0 0 1 0 0 1
      -----------
      0 1 1 1 1 0 -> 30
```

*(Note: PDF had a small arithmetic typo writing `31`, exact value is `30`.)*

* **Example 2: `23 ^ 9 ^ 12 ^ 26`**

```text
23 -> 0 1 0 1 1 1
 9 -> 0 0 1 0 0 1
12 -> 0 0 1 1 0 0
26 -> 0 1 1 0 1 0
      -----------
      0 0 1 0 0 0 -> 8
```

### 4. Right Shift (`a >> b`)
* **Formula:** $a \gg b = \lfloor \frac{a}{2^b} \rfloor$
* **PDF Examples:**
  * `10 >> 1` = $\lfloor 10 / 2^1 \rfloor = \mathbf{5}$ (`001010` $\rightarrow$ `000101`)
  * `10 >> 2` = $\lfloor 10 / 2^2 \rfloor = \mathbf{2}$ (`001010` $\rightarrow$ `000010`)

### 5. Left Shift (`a << b`)
* **Formula:** $a \ll b = a \times 2^b$
* **PDF Examples:**
  * `10 << 1` = $10 \times 2^1 = \mathbf{20}$ (`001010` $\rightarrow$ `010100`)
  * `10 << 2` = $10 \times 2^2 = \mathbf{40}$ (`001010` $\rightarrow$ `101000`)

### 6. Bitwise NOT (`~a`) — Unary Operator
* **Rule:** Returns the **1's complement** of `a` (flips every single bit).
* **Mathematical Derivation from PDF:**
  * We know `2's comp = 1's comp + 1`, which means `-a = (~a) + 1`.
  * Rearranging gives the golden shortcut:
    $$\sim a = -(a + 1)$$
* **PDF Examples:**
  * `a = 23` $\rightarrow$ `-23 = (~23) + 1` $\implies$ `~23 = -24`
  * `a = -25` $\rightarrow$ `~(-25) = 24`
  * `a = -2534` $\rightarrow$ `2534 = (~a) + 1` $\implies$ `~(-2534) = 2533`

### 🧠 Detailed Explanation (How to Understand & Remember)
Memorize each operator's **superpower**:
* **`&` (AND)** = **Filter / Check** (only lets `1`s pass where the mask has `1`).
* **`|` (OR)** = **Turn ON** (forces a bit to `1`).
* **`^` (XOR)** = **Toggle / Cancel pairs** (`x ^ x = 0`, `x ^ 0 = x`).
* **`<< b`** = **Multiply by $2^b$** (adds `b` zeros on the right).
* **`>> b`** = **Divide by $2^b$** (drops `b` bits from the right).
* **`~a`** = **Add 1 and flip the sign** (`-(a + 1)`).

---

## 4. Q1. Check if K-th Bit is Set (Pages 12–13)

### 📄 Exact PDF Notes & Dry Run
* **Definitions:** Set bit = `1`, Unset bit = `0` (0-indexed from the right/LSB).
* **Example from PDF (`n = 22` $\rightarrow$ `010110`):**
  * Bit indices: `5 4 3 2 1 0` $\rightarrow$ `0 1 0 1 1 0`
  * `K = 2` $\rightarrow$ `010110 & 000100 = 000100` $\rightarrow$ **`TRUE`**
  * `K = 3` $\rightarrow$ `010110 & 001000 = 000000` $\rightarrow$ **`FALSE`**
* **Method 1:** Convert `n` to binary and check the k-th bit $\rightarrow$ `TC = O(\log_2 n)`.
* **Method 2 (Optimal — Bitmask):**
  * Since $2^k = 1 \times 2^k = (1 \ll k)$, `(1 << k)` creates a number with **only** the k-th bit set to `1`.
  ```java
  if ((n & (1 << k)) == (1 << k)) {
      // K-th bit is set
  } else if ((n & (1 << k)) == 0) {
      // K-th bit is not set
  }
  ```
* **Complexity:** `TC = O(1)`, `AS = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
Think of `(1 << k)` as a **mask with a single hole at position `k`**. When you place it over `n` using `&`, every other bit is blocked (`0`), and only the k-th bit shines through! If the result is `0`, the bit was `0`; otherwise, the bit was `1`.

---

## 5. Q2. Check if a Number is Odd or Even (Pages 13–14)

### 📄 Exact PDF Notes & Dry Run
* **Examples from PDF:**
  * `n = 17` $\rightarrow$ `010001` (`LSB = 1` $\rightarrow$ **Odd**)
  * `n = 18` $\rightarrow$ `010010` (`LSB = 0` $\rightarrow$ **Even**)
* **Why?** Look at the bit weights: `32, 16, 8, 4, 2, 1`. Every bit except the LSB (`1`) is a multiple of `2` (even). So **only the LSB decides** if a number is odd or even!
* **Code:**
  * Checking `k = 0` (`1 << 0 = 1`):
  ```java
  if ((n & 1) == 1) {
      // Odd (LSB == 1)
  } else {
      // Even (LSB == 0)
  }
  ```
* **Complexity:** `TC = O(1)`, `AS = O(1)`

### 🧠 Detailed Explanation (How to Understand & Remember)
In binary, every even number ends in `0`, and every odd number ends in `1`. Doing `n & 1` isolates that very last bit in a single CPU instruction—much faster than modulo (`n % 2`).

---

## 6. Q3. Count Set Bits in `n` (Pages 14–15)

### 📄 Exact PDF Notes & Dry Run
* **Example from PDF:** `n = 22` (`010110`) $\rightarrow$ `ans = 3`.

#### Method 1: Right Shift Loop
* **Exact Step-by-Step Trace from PDF (`n = 22`):**
  1. `010110` (LSB = `0`) $\rightarrow$ `ans = 0` $\rightarrow$ shift right
  2. `001011` (LSB = `1`) $\rightarrow$ `ans = 1` $\rightarrow$ shift right
  3. `000101` (LSB = `1`) $\rightarrow$ `ans = 2` $\rightarrow$ shift right
  4. `000010` (LSB = `0`) $\rightarrow$ `ans = 2` $\rightarrow$ shift right
  5. `000001` (LSB = `1`) $\rightarrow$ `ans = 3` $\rightarrow$ shift right
  6. `000000` (`n == 0`) $\rightarrow$ **Stop!**
* **Code:**
  ```java
  int ans = 0;
  while (n > 0) {
      if ((n & 1) == 1)
          ans++;
      n = n >> 1;
  }
  ```
* **Complexity:** `TC = O(\log_2 n)`
* **Drawback shown in PDF:** For $n = 2^{30}$ (`01000...0`), there is only **1** set bit, yet this loop wastes **31 steps** checking all the `0`s!

#### Method 2: Brian Kernighan's Algorithm (Optimal)
* **Key Property:** `n & (n - 1)` **turns off (erases) the rightmost set bit** of `n`.
* **Exact PDF Dry Run (`a = 22`):**
  1. `22 & 21` $\rightarrow$ `ans = 1`

   ```text
   22 -> 0 1 0 1 1 0
   21 -> 0 1 0 1 0 1
   (&)-> -----------
         0 1 0 1 0 0 -> 20
   ```

2. `20 & 19` $\rightarrow$ `ans = 2`

   ```text
   20 -> 0 1 0 1 0 0
   19 -> 0 1 0 0 1 1
   (&)-> -----------
         0 1 0 0 0 0 -> 16
   ```

3. `16 & 15` $\rightarrow$ `ans = 3` $\rightarrow$

   ```text
   16 -> 0 1 0 0 0 0
   15 -> 0 0 1 1 1 1
   (&)-> -----------
         0 0 0 0 0 0 -> 0
   ```

* **Code:**
  ```java
  int ans = 0;
  while (n > 0) {
      n = n & (n - 1);
      ans++;
  }
  ```
* **Complexity:** `TC = O(\text{number of set bits})`, `AS = O(1)` *(For $2^{30}$, it finishes in just **1 step**!)*

### 🧠 Detailed Explanation (How to Understand & Remember)
Why does `n & (n - 1)` magically erase the rightmost `1`?
* When you subtract `1` from a binary number (just like borrowing in decimal `1000 - 1 = 0999`), the **rightmost `1`** flips to `0`, and all the `0`s after it flip to `1`s. Everything to the left stays identical!
* Example: `010100` (`20`) minus `1` = `010011` (`19`).
* When you `AND` them together, the left side stays the same, and the rightmost `1` + everything after it becomes `0` (`010000`).
* So every iteration of the loop **jumps directly from one `1` to the next**, completely skipping all `0`s!
