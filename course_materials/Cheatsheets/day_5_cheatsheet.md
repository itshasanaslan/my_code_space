# AP Computer Science A — Day 5 Cheat Sheet
## Topic: Static Methods, the Math Class, and Random Numbers

---

### 1. Static Class Methods vs. Instance Methods

In Java, methods belong to either a **class** (static) or an **object** (instance):

| Method Type | How It Is Called | Needs `new` Object? | Example |
| :--- | :--- | :---: | :--- |
| **Static (Class) Method** | `ClassName.methodName(arguments)` | **No** | `Math.sqrt(25.0)` |
| **Instance Method** | `objectName.methodName(arguments)` | **Yes** | `scan.nextInt()` |

* **The `java.lang` Package:** The `Math` class is located inside the `java.lang` package, which Java automatically imports into every file. You never need to write an import statement to use `Math`.

---

### 2. Standard `Math` Library Methods (AP Java Subset)

The following methods are accessible directly from the `Math` class and appear on the official AP Java Quick Reference:

| Method Signature | Return Type | Description | Worked Example |
| :--- | :---: | :--- | :--- |
| `Math.abs(int x)` | `int` | Returns the absolute value of integer `x` | `Math.abs(-12)` -> `12` |
| `Math.abs(double x)` | `double` | Returns the absolute value of real number `x` | `Math.abs(-4.5)` -> `4.5` |
| `Math.pow(double base, double exp)` | `double` | Returns $\text{base}^{\text{exp}}$ | `Math.pow(2.0, 3.0)` -> `8.0` |
| `Math.sqrt(double x)` | `double` | Returns the positive square root of `x` | `Math.sqrt(49.0)` -> `7.0` |
| `Math.random()` | `double` | Returns a random real number $r$ where $0.0 \le r < 1.0$ | `0.74291...` |

---

### 3. High-Yield AP Exam Traps with `Math` Methods

#### Trap A: `Math.pow` Always Returns a `double`
Even when passing integer values into `Math.pow`, the return type is always a `double`. Assigning it directly to an `int` variable without casting causes a compile-time type mismatch error:

```java
// COMPILE ERROR: incompatible types: possible lossy conversion from double to int
int result = Math.pow(3, 2); 

// CORRECT: Assign to double OR cast explicitly to int
double correct1 = Math.pow(3, 2);      // Evaluates to 9.0
int correct2 = (int) Math.pow(3, 2);   // Evaluates to 9
```

#### Trap B: `Math.sqrt` of Negative Numbers
Passing a negative number to `Math.sqrt` does not throw an exception; it returns `NaN` ("Not a Number"):

```java
double invalid = Math.sqrt(-16.0); // Evaluates to NaN
```

---

### 4. Random Number Generation: Interval Formulas

`Math.random()` returns a real number in the half-open interval $[0.0, 1.0)$:
* It **can** return `0.0`.
* It **cannot** return `1.0` (it gets infinitely close, e.g., `0.999999...`).

#### The Universal Scaling and Shifting Formula
To generate an integer uniformly distributed in the closed range $[\text{min}, \text{max}]$:

$$\text{randomInt} = \text{(int)(Math.random() * range) + min}$$

Where:
$$\text{range} = \text{max} - \text{min} + 1$$

#### Step-by-Step Derivation Examples:

| Target Range | `min` | `max` | Number of Outcomes (`range`) | Java Expression |
| :---: | :---: | :---: | :---: | :--- |
| **0 to 9** | `0` | `9` | $9 - 0 + 1 = 10$ | `(int)(Math.random() * 10)` |
| **1 to 6** (Standard Die) | `1` | `6` | $6 - 1 + 1 = 6$ | `(int)(Math.random() * 6) + 1` |
| **10 to 99** (2-Digit Ints) | `10` | `99` | $99 - 10 + 1 = 90$ | `(int)(Math.random() * 90) + 10` |
| **-5 to 5** (Negative Span) | `-5` | `5` | $5 - (-5) + 1 = 11$ | `(int)(Math.random() * 11) - 5` |

---

### 5. The Critical `Math.random()` Casting Precedence Bug

Because type casting `(int)` has a higher precedence than multiplication `*`, omitting parentheses around `(Math.random() * range)` causes Java to cast `Math.random()` first:

```java
// CRITICAL BUG: Parentheses missing around multiplication
int bad = (int) Math.random() * 6 + 1;
// 1. Math.random() generates 0.xxxx
// 2. (int) 0.xxxx truncates to 0
// 3. 0 * 6 evaluates to 0
// 4. 0 + 1 evaluates to 1
// Result: Always produces 1!

// CORRECT IMPLEMENTATION:
int good = (int) (Math.random() * 6) + 1;
// Evaluates correctly to 1, 2, 3, 4, 5, or 6
```

---

### 6. Quick Reference Tracing Practice

Evaluate each of the following statements step-by-step:

```java
int a = Math.abs(-14);               // a = 14
double b = Math.sqrt(25) + 2.5;      // b = 5.0 + 2.5 -> 7.5
double c = Math.pow(2, 4);           // c = 16.0
int d = (int) Math.pow(5, 2);        // d = 25
int roll = (int) (Math.random() * 4) + 7; // Possible values: 7, 8, 9, 10
```
