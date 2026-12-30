# static

In Java, static means a member belongs to the class itself, rather than to each individual object.

In Java, a top-level (outer) class cannot be declared static because there is no enclosing class 
for it to belong to.

## static fields hold class-wide data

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

## static methods can be called without creating an object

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

## static initializr blocks run once when the class is initialized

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

## static nested classes can be created without an instance of outer class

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