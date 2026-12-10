# Java Strings

## String immutability

A String is immutable: once created, its character content cannot be changed.

```java
String a = "Java";              // String literal

// Explicit object creation, here new memory is allocated for b
String b = new String("Java");  

final String s = "Hello"; //neither content changes nor the reference
```

## String pool

The String pool is a special area of JVM memory where Java maintains canonical String 
instances.

## == vs .equals()

== compares object references(identity)
.equals() compares String content

```java
String a = new String("Spring");
String b = new String("Spring");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true

"SUCCESS".equals(input); //safer pattern

```

## StringBuilder

Strings are immutable. Repeated concatenation can create many temporary String objects.
Consider StringBuilder.

```java
StringBuilder sb = new StringBuilder(50);

System.out.println(sb.length());   // 0
System.out.println(sb.capacity()); // 50
/**
Method	        Purpose
append()	    Add content at the end
insert()	    Insert content at an index
delete()	    Remove a range
deleteCharAt()	Remove one character
replace()	    Replace a range
reverse()	    Reverse contents
charAt()	    Read a character
setCharAt()	    Modify a character
length()	    Current character count
capacity()	    Current buffer capacity
toString()  	Produce an immutable String
**/
```

## StringBuffer

StringBuffer is similar to StringBuilder, but its methods are synchronized.