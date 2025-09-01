# OOps - Object Oriented Programming System/Structure

- System-> Set of Rules.
- Structure-> Following Some Plan or Structures.

### hierarchy

##### object-->class-->interface -->package

### pillars of oops (OR) features (OR) Process

##### encaplsulation,Abstraction,Inheritance,polymorphism

# Objects

- Real Life entity
- Physical entity
- Objects are Creating by using classes

# Class

- Virtual entity
- Also Called Category
- Logical entity
- Syntax

```java
class Myclass{
    Data Members --> variables
    Member Functions --> Functions
}
```

# 1. `Encaplsulation`

- The Process of Wrapping of Data in a Single Unit With Hiding the Data From another Class
- It is Also Used for Security Purpose
- Here Data Controll will happen

## Access Modifier usage

| Modifier  | Class | Package | Subclass | Global |
| --------- | ----- | ------- | -------- | ------ |
| Public    | Yes   | Yes     | Yes      | Yes    |
| Protected | Yes   | Yes     | Yes      | No     |
| Default   | Yes   | Yes     | No       | No     |
| Private   | Yes   | No      | No       | No     |

### Constructor

Types

- Constructor With Parameter
- Default Constructor
- Copy Constructor
- Private Constructor

###### Why We Create Private Constructor

- Because of Security Purpose
- when we create Private Constructor then we will not able to create an object (OR) to restrict object creation

## Usages of this keyword in Java

- Refers to current class instance

- Used to differentiate between instance variables and local variables when they have the same name.

```java
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;       // refers to instance variable
        this.name = name;
    }
}
```

- Call current class methods

- Can be used to call another method of the same class.

```java
class Test {
    void display() {
        System.out.println("Hello");
    }
    void show() {
        this.display();  // calls display()
    }
}
```

- Call current class constructor

- Used for constructor chaining.

```java
class A {
    A() {
        this(10);   // calls parameterized constructor
        System.out.println("Default Constructor");
    }
    A(int x) {
        System.out.println("Parameterized Constructor: " + x);
    }
}
```

- Pass as argument in a method call

- You can pass the current object to another method.

```java
class Example {
    void print(Example obj) {
        System.out.println("Method called");
    }
    void call() {
        print(this);   // passing current object
    }
}
```

- Pass as argument in constructor call

- Useful when passing the current object to another class’s constructor.

```java
class B {
    B(A obj) {
        System.out.println("Object received");
    }
}
class A {
    A() {
        B b = new B(this);  // passing current object
    }
}
```

- Return current class instance

- Often used in method chaining (e.g., builder patterns).

```java
class Demo {
    Demo get() {
        return this;   // returns current object
    }
}
```

### Quick Summary (one-liner each):

- Refers → solves variable shadowing problem.

- Call (method) → to call another method in same class.

- Call (constructor) → used in constructor chaining.

- Pass (method) → send current object to a method.

- Pass (constructor) → send current object to another class constructor.

- Return → supports method chaining.

# 2. `Abstraction`

- The process of we hide Background Implementation Details and It Provides Only Essential Info which User wanter which Company wants to Provide
- Using abstract and Interface Keyword We can Acheive the Abstraction but not 100%

###### Interface

    It is Blue Print
    we can Acheive 100% Abstraction using Interface

###### abstract

    it is Decalration
    It Contains Some Methods and classes but they will may be abstarct or may not
    here implement will not been happen
    Here Object will not be created

# 3. `Inheritance`

- one class (child/subclass) can acquire properties and
  behaviors (fields and methods) of another class (parent/superclass)
- (parent)super Class/Base Class-->(child)sub-Class/deriven class ==> Single layer inheritance

###### `types of Inheritance`

- Single Inheritance :- One class inherits from one parent class.
- Multilevel Inheritance:-
- Hierarchical Inheritance:- Multiple classes inherit from the same parent class.
- Multiple Inheritance(Not Supported in Java) : using Interface Keyword
- Hybrid Inheritance(Not Supported in Java)

