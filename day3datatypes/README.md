# Java + DSA – Day 3 Notes

# 1. Variables in Java

## What is a Variable?

Variable ek container hota hai jisme hum data store karte hain.

Example:

```java
int age = 20;
```

Yahan:
- `int` – Data Type
- `age` – Variable Name
- `20` – Value

## Variable Declaration

Variable create karne ko declaration kehte hain.

```java
int age;
```

## Variable Initialization

Variable ko value assign karna initialization kehlata hai.

```java
age = 20;
```

## Declaration + Initialization

Dono ek saath bhi kar sakte hain.

```java
int age = 20;
```

## More Examples

```java
int number = 10;
double price = 99.50;
long population = 1000000000L;
char grade = 'A';
boolean isPassed = true;
```

## Important Points

1. Variable ka naam meaningful hona chahiye.
2. Java mein variable names case-sensitive hote hain.
3. Variable ka data type usmein store hone wale data ke according select karte hain.
4. Local variables ko use karne se pehle value assign karni hoti hai.

---

# 2. Data Types in Java

## What is a Data Type?

Data Type batata hai ki variable mein kis type ka data store hoga.

Java mein data types mainly 2 categories mein divide hote hain:

1. Primitive Data Types
2. Non-Primitive Data Types

## A. Primitive Data Types

Java mein 8 primitive data types hote hain.

| Data Type | Use | Example |
|---|---|---|
| byte | Small integer | `byte a = 10;` |
| short | Short integer | `short a = 1000;` |
| int | Normal integer | `int a = 100;` |
| long | Large integer | `long a = 100000L;` |
| float | Decimal number | `float a = 10.5f;` |
| double | More precision decimal | `double a = 10.55;` |
| char | Single character | `char a = 'A';` |
| boolean | True or false | `boolean a = true;` |

## B. Important Data Types in Day 3

### 1. int

`int` normal whole numbers store karta hai.

```java
int age = 20;
int number = 100;
```

- Decimal values store nahi karta.
- Range approximately -2.1 billion to +2.1 billion hoti hai.

### 2. long

`long` large whole numbers store karta hai.

```java
long population = 10000000000L;
```

- Jab `int` ki range se bada number ho tab use karte hain.
- Long literal ke end mein `L` likhna recommended hai.

### 3. double

`double` decimal values store karta hai.

```java
double price = 99.99;
double pi = 3.141592653;
```

- Decimal calculations mein useful hai.
- Java mein decimal literals by default `double` hote hain.

### 4. float

`float` bhi decimal values store karta hai.

```java
float price = 10.5f;
```

- Float value ke end mein `f` lagate hain.
- Generally `double` zyada precision deta hai.

## int vs long vs double

| Type | Example | Stores |
|---|---|---|
| int | `int a = 10;` | Whole number |
| long | `long a = 10000000000L;` | Large whole number |
| double | `double a = 10.55;` | Decimal number |

## Important Rule

Data Type choose karte waqt input aur answer dono ki range check karni chahiye.

Example:

Agar input `N = 10^9` hai, toh `int` mein N store ho sakta hai. Lekin agar answer `N * (N + 1) / 2` hai, toh answer `long` mein store karna zaroori hai.

---

# 3. Taking Input Using Scanner

Scanner Java mein user se input lene ke liye use hota hai.

## Syntax

```java
import java.util.*;

Scanner sc = new Scanner(System.in);
```

## Different Input Methods

| Method | Use |
|---|---|
| `nextInt()` | Integer input |
| `nextLong()` | Long input |
| `nextDouble()` | Double input |
| `nextFloat()` | Float input |
| `next()` | Single word |
| `nextLine()` | Complete line |

## Examples

```java
int age = sc.nextInt();

long number = sc.nextLong();

double price = sc.nextDouble();
```

**Remember:** Input ka data type aur variable ka data type compatible hona chahiye.

---

# 4. Mathematical Operators

Java mein mathematical calculations ke liye operators use hote hain.

| Operator | Meaning | Example |
|---|---|---|
| `+` | Addition | `10 + 5 = 15` |
| `-` | Subtraction | `10 - 5 = 5` |
| `*` | Multiplication | `10 * 5 = 50` |
| `/` | Division | `10 / 5 = 2` |
| `%` | Modulus | `10 % 3 = 1` |

## Modulus Operator (%)

Modulus division ke baad remainder return karta hai.

Example:

