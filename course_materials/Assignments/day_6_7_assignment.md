# AP Computer Science A — Assignment (Week 3)

## Part 1: Hand-Written Code & Output Tracing (No IDE)

### Question 1.1: String Method Evaluation Grid
Given the initial string declarations:
```java
String word = "ELECTROLYTE";
String phrase = "green tea latte";
```
Evaluate the exact value and resulting data type for each of the following standalone Java expressions. If an expression causes an exception, write `StringIndexOutOfBoundsException`.

| Expression | Evaluated Value | Data Type |
| :--- | :--- | :--- |
| `word.length()` | | |
| `word.substring(0, 4)` | | |
| `word.substring(7)` | | |
| `word.substring(3, 8)` | | |
| `phrase.indexOf("tea")` | | |
| `phrase.indexOf("e")` | | |
| `phrase.indexOf("coffee")` | | |
| `word.substring(5, 5)` | | |
| `word.substring(10, 11)` | | |
| `phrase.substring(6, 9).length()` | | |

---

### Question 1.2: Reference Memory Diagram & Aliasing Trace
Trace the references and stored values for the code segment below. 

```java
String first = "Blue";
String second = "Ridge";
String third = first;

first = first + second;
second = third;
third = second + "!";
```

Fill in the trace table showing the exact string referenced by each variable after each line executes:

| Line Executed | Variable `first` | Variable `second` | Variable `third` |
| :--- | :--- | :--- | :--- |
| `String first = "Blue";` | `"Blue"` | *uninitialized* | *uninitialized* |
| `String second = "Ridge";` | `"Blue"` | `"Ridge"` | *uninitialized* |
| `String third = first;` | | | |
| `first = first + second;` | | | |
| `second = third;` | | | |
| `third = second + "!";` | | | |

**Final Check:**
* Does `first.equals(second)` evaluate to `true` or `false`? `________________`
* Does `second == third` evaluate to `true` or `false`? `________________`

---

### Question 1.3: AP Concatenation & Substring Output Tracing
Determine the exact console output produced by the following code segment:

```java
String code = "APCSA2026";
int a = 4;
int b = 6;

System.out.println("Result: " + a + b);
System.out.println(a + b + " :Total");
System.out.println(code.substring(2, 5) + (a * b));
System.out.println(code.indexOf("CS") + code.substring(5));
```

**Predicted Console Output:**
```text
[Line 1] __________________________________________________
[Line 2] __________________________________________________
[Line 3] __________________________________________________
[Line 4] __________________________________________________
```

---

## Part 2: IDE Debugging & Method Analysis
Open your IDE and examine the flawed code segment below from `ProfileBuilder.java`. The code contains **four distinct compile-time or runtime errors** related to String operations and reference handling.

### The Flawed Code:
```java
public class ProfileBuilder {
    public static void main(String[] args) {
        String fullName = "Ada Lovelace";
        String tag = null;
        
        // Error 1: Out of bounds extraction
        String initial = fullName.substring(0, 0);
        
        // Error 2: Attempting to call method on null
        int tagLength = tag.length();
        
        // Error 3: String immutability misunderstanding
        String username = "alovelace";
        username.toUpperCase();
        
        // Error 4: Incompatible assignment type
        int spaceIndex = fullName.indexOf(" ");
        String lastName = fullName.substring(spaceIndex + 1, spaceIndex + 20);
        
        System.out.println("User: " + username);
        System.out.println("Last: " + lastName);
    }
}
```

### Student Tasks:
1. Identify all 4 errors below and describe the exact fix for each:
   * **Error 1:** `__________________________________________________________________`
   * **Error 2:** `__________________________________________________________________`
   * **Error 3:** `__________________________________________________________________`
   * **Error 4:** `__________________________________________________________________`
2. Correct the program in your IDE and verify that it compiles and executes without exceptions.

---

## Part 3: Applied Programming Lab — The Smart Store Member ID System
Create a complete Java application in a file named `MemberSystem.java`. Your program generates a customer membership card and order confirmation slip using sequential String operations, `Math.random()`, and formatted arithmetic.

### Problem Scenario & Specifications:
A campus supply store is issuing customer loyalty cards and order receipts. Your program must prompt the user for customer information and purchase data, generate an encoded member badge ID, calculate payment totals with tax and discount, and display a receipt.

1. **Class Name:** `MemberSystem` (saved in `MemberSystem.java`).
2. **Interactive Input (`Scanner`):**
   * Customer full name in the format `"FirstName LastName"` (single string, e.g., `"Jordan Lee"`).
   * Customer 10-digit phone number as a string (e.g., `"5551234567"`).
   * Number of items purchased (`int`).
   * Total cart value (`double`).
3. **String Transformations & Member ID Generation:**
   * Locate the space in the full name using `indexOf(" ")`.
   * Extract the first name and last name using `substring`.
   * Extract the first initial from the first name and the first initial from the last name.
   * Extract the last 4 digits of the phone number using `substring`.
   * Generate a random 3-digit security pin between 100 and 999 inclusive:
     `pin = (int) (Math.random() * 900) + 100;`
   * Construct the encoded `memberId` in the format:
     `[LastInitial][FirstInitial]-[Last4Phone]-[PIN]` (e.g., `"LJ-4567-482"`).
4. **Calculations:**
   * Apply a standard store discount of 10% on the cart value (`subtotal = cartValue * 0.90`).
   * Calculate 8% sales tax on the subtotal (`tax = subtotal * 0.08`).
   * Compute final total: `finalTotal = subtotal + tax`.
   * Round `finalTotal` to the nearest cent using the AP rounding formula:
     `roundedTotal = (int) (finalTotal * 100.0 + 0.5) / 100.0;`
5. **Required Console Output Format:**
   Match the layout below:

```text
==================================================
           CAMPUS SMART STORE MEMBER RECEIPT      
==================================================
Customer Name:      Jordan Lee
Member ID:          LJ-4567-482
Items Purchased:    4
--------------------------------------------------
Original Total:     $45.50
Store Discount:     -$4.55
Subtotal:           $40.95
Sales Tax (8%):     $3.28
--------------------------------------------------
FINAL AMOUNT DUE:   $44.23
==================================================
```

> **Important Constraint:**  
> Do not use any `if` statements or loops. Unit 1 is strictly dedicated to sequential operations, `Scanner`, `Math` methods, and `String` methods!