##### One Object Inherit(Gain) All the Properties and Behaviour of a Parent Object , and One class which extends another class

# 4. `Polymorphism`

-It allows the same object, method, or operator to behave differently based on the context.

##### `Types of Polymorphism`

1. Compile-Time Polymorphism (Static Polymorphism / Method Overloading)

- method name same and this is with in the class

2. Runtime Polymorphism (Dynamic Polymorphism / Method Overriding)

- method same but in diff class

#### `Interview Questions`

- ###### Limitations of oops
  - Increased complexity for small programs.

  - Performance overhead due to objects, inheritance, garbage collection.

  - Steeper learning curve for beginners.

  - Consumes more memory.

  - Not always suitable (small scripts, real-time apps).

  - Over-abstraction can reduce readability.

  - Inheritance misuse may cause tight coupling.

- ###### Name 7 widely used OOPS Languagues
    - Java

    - C++

    - Python

    - C#

    - Ruby

    - Swift

    - Kotlin

- ###### What is the Purpose of using OOPS Concepts

    - To model real-world problems using objects.

    - To achieve reusability, modularity, and scalability.

    - To make software flexible, maintainable, and extensible.

    - To promote code reuse via inheritance and polymorphism.

- ###### What are the main features of OOPS
    - Encapsulation → Binding data & methods together.

    - Inheritance → Reusability of code.

    - Polymorphism → One interface, many implementations.

    - Abstraction → Hiding implementation details.

    - Class & Object → Core building blocks of OOPs.

- ###### what is difference between object-oriented Programming and Structural Programming

| Aspect      | Object-Oriented Programming      | Structural (Procedural) Programming  |
| ----------- | -------------------------------- | ------------------------------------ |
| Approach    | Based on **objects**             | Based on **functions/procedures**    |
| Data        | Encapsulated within objects      | Shared globally, passed to functions |
| Reusability | High (inheritance, polymorphism) | Low, functions must be rewritten     |
| Security    | High (encapsulation hides data)  | Low, global data accessible          |
| Example     | Java, C++, Python                | C, Pascal                            |


- ###### What do you understand by pure object-oriented languague? why java is not a pure object-oriented Programming languague.

    - A language is pure OOP if everything is treated as an object.

        - Examples: Smalltalk, Eiffel.
    - It supports primitive data types (int, float, char, etc.) that are not objects.

    - Uses static methods and static variables (not object-based)

- ###### what do you understand by class and object?give an example
    - Class: Blueprint/template for creating objects.

    - Object: Instance of a class.
```java
class Car {
    String brand;
    void drive() {
        System.out.println(brand + " is driving");
    }
}

public class Test {
    public static void main(String[] args) {
        Car c = new Car();     // object
        c.brand = "BMW";
        c.drive();             // Output: BMW is driving
    }
}
```

- ###### what are the characteristics of an abstract class?
    - Cannot be instantiated directly.

    - May contain abstract methods (without body).

    - Can have concrete methods (with body).

    - Can have constructors, variables, static methods.

    - Used to provide a base for subclasses.

- ###### is it possible for a class to inherit the constructor of its base class?
    - No, constructors are not inherited.

    - But a child class can call parent’s constructor using super().

- ###### what is constructor chaining?
    - Process of calling one constructor from another within the same class (this()) or from parent class (super()).

    - Ensures that all constructors execute in order.
```java 
class A {
    A() { System.out.println("Parent Constructor"); }
}
class B extends A {
    B() {
        super();   // calls parent constructor
        System.out.println("Child Constructor");
    }
}
```

- ###### What are the types of variables in oops
    - Instance Variables – Belong to object, stored in heap.

    - Static Variables – Belong to class, shared across objects.

    - Local Variables – Declared inside methods/blocks, stored in stack.

    - Final Variables – Constant values, cannot be changed once assigned.

    - Reference Variables – Hold reference (address) of an object.
