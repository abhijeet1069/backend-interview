# Core Java 1

## Variables

A variable is a named storage location that holds a value.

### Scope of variables

* Local variable - Declared inside a method or block, lifetime during the execution 
                    of the block.
* Instance variable - Declared inside a class outside methods, lifetime associated
                    with an object
* Static variable - Declared inside a class with static, lifetime associated with
                    the class

```java
class Employee {

    static String company = "Servion"; // Static variable

    String name;                       // Instance variable

    void display() {
        int age = 25;                  // Local variable
    }
}
```

## Data types

In Java, data types specify the different sizes and types of values that can be stored in variables. 
Java is a statically-typed language, meaning every variable must be declared with its data type before 
it can be used.

### Primitive types

Store simple values directly.

* byte - 8 bits ( byte x = 10;)
* short - 16 bits ( short x = 100;)
* int - 32 bits ( int x = 1000;)
* long - 64 bits ( long x = 100000L;)
* float - 32 bits ( float x = 10.5f;)
* double - 64 bits ( double x = 10.5; )
* char - 16 bits ( char x = 'A'; )
* boolean - JVM dependent representation ( boolean x = true; )

```java
int a = 10;
// here a,b are independent variables
int b = a; // In primitive types, value of a is copied

b = 20;

System.out.println(a); // 10
System.out.println(b); // 20
```

### Reference types

Hold references to objects.

* String
* Arrays
* Classes
* Interfaces
* Enums

```java
class Employee {
    String name;
}

Employee e1 = new Employee();
e1.name = "Alice";

// both variables hold references to the same object.
Employee e2 = e1;

e2.name = "Bob";

System.out.println(e1.name); // Bob
System.out.println(e2.name); // Bob
```

> Java passes reference by value, not the object by reference.

```java
/**
 * com.example.app.Employee@4aa298b7
com.example.app.Employee@7d4991ad
Alice com.example.app.Employee@4aa298b7
*/

public class App {

    static void change(Employee e) {
        System.out.println(e);
        e = new Employee();
        System.out.println(e);
        e.name = "Bob";
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Alice";
        change(emp);
        System.out.println(emp.name + " " + emp);
    }
}

class Employee {
    String name;
}

```

## Class

A class is a programmer defined type that defines the state and behavior that its objects will have.

* State : represented by fields
* Behavior : represented by methods

(A type defines the set of values an expression can represent and the operations that can be performed on those values.)

- A class can be a supertype of another class.
- An interface can be a supertype of a class.
- An interface can also be a supertype of another interface.

## Objects

An object is a concrete entity created at runtime that has identity, state and behavior.

## Constructor

A constructor initializes an object when it is created.

```java
/**
 * 
- The object is allocated on the heap.
- The local reference variable car1 lives in the method's stack frame.
- The reference stored in car1 points to the object.
 * 
*/
Car car1 = new Car("Toyota", 50);

```

## this

In Java, this is a reference to the current object - the object whose instance method or
constructor is currently executing.

### accessing instance variables

```java
public class Employee {
    String name;

    void setName(String name) {
        this.name = name; //assigning parameter value to instance variable
    }
}
```

### calling another instance method

```java
public class Calculator {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void calculate() {
        this.add(10, 20); //using this to invoke another method of same object
    }
}
```

### constructor chaining using this

```java
public class Employee {

    String name;
    int age;

    Employee() {
        this("Unknown", 0); //invokes the parameterized constructor
    }

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

### passing the current object as an argument

```java
/*
Output:
Registering...
Employee registration complete

A callback is essentially a mechanism where you give another component something it can invoke later when a particular 
event or condition occurs.
 * **/

interface RegistrationCallback{
	void onRegistrationComplete();
}

class Employee implements RegistrationCallback{

	@Override
	public void onRegistrationComplete() {
		System.out.println("Employee registration complete");
	}
	
	void register() {
		Registry.add(this); //current object is the argument here
	}
}

class Registry{
	static void add(RegistrationCallback callback) {
		System.out.println("Registering...");
		callback.onRegistrationComplete();
	}
}

public class App 
{
    public static void main( String[] args )
    {
        Employee alice = new Employee();
        Registry.add(alice);
    }
}
```

### returning the current object

```java

public class Post {
	private final String title;
	private final String text;
	private final String category;
	
	Post(Builder builder){
		this.title = builder.title;
        this.text = builder.text;
        this.category = builder.category;
	}
	
	public static class Builder {
        private String title;
        private String text;
        private String category;

        public Builder title(String title) {
            this.title = title;
            return this; //returns current object
        }

        public Builder text(String text) {
            this.text = text;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Post build() {
            return new Post(this);
        }
    }

	@Override
	public String toString() {
		return "Post [title=" + title + ", text=" + text + ", category=" + category + "]";
	}
}

public class App 
{
    public static void main( String[] args )
    {
    	Post post = new Post.Builder()
    			.title("Hello")
    			.text("Hello World!")
    			.category("new")
    			.build();
    	// Post [title=Hello, text=Hello World!, category=new]
    	System.out.println(post);
    }
}

```

## static

In Java, static means a member belongs to the class itself, rather than to each individual object.

In Java, a top-level (outer) class cannot be declared static because there is no enclosing class for it to belong to.

### static fields hold class-wide data

```java
class Counter {
    static int total = 0; // shared by all Counter objects
    int value = 0;        // separate for each object

    Counter() {
        total++;
        value++;
    }
}

Counter a = new Counter();
Counter b = new Counter();

System.out.println(Counter.total); // 2
System.out.println(a.value);       // 1
System.out.println(b.value);       // 1

```

### static methods can be called without creating an object

```java
class MathUtil {
    static int square(int n) {
        return n * n;
    }
}

//main class
int result = MathUtil.square(5);

// static methods can't directly access instance variables
class Employee {
    String name;

    static void display() {
        System.out.println(name); // Compilation error
    }
}

// they can access instance members through an explicitly supplied object
static void display(Employee e) {
    System.out.println(e.name);
}

//satic methods cannot use this
class Test {

    static void display() {
        System.out.println(this); // Compilation error
    }
}
```

### static initializr blocks run once when the class is initialized

```java
// Hello World 1
// Hello World 2
// Bye World

public class StaticBlock {
	
	static {
		System.out.println("Hello World 1");
	}
	
	static {
		System.out.println("Hello World 2");
	}
	
	static void bye() {
		System.out.println("Bye World");
	}
	
	public static void main(String[] args) {
		bye();
	}
}
```

### static nested classes can be created without an instance of outer class

```java
public class OuterClass {
	static {
		System.out.println("1. Outerclass static block executes");
		NestedClass.sayHello();
	}
	
	public static class NestedClass{
		static {
			System.out.println("2. NestedClass static block executed");
		}
		
		public static void sayHello() {
			System.out.println("3. Hello from nested class");
		}
	}
}

// 2. NestedClass static block executed
// 3. Hello from nested class
public class Main {
	public static void main(String[] args) {
		NestedClass.sayHello();
	}
}
```

## final

In Java, the final keyword is used to restrict modification. It can be applied to variables,
methods and classes.

### final variable

final variable cannot be reassigned.

```java
final int MAX_SIZE = 100;
// MAX_SIZE = 200; // Compilation error

//with objects, prevents changing the reference, not modifying the object it points to
final StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");       // Allowed
// sb = new StringBuilder(); // Not allowed
```

### final method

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

### final class

A final class cannot be extended.

```java
final class Vehicle {
}

// Compilation error
// class Car extends Vehicle {}
```

### Blank final variables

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

### static final

Commonly used for constants.

```java
class MathConstants {
    static final double PI = 3.141592653589793;
}
```