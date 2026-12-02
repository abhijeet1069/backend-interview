# final

In Java, the final keyword is used to restrict modification. It can be applied to variables,
methods and classes.

## final variable

final variable cannot be reassigned.

```java
final int MAX_SIZE = 100;
// MAX_SIZE = 200; // Compilation error

//with objects, prevents changing the reference, not modifying the object it points to
final StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");       // Allowed
// sb = new StringBuilder(); // Not allowed
```

## final method

A final method cannot be overriden by subclass.

```java
class Parent {
    final void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    // Compilation error
    // void display() {}
}
```

## final class

A final class cannot be extended.

```java
final class Vehicle {
}

// Compilation error
// class Car extends Vehicle {}
```

## Blank final variables

A final variable can be declared first and initiallized later, provided it is initialized exactly
once before use.

```java
class Employee {
    final int id;

    Employee(int id) {
        this.id = id; //creates an immutable ID
    }
}
```

## static final

Commonly used for constants.

```java
class MathConstants {
    static final double PI = 3.141592653589793;
}
```