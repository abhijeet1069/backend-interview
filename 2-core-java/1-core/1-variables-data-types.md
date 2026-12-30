# Variables and Data types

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

Reference types hold references to objects.

* String
* Arrays
* Classes
* Interfaces
* Enums

```java
class Employee{
	String name;
}

class Main {
	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.name = "Alice";
		Employee e2 = e1; //e1, e2 hold reference to same object
		e2.name = "Bob";
		
		System.out.println(e1.name); //Bob
		System.out.println(e2.name); //Bob
	}
}
```