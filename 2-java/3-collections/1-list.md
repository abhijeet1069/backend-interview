# List

List is an interface in the Java Collections framework.

It represents an ordered collection of elements.

Its important characteristics are:
- Maintains insertion order
- Allows duplicate elements
- Supports index based access
- Allows null elements in implementaions such as ArrayList
- Supports insertion, replacement and removal at specific positions

## List Hierarchy

Iterable -> Collection -> List -> ArrayList

```java
List<String> names = new ArrayList<>();
```

List defines the contract, ArrayList provides the implementation.
This is called programming to an interface. You can change the implementation without
changing most of the code that uses the list.

## add()

```java
List<String> names = new ArrayList<>();

names.add("John"); //adds elements to the end
names.add("Alex");
names.add("Peter");

names.add(1, "Sam"); //adds element to a specific index
```

## get()

```java
//indexing starts at 0
String name = names.get(1); //returnd element at index 1
```

## set()

```java
//replaces the existing element, does not increase the list size
names.set(1, "David");
```

## remove()

```java
List<Integer> numbers =
    new ArrayList<>(List.of(10, 20, 30));

//remove(int index)
numbers.remove(1); //removes element at index 1, which is 20

//remove(Object o)
numbers.remove(Integer.valueOf(10)); //removes actual integer value 10
```