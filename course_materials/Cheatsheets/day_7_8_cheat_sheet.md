# AP Computer Science A — Selection & Boolean Logic Cheat Sheet

## 1. Boolean Expressions & Relational Operators

A **Boolean expression** evaluates to either `true` or `false` (`boolean`). Relational operators compare two values and produce a `boolean` result.

| Operator | Meaning | Example | Result (if `x = 10`, `y = 20`) |
| :--- | :--- | :--- | :--- |
| `==` | Equal to | `x == 10` | `true` |
| `!=` | Not equal to | `x != y` | `true` |
| `<` | Less than | `y < x` | `false` |
| `>` | Greater than | `y > x` | `true` |
| `<=` | Less than or equal to | `x <= 10` | `true` |
| `>=` | Greater than or equal to | `x >= 15` | `false` |

### Key Rules for Comparisons
* **Assignment (`=`) vs. Equality (`==`):** `=` assigns a value to a variable; `==` tests whether two values are equal.
* **Primitives vs. Objects:** Use `==` and `!=` to compare **primitive values** (`int`, `double`, `boolean`) or to check if an object reference is `null` (e.g., `str != null`). To compare the **contents** of two `String` or object instances, always use `.equals(...)`.
* **Chained Comparisons Are Illegal in Java:** Writing `10 <= x <= 20` causes a compile-time error. Always split range checks with `&&`: `x >= 10 && x <= 20`.

---

## 2. Conditional Statements (`if`, `if-else`, `if-else-if`)

Selection statements alter the normal top-to-bottom flow of control based on a `boolean` condition.

| Structure | Behavior | Example |
| :--- | :--- | :--- |
| **One-Way (`if`)** | Executes the body only if the condition is `true`. | `if (score >= 90) { grade = "A"; }` |
| **Two-Way (`if-else`)** | Executes the `if` body when `true`, or the `else` body when `false`. | `if (n % 2 == 0) { ... } else { ... }` |
| **Multiway (`if-else-if`)** | Tests conditions top-to-bottom and executes **at most one** branch (the first one that is `true`). | `if (x > 0) { ... } else if (x < 0) { ... } else { ... }` |

### Common Conditional Traps
1. **Independent `if`s vs. `else if`:** Two separate `if` statements are both tested independently. An `else if` is skipped if an earlier branch in the chain already executed.
2. **The Dangling `else`:** Without curly braces `{ }`, an `else` always pairs with the **nearest unmatched `if`**—even if indentation suggests otherwise. Always use `{ }` to make nesting explicit.
3. **Semicolon After `if (...)`:** Writing `if (x > 5);` creates an empty statement body, causing the block below it to run unconditionally.

---

## 3. Compound Boolean Expressions & Short-Circuit Evaluation

Logical operators combine `boolean` values into compound expressions.

| Operator | Name | Rule |
| :--- | :--- | :--- |
| `!` | NOT (unary) | Reverses the truth value: `!true` -> `false`, `!false` -> `true` |
| `&&` | AND (binary) | `true` **only if both** sides are `true` |
| `\|\|` | OR (binary) | `true` if **at least one** side is `true` |

### Operator Precedence (Highest to Lowest)
1. Parentheses `( )`
2. Logical NOT `!` and unary operators
3. Arithmetic (`*`, `/`, `%`, then `+`, `-`)
4. Relational (`<`, `>`, `<=`, `>=`)
5. Equality (`==`, `!=`)
6. Logical AND `&&`
7. Logical OR `||`

### Short-Circuit Evaluation
Java evaluates `&&` and `||` from **left to right** and stops immediately once the final result is guaranteed:
* In `A && B`: if `A` is `false`, `B` is **never evaluated** (result is `false`).
* In `A || B`: if `A` is `true`, `B` is **never evaluated** (result is `true`).

**Defensive Guard Pattern:** Place safety checks on the left side of `&&` to prevent runtime crashes:
```java
if (count != 0 && total / count > 80) { ... } // Safe: avoids ArithmeticException
if (name != null && name.length() > 0) { ... } // Safe: avoids NullPointerException
```

---

## 4. Truth Tables & De Morgan's Laws

Two Boolean expressions are **equivalent** if they produce the exact same truth value for every possible combination of inputs.

### Truth Table Reference
| `a` | `b` | `!a` | `a && b` | `a \|\| b` |
| :---: | :---: | :---: | :---: | :---: |
| `true` | `true` | `false` | `true` | `true` |
| `true` | `false` | `false` | `false` | `true` |
| `false` | `true` | `true` | `false` | `true` |
| `false` | `false` | `true` | `false` | `false` |

### De Morgan's Laws
When distributing `!` across parentheses, **negate every term AND flip `&&` <-> `||`**:
* `!(a && b)` is equivalent to `!a || !b`
* `!(a || b)` is equivalent to `!a && !b`

### Negating Relational Operators
| Original Expression | Equivalent Negated Form (`!(...)`) |
| :--- | :--- |
| `!(x == y)` | `x != y` |
| `!(x != y)` | `x == y` |
| `!(x < y)` | `x >= y` |
| `!(x > y)` | `x <= y` |
| `!(x <= y)` | `x > y` |
| `!(x >= y)` | `x < y` |

**Worked Example:**
Simplify `!(x > 5 && y <= 10)`:
1. Flip `&&` to `||` and negate each side: `!(x > 5) || !(y <= 10)`
2. Flip relational operators: `x <= 5 || y > 10`
