# AP Computer Science A — Assignment (Week 4)

## Part 1: Hand-Written Code & Logic Tracing (No IDE)

### Question 1.1: Boolean Expression & Precedence Grid
Assume the following variable declarations:
```java
int a = 5;
int b = 12;
int c = 5;
boolean flag = false;
String word = null;
```
Evaluate each expression to `true`, `false`, or `Exception` (if a runtime error occurs).

| Expression | Result (`true` / `false` / `Exception`) |
| :--- | :--- |
| `a == c && b > 10` | |
| `!flag && a * 2 < b` | |
| `a != c \|\| b % a == 2` | |
| `b < 10 \|\| flag && a == 5` | |
| `!(a < b) \|\| !(flag)` | |
| `a == 5 \|\| b / 0 > 1` | |
| `word != null && word.length() > 3` | |
| `word.length() > 3 && word != null` | |

---

### Question 1.2: Multiway & Nested Conditional Trace
Trace the exact console output produced by each code segment.

**Segment A:**
```java
int x = 14;
if (x > 20)
{
    System.out.print("A");
}
else if (x > 10)
{
    System.out.print("B");
}
if (x % 2 == 0)
{
    System.out.print("C");
}
else
{
    System.out.print("D");
}
```
Output for Segment A: `________________________`

**Segment B (Watch the Braces!):**
```java
int num = 7;
if (num > 10)
    if (num < 20)
        System.out.println("In Range");
else
    System.out.println("Out of Range");
System.out.println("Done");
```
Output for Segment B:
```text


```

---

### Question 1.3: De Morgan's Laws & Equivalence
Rewrite each expression in its simplest equivalent form **without** using any `!` outside of parentheses (apply De Morgan's Laws and negate relational operators).

1. `!(x > 0 && y <= 10)` -> `________________________________________`
2. `!(age < 18 || hasPermission)` -> `________________________________________`
3. `!(score != 100 && !(isBonus))` -> `________________________________________`

---

## Part 2: Error Analysis & Debugging

### Question 2.1: Ticket Pricing Bug Hunt
The method below is intended to return the movie ticket price based on a customer's `age` and `isStudent` status:
* **Child** (`age < 13`): `$8.00`
* **Senior** (`age >= 65`): `$9.00`
* **Student** (ages `13` to `64` inclusive, and `isStudent` is `true`): `$10.50`
* **Standard Adult** (all others): `$14.00`

```java
public static double getTicketPrice(int age, boolean isStudent)
{
    double price = 14.00;
    if (age < 13)
    {
        price = 8.00;
    }
    if (age >= 65)
    {
        price = 9.00;
    }
    if (13 <= age <= 64 && isStudent)
    {
        price = 10.50;
    }
    else
    {
        price = 14.00;
    }
    return price;
}
```

Identify **three distinct bugs** (compile-time or logic errors) in `getTicketPrice` and explain how to fix each one:
1. **Bug 1:** `____________________________________________________________________`
2. **Bug 2:** `____________________________________________________________________`
3. **Bug 3:** `____________________________________________________________________`

---

## Part 3: Applied Programming Lab (`AccessValidator.java`)

Write a complete Java class named `AccessValidator` that simulates a campus lab security and discount check.

### Requirements
1. **Method 1 — `isValidBadge(String badge)`:**
   * Write a `public static boolean` method that takes a `String badge`.
   * Return `true` **only if** all three conditions are met:
     * `badge` is **not** `null` (use short-circuit protection!).
     * `badge` has a length of **at least 6** characters.
     * `badge` begins with `"CS-"` (use `substring` and `.equals()`).
   * Otherwise, return `false`.

2. **Method 2 — `determineTier(int credits, boolean isHonors)`:**
   * Write a `public static String` method using an `if / else if / else` chain:
     * `"Senior"` if `credits >= 90`
     * `"Junior Honors"` if `credits >= 60 && isHonors`
     * `"Junior"` if `credits >= 60`
     * `"Underclassman"` for all other valid credit counts (`credits >= 0`)
     * `"Invalid"` if `credits < 0`

3. **`main` Method:**
   * Use `Scanner` to prompt the user for their badge ID (`String`), completed credits (`int`), and honors status (`boolean` via `nextBoolean()`).
   * Call `isValidBadge` and `determineTier`.
   * If the badge is valid, print `"Access Granted - Tier: <tier>"`. Otherwise, print `"Access Denied: Invalid Badge"`.

### Sample Run
```text
Enter badge ID: CS-4092
Enter completed credits: 72
Are you an honors student (true/false)? true
Access Granted - Tier: Junior Honors
```
