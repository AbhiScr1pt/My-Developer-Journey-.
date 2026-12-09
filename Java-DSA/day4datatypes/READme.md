# Java + DSA – Day 4

Today I practised Java programming problems on Codeforces and learned about conditional statements, comparison operators, nested if-else, and String handling.

## Topics Covered

- Conditional Statements (`if-else`)
- Modulus Operator (`%`)
- Logical OR Operator (`||`)
- Comparison Operators
- Nested If-Else
- Minimum and Maximum
- String Input using Scanner
- String Comparison using `.equals()`

---

## J. Multiples

### Problem

Given two integers A and B, determine whether one number is divisible by the other.

If either number is divisible by the other, print `Multiples`. Otherwise, print `No Multiples`.

### Logic

- Use the modulus operator (`%`) to check divisibility.
- If the remainder is zero, the number is divisible.
- Check both divisibility conditions.
- Use the logical OR operator (`||`) because either condition can be true.

### Examples

**Input 1**
```text
9 3
```

**Output 1**
```text
Multiples
```

**Input 2**
```text
12 5
```

**Output 2**
```text
No Multiples
```

### Concepts Learned

- Modulus Operator (`%`)
- If-Else Statement
- Logical OR (`||`)
- Divisibility

### Question Screenshot

![J. Multiples](J-Multiples.png)

---

## K. Max and Min

### Problem

Given three integers A, B and C, find the minimum and maximum values.

Print the minimum value first and maximum value second.

### Logic

**To find the minimum:**

1. Compare A and B.
2. Compare the smaller value with C.
3. Store the smallest value as the minimum.

**To find the maximum:**

1. Compare A and B.
2. Compare the greater value with C.
3. Store the largest value as the maximum.

Nested if-else statements help compare the three numbers step by step.

### Examples

**Input 1**
```text
1 2 3
```

**Output 1**
```text
1 3
```

**Input 2**
```text
-1 -2 -3
```

**Output 2**
```text
-3 -1
```

**Input 3**
```text
10 20 -5
```

**Output 3**
```text
-5 20
```

### Concepts Learned

- Nested If-Else
- Comparison Operators (`<=`, `>=`)
- Minimum and Maximum
- Variable Assignment

### Question Screenshot

![K. Max and Min](K-Max-and-Min.png)

---

## L. The Brothers

### Problem

Given the first name and second name of two persons, determine whether they are brothers.

If both persons have the same second name, print `ARE Brothers`. Otherwise, print `NOT`.

### Logic

1. Take the first and second names of both persons as input.
2. Compare the second names of both persons.
3. If both second names are equal, they are brothers.
4. Otherwise, they are not brothers.

### Example 1

**Input**
```text
bassam ramadan
ahmed ramadan
```

**Output**
```text
ARE Brothers
```

### Example 2

**Input**
```text
ali salah
ayman mohamed
```

**Output**
```text
NOT
```

### Concepts Learned

- String Data Type
- Scanner Input
- `next()` Method
- String Comparison
- `.equals()` Method

### Question Screenshot

![L. The Brothers](L-The-Brothers.png)

---

## Important Concepts – Day 4

| Concept | Purpose |
|---|---|
| `%` | Finds the remainder |
| `||` | Logical OR |
| `if-else` | Checks conditions |
| Nested if-else | Checks multiple conditions step by step |
| `<=` | Less than or equal to |
| `>=` | Greater than or equal to |
| `String` | Stores text |
| `next()` | Reads a single word |
| `.equals()` | Compares String values |

---

## Common Mistakes

1. Using incorrect conditions while checking divisibility.
2. Forgetting to compare all three numbers when finding minimum and maximum.
3. Incorrect placement of braces in nested if-else.
4. Using `==` instead of `.equals()` for comparing String values.
5. Incorrect spelling or capitalization in output.
6. Printing extra spaces or incorrect output formatting.

---

## Quick Revision

- `%` is used to find the remainder.
- `||` means OR.
- Nested if-else helps check multiple conditions.
- `next()` reads a single word.
- `.equals()` compares the values of two Strings.
- Comparison operators help determine the minimum and maximum values.

---

**Day 4 Status:** Practised three Codeforces problems – J. Multiples, K. Max and Min, and L. The Brothers.