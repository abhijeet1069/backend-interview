# Miscellaneous topics

## Composition vs Inheritance

Prefer composition by default. Use inheritance when you have a genuine subtype relationship,
not merely because you want to reuse some code.

The goal is not to eliminate inheritance; it is to avoid creating rigid class hierarchies just 
for code reuse.

## Method overloading - compile time polymorphism

Same method name, different parameter lists.
The compiler determines which method to call based in the arguments.

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

Calculator calc = new Calculator();

calc.add(10, 20);        // int, int
calc.add(10, 20, 30);    // int, int, int
calc.add(10.5, 20.5);    // double, double
```

Important : Changing only return type does not constitute overloading

```java
int calculate(int a) { return a; }

// Compilation error: same parameter list
// double calculate(int a) { return a; }
```

## Method overriding - runtime polymorphism

A subclass provides its own implementation of an inherited method.

Although the reference type is Animal, Java invokes the overriden method belonging to
the actual object, Dog. This is called dynamic method dispatch.

```java
class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow");
    }
}

Animal animal = new Dog();
animal.makeSound(); //Bark
```

## Object class

In Java, the Object class is the root of the class hierarchy. Every class directly or
indirectly inherits java.lang.Object, unless it is itself an interface.

```java
class Employee {
    private String name;
}

// equivalent to
class Employee extends Object {
    private String name;
}
```

Below are important methods methods of the Object class

### toString()

By default, it returns a string containing the class name and hash-code representation.
It has to be overriden to provide meaningful information.

```java
class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "'}";
    }
}
```

### equals() and hashCode()

These two methods are closely related, as by contract if two objects are equal according to
equals(), they must have the same hash code.

- == checks whether two references point to the same object.
- equals() checks logical equality, depending on its implementation.

The default Object.equals() implementation behaves like reference equality.
When you override equals(), you should also override hashCode().

Because collections such as HashMap and HashSet use hashCode() and equals() to identify 
keys and duplicates.

### getClass()

Returns the actual runtime class of an object.

```java
Animal animal = new Dog(); //reference type is Animal, but the actual object is Dog
System.out.println(animal.getClass()); //class Dog
```

### clone() 

Performs a shallow copy of an object. But generally its alternatives like copy constructors
or factory methods are often preferred.

### wait(), notify() and notifyAll()

These methods are used for coordination between threads. 

- wait() releases the object's monitor and suspends the calling thread.
- notify() wakes one thread waiting on that object's monitor.
- notifyAll() wakes all threads waiting on that object's monitor.

```java
// these methods must be called while holding the monitor of the object
synchronized (lock) {
    lock.wait();
}
```