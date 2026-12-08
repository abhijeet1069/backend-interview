# Java Strings

```java
// internal representation of String in Java
private final byte[] value;
```

## String basics

- A String represents a sequence of characters.
- Its a class in java.lang, so you don't need to import it.
- Strings are objects, not primitive types.
- A string is immutable, once created, its contents cannot change

```java
String a = "Java";              // String literal
String b = new String("Java");  // Explicit object creation, here new memory is allocated for b

final String s = "Hello"; //neither content changes nor the reference
```

## String pool

The String pool is a special pool of String instances maintained by the JVM.