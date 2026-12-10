# Day 5 – Java + DSA

## Topics Covered
1. Character Data Type (`char`)
2. Character Input using `Scanner`
3. ASCII Values
4. Conditional Statements (`if`, `else if`, `else`)
5. Logical AND Operator (`&&`)
6. Comparison Operators
7. Type Casting
8. Uppercase and Lowercase Conversion

---

## 1. Character Data Type (`char`)

`char` is used to store a single character.

Examples:
- `'A'`
- `'b'`
- `'5'`
- `'$'`

Important:
- A character is written inside single quotes.
- Double quotes represent a String.
- A `char` stores only one character.

## 2. Taking Character Input

Java uses `Scanner` to take input.

To read a character:
- `sc.next()` reads a String.
- `.charAt(0)` extracts its first character.

Example:

Input: `A`

The first character is stored in the `char` variable.

## 3. ASCII Values

ASCII assigns numeric values to characters.

Important ASCII ranges:

- Digits: `'0'` to `'9'` (48–57)
- Capital letters: `'A'` to `'Z'` (65–90)
- Small letters: `'a'` to `'z'` (97–122)

The difference between corresponding uppercase and lowercase letters is 32.

Examples:
- `'A'` = 65
- `'a'` = 97
- `'B'` = 66
- `'b'` = 98

## 4. Conditional Statements

### if
Checks a condition. Executes its block if the condition is true.

### else if
Checks another condition when the previous condition is false.

### else
Executes when all previous conditions are false. It does not take a condition.

### Logical AND (`&&`)
Both conditions must be true.

Example:
To check whether a character is a digit:
- Character must be greater than or equal to `'0'`.
- Character must be less than or equal to `'9'`.

Both conditions must be true.

---

## 5. Questions Solved

### Question 1 – Character Classification

**Problem:** Given a character, determine whether it is a digit, capital alphabet or small alphabet.

**Conditions:**
- If the character is between `'0'` and `'9'`, print `IS DIGIT`.
- If it is between `'A'` and `'Z'`, print `ALPHA` and `IS CAPITAL`.
- If it is between `'a'` and `'z'`, print `ALPHA` and `IS SMALL`.

**Examples:**

Input: `5`

Output:
`IS DIGIT`

Input: `B`

Output:
`ALPHA`
`IS CAPITAL`

Input: `b`

Output:
`ALPHA`
`IS SMALL`

**Concepts Used:**
- `char`
- ASCII values
- `if`, `else if`
- `&&`
- Character comparison

---

### Question 2 – I. Welcome for you with Conditions

**Problem:** Given two numbers A and B, check whether A is greater than or equal to B.

**Logic:**
- If A is greater than or equal to B, print `Yes`.
- Otherwise, print `No`.

**Examples:**

Input:
`10 9`

Output:
`Yes`

Input:
`5 5`

Output:
`Yes`

Input:
`5 7`

Output:
`No`

**Concepts Used:**
- `if`
- `else`
- Greater than or equal to (`>=`)
- Comparison operators

---

### Question 3 – N. Char

**Problem:** Given a character, convert it into the opposite case.

**Logic:**
- If the character is lowercase, convert it to uppercase.
- If the character is uppercase, convert it to lowercase.

**ASCII Concept:**

The difference between uppercase and lowercase letters is 32.

- Lowercase to Uppercase: subtract 32.
- Uppercase to Lowercase: add 32.

**Examples:**

Input: `a`

Output: `A`

Input: `A`

Output: `a`

Input: `b`

Output: `B`

**Concepts Used:**
- `char`
- ASCII values
- Type casting
- `if`, `else if`
- Character arithmetic

---

## 6. Important Points Learned

1. `char` stores a single character.
2. Use `next().charAt(0)` to read a character using Scanner.
3. Characters can be compared using ASCII values.
4. `&&` means both conditions must be true.
5. `else if` checks another condition if the previous condition is false.
6. `else` does not require a condition.
7. Type casting converts a numeric result back into a character.
8. Uppercase and lowercase letters differ by 32 in ASCII.

## 7. Common Mistakes

- Using double quotes instead of single quotes for `char`.
- Forgetting `.charAt(0)` while taking character input.
- Using `else(condition)` instead of `else if(condition)`.
- Adding unnecessary semicolons after conditional blocks.
- Confusing `+32` and `-32` during case conversion.
- Forgetting type casting when converting an integer result into `char`.

## 8. Quick Revision

- `char` → Single character.
- `charAt(0)` → First character of a String.
- `&&` → AND operator.
- `>=` → Greater than or equal to.
- `'A'` to `'Z'` → Capital letters.
- `'a'` to `'z'` → Small letters.
- `'0'` to `'9'` → Digits.
- `-32` → Lowercase to uppercase.
- `+32` → Uppercase to lowercase.

---

**Day 5 Status: Completed**

Java + DSA Learning Journey 🚀