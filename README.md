# Java Programming Practicals (Practical 1 to Practical 16)

This repository contains Java programs for Practical 1 through Practical 16 of the Java Programming course at Shoolini University.

## Table of Contents

- [Practical 1](#practical-1)
- [Practical 2](#practical-2)
- [Practical 3](#practical-3)
- [Practical 4](#practical-4)
- [Practical 5](#practical-5)
- [Practical 6](#practical-6)
- [Practical 7](#practical-7)
- [Practical 8](#practical-8)
- [Practical 9](#practical-9)
- [Practical 10](#practical-10)
- [Practical 11](#practical-11)
- [Practical 12](#practical-12)
- [Practical 13](#practical-13)
- [Practical 14](#practical-14)
- [Practical 15](#practical-15)
- [Practical 16](#practical-16)
- [How to Run](#how-to-run)

---

## Practical 1

### Question 1: Hello World Program
Write a Java program to print "Hello, world!" to the console.

### Question 2: Display Personal Details
Write a Java program to display your name, college name, age, and registration number using `System.out.println`.

### Question 3: Primitive Data Types
Write a Java program to demonstrate all primitive data types (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`) and display a student record.

---

## Practical 2

### Question: Store and Display Student Names
Write a Java program to store the names of 5 students in a string array and display all the names using the array.

---

## Practical 3

### Question: int to double Conversion
Write a Java program to demonstrate type conversion:
- Widening conversion: `int` to `double`
- Narrowing conversion: `double` to `int`

---

## Practical 4

### Question: Demonstrate Operators
Write a Java program to demonstrate the use of arithmetic, assignment, comparison, logical, and bitwise operators. Display the result of each operation.

---

## Practical 5

### Question: Add Two Integers
Write a Java program to take two integers as input from the user and display their sum.

---

## Practical 6

### Question: if-else Statements
Write a Java program using `if-else` statements to:
- Validate age input
- Determine if a person is an adult or minor
- Check for senior citizen status
- Categorize age into Child, Teenager, Adult, or Senior citizen

---

## Practical 7

### Question: Switch Statement for Months
Write a Java program using a `switch` statement that takes a month number from the user and displays the corresponding month. If the user enters an invalid month number, display "Invalid Month".

---

## Practical 8

### Question: for loop with break and continue
Write a Java program using a `for` loop, `break`, and `continue` statements to print numbers from 1 to 20:
- Skip the number 5 using `continue`.
- Stop the loop when the number reaches 15 using `break`.

---

## Practical 9

### Question: Password Validation with while Loop
Write a Java program using a `while` loop to repeatedly ask the user for a password until the correct password is entered.

---

## Practical 10

### Question: Student Class with Highest Marks
Write a Java program to create a student class with name, roll number, and marks. Create three objects and display the details of the student with the highest marks.

---

## Practical 11

### Question: Access Modifiers
Write a Java program to demonstrate the four access modifiers (`private`, default, `protected`, `public`) and create an object to demonstrate which variable can be accessed directly from another class.

---

## Practical 12

### Question: User-Defined Package
Write a Java program to create a user-defined package containing a class with a custom method, and then write a separate main class that imports this package to create an object and execute the method.

---

## Practical 13

### Question: Variable Shadowing in Constructor
Write a simple Java program that shows how variable shadowing works inside a constructor when you do not use the `this` keyword.

---

## Practical 14

### Question 14(A): Method Overloading
Write a Java program to calculate the area of a square, rectangle, and circle using method overloading.

### Question 14(B): Method Overriding
Write a Java program to demonstrate method overriding using a parent class `Shape` with a `draw()` method, and a child `Circle` that overrides `draw()`.

---

## Practical 15

### Question: Single, Multilevel, and Hierarchical Inheritance
Write a Java program to demonstrate Single, Multilevel, and Hierarchical Inheritance:

a) Create a class `Person` with a method to display name and age.

b) Create a class `Student` that inherits from `Person` and displays the roll number. (Single Inheritance)

c) Create a class `Result` that inherits from `Student` and displays marks. (Multilevel Inheritance)

d) Create a class `Teacher` that inherits from `Person` and displays teacher ID. (Hierarchical Inheritance)

e) Create objects of `Student`, `Result`, and `Teacher` and call their respective methods.

---

## Practical 16

### Question: Multiple Inheritance using Interfaces
Create two interfaces, `Student` and `Sports`, and implement both in a class `College` to demonstrate multiple inheritance in Java.

---

## How to Run

1. Make sure you have the Java Development Kit (JDK) installed.
2. Open a terminal or command prompt in the `practical` directory.
3. Compile a Java file:
   ```bash
   javac FileName.java
   ```
4. Run the compiled class:
   ```bash
   java FileName
   ```

**Example:**
```bash
javac hello_world.java
java hello_world
```

> **Note:** The `.gitignore` file excludes all `.class` files from version control.

---

## File Structure

```
practical/
├── README.md
├── .gitignore
├── hello_world.java
├── Practical1.java
├── datatypes_premitive.java
├── students_array.java
├── int_to_double.java
├── multiple_operators.java
├── add_int.java
├── if_else.java
├── invalidMonth.java
├── logical_statements.java
├── while_loop.java
├── class_object_name.java
├── access_modifiers.java
├── class_object.java
├── constructor_shadowing.java
├── method_overloading.java
├── method_overriding.java
├── InheritanceDemo.java
├── Multiple_Inheritance.java
├── Person.java
├── Student.java
├── Result.java
├── Teacher.java
└── userdefinedpackage/
    └── Car.java
```
