# Set

Set does not allow duplicate elements

- Ordering depends on the implementation.
- Uniqueness is determined using equals() and, for hash-based sets, hashCode().

```java
public interface Set<E> extends Collection<E>
```

```java
Set<String> names = new HashSet<>();

names.add("Alice");
names.add("Bob");
names.add("Alice"); //second insertion has no effect

System.out.println(names.size()); // 2
```

## HashSet

HashSet uses hashing internally to store unique elements, and does not guanrantee
insertion order. 

```java
Set<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

System.out.println(numbers.contains(20)); // true
numbers.remove(20);
```

```java
//internally hashset implementation looks something like below
private transient HashMap<E, Object> map;
private static final Object PRESENT = new Object();

set.add("Alice"); //when you do something like this
map.put("Alice",PRESENT) //element is the key, and dummy object is the value

set.add("Alice");
set.add("Alice"); //"Alice" hashcode is calculated and if an equal element already exists
                // then don't insert another one.
```

## LinkedHashSet

LinkedHashSet has HashSet like performance while maintaining insertion order.

How does it work internally?
It uses a LinkedHashMap internally.

LinkedHashMap combines:
- Hash table for efficient lookup.
- Doubly linked list to maintain iteration order.

```java
Set<Integer> numbers = new LinkedHashSet<>();

numbers.add(30);
numbers.add(10);
numbers.add(20);
numbers.add(10);

System.out.println(numbers); //[30, 10, 20]
```

## TreeSet

TreeSet is a Java implementation of the NavigableSet interface, backed internally by a TreeMap.

It stores unique elements in sorted order, using a Red-Black Tree.

1. No duplicate elements.
2. Elements are always maintained in sorted order.