```java
int result = 10 % 3;
System.out.println(result);
```

Output:

```text
1
```

### Last Digit Find Karna

Kisi number ka last digit nikalne ke liye `% 10` use karte hain.

```java
int number = 123;
int lastDigit = number % 10;
```

Output:

```text
3
```

---

# 5. Type Casting in Java

## What is Type Casting?

Ek data type ki value ko doosre data type mein convert karna Type Casting kehlata hai.

Java mein 2 types ki type conversion commonly padhte hain:

### A. Widening Casting

Small data type ko larger compatible data type mein convert karna.

Example:

```java
int a = 10;
double b = a;
```

Yahan `int` automatically `double` mein convert ho gaya.

### B. Narrowing Casting

Larger data type ko smaller data type mein convert karna.

Example:

```java
double a = 10.75;
int b = (int) a;
```

Output:

```text
10
```

Decimal part remove ho jata hai.

### Explicit Casting

Jab hum manually data type convert karte hain, toh usse explicit casting kehte hain.

Syntax:

```java
(dataType) variable
```

Example:

```java
double result = (double) 10 / 3;
```

Output approximately:

```text
3.3333333333333335
```

---

# 6. Integer Division vs Decimal Division

Ye Day 3 ka important concept hai.

## Integer Division

Jab dono operands `int` hote hain, toh Java integer division karta hai.

```java
int a = 10;
int b = 3;

System.out.println(a / b);
```

Output:

```text
3
```

Decimal part remove ho jata hai.

## Decimal Division

Agar ek operand `double` ho, toh decimal division hota hai.

```java
int a = 10;
int b = 3;

double result = (double) a / b;

System.out.println(result);
```

Output:

```text
3.3333333333333335
```

**Important:** Result ko `double` variable mein store karne se pehle hi division ka correct type hona zaroori hai.

---

# 7. Math Class Methods

Java mein `Math` class mathematical operations perform karne ke liye use hoti hai.

## A. Math.PI

Pi ki value provide karta hai.

```java
double pi = Math.PI;
```

Approximate value:

```text
3.141592653589793
```

## B. Math.floor()

Decimal value ko neeche ki taraf round karta hai.

```java
double result = Math.floor(5.8);
```

Output:

```text
5.0
```

## C. Math.ceil()

Decimal value ko upar ki taraf round karta hai.

```java
double result = Math.ceil(5.2);
```

Output:

```text
6.0
```

## D. Math.round()

Nearest integer return karta hai.

```java
long result = Math.round(5.8);
```

Output:

```text
6
```

## Return Types

| Method | Return Type |
|---|---|
| `Math.floor()` | double |
| `Math.ceil()` | double |
| `Math.round(double)` | long |

---

# 8. Output Formatting in Java

Java mein output print karne ke liye `System.out` use karte hain.

## A. println()

Output print karne ke baad next line par chala jata hai.

```java
System.out.println("Hello");
System.out.println("Java");
```

Output:

```text
Hello
Java
```

## B. print()

Output same line mein print hota hai.

```java
System.out.print("Hello ");
System.out.print("Java");
```

Output:

```text
Hello Java
```

## C. printf()

Formatted output ke liye use hota hai.

Example:

```java
double pi = 3.141592653;

System.out.printf("%.9f", pi);
```

Output:

```text
3.141592653
```

`%.9f` ka meaning hai decimal ke baad 9 digits print karna.

## String Concatenation

`+` operator strings aur values ko join karne ke liye bhi use hota hai.

```java
int age = 20;

System.out.println("My age is " + age);
```

Output:

```text
My age is 20
```

**Important:** Output mein exact spaces aur line breaks ka dhyan rakhna hota hai, especially Codeforces par.

---

# 9. Day 3 – Problem Solving

## E. Area of a Circle

**Problem:** Given radius R, calculate the area of a circle.

### Formula

```java
Area = PI * R * R;
```

### Concepts Used
- `double`
- `Math.PI`
- Multiplication
- `printf()`
- Decimal precision

### Code Logic

```java
double R = sc.nextDouble();

double area = Math.PI * R * R;

System.out.printf("%.9f", area);
```

### Example

Input:

```text
5
```

Formula:

```text
3.141592653 × 5 × 5
```

Output approximately:

```text
78.539816340
```

**Learning:** Decimal calculations ke liye `double` use karna aur exact decimal places ke liye `printf()` use karna.

