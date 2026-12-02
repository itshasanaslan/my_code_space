# AP Computer Science A — Reference Types & String Cheat Sheet

## 1. Primitive Types vs. Reference Types

In Java, all data belongs to one of two categories:

| Feature | Primitive Types (`int`, `double`, `boolean`, etc.) | Reference Types (`String`, `Scanner`, Objects) |
| :--- | :--- | :--- |
| **What is Stored in Variable?** | The actual value directly in the memory slot | A memory address (reference) pointing to an object |
| **Creation** | Directly assigned: `int x = 10;` | Typically instantiated with `new`: `Point p = new Point(3, 4);` (or string literals) |
| **Default Value** | `0`, `0.0`, `false` | `null` (references nothing) |
| **Equality Operator (`==`)** | Compares the actual stored numerical values | Compares memory addresses (checks if both refer to the exact same object in memory) |

---

## 2. Object Instantiation, Aliasing, & `null`

### Object Creation & References
When an object is created with `new`, memory is allocated on the heap, and the constructor initializes the object. The variable holds a **pointer** (reference) to that memory location:
```java
Rectangle r1 = new Rectangle(10, 20); // r1 stores the address of this Rectangle
```

### Object Aliasing
When one reference variable is assigned to another, **no new object is created**. Both variables now point to the exact same object in memory:
```java
Rectangle r1 = new Rectangle(10, 20);
Rectangle r2 = r1; // r2 aliases r1; both refer to the same object

r2.setWidth(50);
System.out.println(r1.getWidth()); // Prints 50! Changing r2 affects r1.
```

### The `null` Reference & `NullPointerException`
* `null` is a special Java literal indicating that a reference variable does not point to any valid object in memory.
* Attempting to call an instance method or access an instance variable on a `null` reference causes a runtime crash: **`NullPointerException`**.
```java
String text = null;
int len = text.length(); // RUNTIME ERROR: NullPointerException!
```

---

## 3. The `String` Class & Immutability

* **Strings are Objects:** A `String` is a reference type representing an ordered sequence of characters.
* **Strings are Immutable:** Once created, a `String` object can **never** be altered. Any method that appears to modify a string actually creates and returns a brand-new `String` object.
```java
String greeting = "hello";
greeting.toUpperCase(); // Returns "HELLO", but does NOT change greeting!
System.out.println(greeting); // Still prints "hello"

greeting = greeting.toUpperCase(); // Reassigning greeting stores the new reference
System.out.println(greeting); // Now prints "HELLO"
```

---

## 4. AP Java Quick Reference String Methods

All string index numbering starts at **0** and ends at **`length() - 1`**.

| Method Signature | Return Type | What It Does & Notes |
| :--- | :---: | :--- |
| `str.length()` | `int` | Returns the total number of characters in `str`. |
| `str.substring(int from, int to)` | `String` | Returns characters starting at index `from` up to **but not including** index `to`. |
| `str.substring(int from)` | `String` | Returns all characters starting at index `from` through the end of the string. |
| `str.indexOf(String target)` | `int` | Returns the index of the **first** occurrence of `target` in `str`, or `-1` if not found. |
| `str.equals(String other)` | `boolean` | Returns `true` if `other` contains the exact same sequence of characters; `false` otherwise. |
| `str.compareTo(String other)` | `int` | Compares two strings lexicographically (alphabetically / dictionary order). |

---

## 5. Working with `substring`

For the string:
```text
Index:    0   1   2   3   4   5   6   7   8   9
Char:     C   o   m   p   u   t   e   r   C   S
```
* Length is `10`. Valid character indices are `0` through `9`.
* `str.substring(0, 4)` -> `"Comp"` (indices 0, 1, 2, 3)
* `str.substring(4, 8)` -> `"uter"` (indices 4, 5, 6, 7)
* `str.substring(8)` -> `"CS"` (indices 8 and 9)
* **Single Character Extraction:** `str.substring(i, i + 1)` extracts exactly the character at index `i`.
  * `str.substring(3, 4)` -> `"p"`
* **Length Rule:** The length of `str.substring(from, to)` is always `to - from`.
* **Empty Substring:** `str.substring(k, k)` returns an empty string `""`.
* **Edge Case:** `str.substring(str.length())` is valid and returns `""`. Any index greater than `str.length()` throws a `StringIndexOutOfBoundsException`.

---

## 6. String Searches with `indexOf`

```java
String phrase = "banana split";
```
* `phrase.indexOf("a")` -> `1` (finds the first `'a'`)
* `phrase.indexOf("nan")` -> `2`
* `phrase.indexOf("split")` -> `7`
* `phrase.indexOf("apple")` -> `-1` (target does not exist in `phrase`)
* Case sensitive: `phrase.indexOf("Banana")` -> `-1`

---

## 7. Equality & Lexicographical Comparison

### `==` vs. `.equals()`
* **`==` compares memory addresses:** It checks whether two reference variables point to the exact same object in memory.
* **`.equals()` compares contents:** It checks whether two strings have the exact same sequence of characters.
```java
String s1 = new String("code");
String s2 = new String("code");

System.out.println(s1 == s2);      // false (two different objects in memory)
System.out.println(s1.equals(s2));  // true (same character content)
```
> **Golden Rule:** ALWAYS use `.equals()` when comparing strings for equality!

### `compareTo()` Rules
`str1.compareTo(str2)` returns an integer based on alphabetical order:
* **Negative integer (`< 0`):** `str1` precedes `str2` in the dictionary (`"apple".compareTo("banana") < 0`).
* **Zero (`== 0`):** Both strings contain the identical character sequence (`"cat".compareTo("cat") == 0`).
* **Positive integer (`> 0`):** `str1` comes after `str2` in the dictionary (`"zoo".compareTo("zebra") > 0`).

**Alphabetical Precedence Note:**
All uppercase letters precede lowercase letters in ASCII order:
* `"Zoo".compareTo("apple") < 0` because `'Z'` (ASCII 90) comes before `'a'` (ASCII 97).

---

## 8. High-Yield AP Exam Traps

1. **The Substring Off-By-One Trap:**
   `str.substring(2, 5)` includes characters at indices 2, 3, and 4. It does **not** include index 5.
2. **Calling Methods on Unsaved Strings:**
   `str.substring(1, 4);` does nothing to `str` unless assigned: `str = str.substring(1, 4);`.
3. **Out-of-Bounds Exceptions:**
   If `str` has length 5, `str.substring(0, 6)` or `str.substring(5, 6)` crashes with a `StringIndexOutOfBoundsException`.
4. **The `indexOf` Missing Result:**
   Always remember that `indexOf` returns `-1`, not `0`, when a string is missing.
5. **String Concatenation with Numbers:**
   `+` evaluates left-to-right:
   * `"Score: " + 10 + 20` -> `"Score: 1020"`
   * `10 + 20 + " :Score"` -> `"30 :Score"`
