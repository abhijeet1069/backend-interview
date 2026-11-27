# Core Java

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

A class defines the state and behavior that its objects will have.

* State : represented by fields
* Behavior : represented by methods

## Objects

An object is a runtime instance of a class.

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