---

## F. Digits Summation

**Problem:** Given two numbers N and M, find the sum of their last digits.

### Logic

```java
sum = N % 10 + M % 10;
```

### Code Logic

```java
long n = sc.nextLong();
long m = sc.nextLong();

long sum = n % 10 + m % 10;

System.out.println(sum);
```

### Example

Input:

```text
123 456
```

Calculation:

```text
123 % 10 = 3
456 % 10 = 6

Sum = 3 + 6 = 9
```

Output:

```text
9
```

**Learning:**
- `%` operator
- Last digit extraction
- `long` data type
- `nextLong()`

---

## G. Summation from 1 to N

**Problem:** Calculate the sum of natural numbers from 1 to N.

### Formula

```java
Sum = N * (N + 1) / 2;
```

### Code Logic

```java
long N = sc.nextLong();

long sum = N * (N + 1) / 2;

System.out.println(sum);
```

### Example

Input:

```text
5
```

Calculation:

```text
1 + 2 + 3 + 4 + 5 = 15
```

Formula:

```text
5 * (5 + 1) / 2
= 5 * 6 / 2
= 15
```

Output:

```text
15
```

**Learning:**
- Mathematical formula
- `long` data type
- Integer overflow
- Efficient calculation without a loop

**Important:** N ki value `10^9` tak ho sakti hai. Isliye sum ke liye `long` use karna zaroori hai.

---

## H. Two Numbers

**Problem:** Given two numbers A and B, calculate floor, ceil and round of A / B.

### Methods Used

```java
Math.floor(result);
Math.ceil(result);
Math.round(result);
```

### Code Logic

```java
int A = sc.nextInt();
int B = sc.nextInt();

double result = (double) A / B;

double floor = Math.floor(result);
double ceil = Math.ceil(result);
long round = Math.round(result);
```

### Example 1

Input:

```text
10 3
```

Calculation:

```text
10 / 3 = 3.333...
```

Output:

```text
floor 10 / 3 = 3
ceil 10 / 3 = 4
round 10 / 3 = 3
```

### Example 2

Input:

```text
10 4
```

Calculation:

```text
10 / 4 = 2.5
```

Output:

```text
floor 10 / 4 = 2
ceil 10 / 4 = 3
round 10 / 4 = 3
```

### Important Learning

1. `Math.floor()` returns double.
2. `Math.ceil()` returns double.
3. `Math.round()` returns long for double input.
4. `(double) A / B` is required to avoid integer division.
5. `(int) floor` and `(int) ceil` remove `.0` from the displayed results.
6. Output format must match the problem statement exactly.

---

# 10. Common Mistakes Learned in Day 3

1. Using `int` when the answer requires `long`.
2. Using `int / int` when decimal division is required.
3. Forgetting to use `Math.PI` correctly.
4. Forgetting `L` for large long literals.
5. Using incorrect data types for decimal values.
6. Forgetting quotation marks around text symbols such as `"/"`.
7. Missing spaces in output formatting.
8. Using `println()` or `print()` without checking the required output format.
9. Forgetting type casting.
10. Using an incorrect class name during Codeforces submission.
11. Keeping the local package declaration in an online submission.
12. Adding extra braces or extra spaces in the output.

---

# 11. Quick Revision

| Topic | Remember |
|---|---|
| Variable | Stores data |
| Data Type | Defines the kind of data |
| int | Whole numbers |
| long | Large whole numbers |
| double | Decimal values |
| Scanner | Takes input |
| `%` | Gives remainder |
| `% 10` | Extracts last digit |
| Math.PI | Pi value |
| Math.floor() | Rounds down |
| Math.ceil() | Rounds up |
| Math.round() | Nearest integer |
| Type Casting | Converts data types |
| printf() | Formatted output |
| println() | Prints and moves to next line |
| print() | Prints on same line |

---

# 12. Day 3 Progress

- [x] E. Area of a Circle
- [x] F. Digits Summation
- [x] G. Summation from 1 to N
- [x] H. Two Numbers

**Total Questions Solved: 4**

**All Questions: Accepted**

## What I Learned Today

- Java Variables and Data Types
- Scanner Input
- Mathematical Operators
- Modulus Operator
- Type Casting
- Integer and Decimal Division
- Math Class Methods
- Output Formatting
- Problem Solving

---

**Day 3 Completed Successfully!**

*Learn → Practice → Debug → Improve*
