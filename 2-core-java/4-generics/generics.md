# Generics

Java generics helps to write classes, interfaces and methods that work with different
data types while maintaining compile time type safety.

They maintain relationship between types.

```java
class Box {
    private Object value;

    public void set(Object value) {
        this.value = value;
    }

    public Object get() {
        return value;
    }
}

// will compile but will throw a class cast exception
box.set(100);
String value = (String) box.get();
```

## Basic generic type parameter <T>

Use when you want to write reusable code that works with different types while preserving
type information.

```java
class Box<T> {

    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

Box<String> box1 = new Box<>();
Box<Integer> box2 = new Box<>();
```

### Naming conventions

- T : Type
- E : Element
- K : Key
- V : Value
- N : Number
- R : Return type

## Generic methods

A method can declare its own type parameter, independently of the enclosing class.

```java
public class Main {
	
	public static <T,U> void printPair(T first, U second) {
		System.out.println(first);
		System.out.println(second);
	}
	
	public static void main(String[] args) {
		printPair("Age",25); //both are allowed
		printPair(25,25); // allowed
	}
}
```

## Bounded types

In Java, bounded type parameters allow you to restrict the types that can be used as
generic arguments.

```java
// read as, Give me any type T that is compatible with CharSequence
<T extends CharSequence> void print(T value)
```