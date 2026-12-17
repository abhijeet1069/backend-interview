# List

- List is an interface that defines a contract
- ArrayList is a resizable array implementation of that contract
- LinkedList is a doubly linked-list implementation of that contract

## ArrayList

ArrayList is a dynamically resizable array backed by an internal array

```java
//adding
List<Integer> list = new ArrayList<>();
list.add(10); //[10]
// list.add(2,20); //index out of bounds exception
list.add(1,20); //[10,20]
list.addAll(List.of(30,40)); //[10,20,30,40]

//accessing
int value = list.get(0);
int size = list.size();

// Updating
list.set(0, 100);

// Searching
boolean exists = list.contains(20);
int index = list.indexOf(30);

// Removing
list.remove(0);                   // By index
list.remove(Integer.valueOf(20)); // By object

// Iteration
for (int x : list) {
    System.out.println(x);
}

// Sorting
list.sort(Integer::compareTo);

// Clearing
list.clear();
```

## LinkedList

A doubly linked list consisting of inidividual nodes connected through references.