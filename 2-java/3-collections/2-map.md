# Map

A map stores key-value pairs where each key maps to at most one value.

- Unique keys : Inserting an existing key overwrites its previous values. Duplicate
                values are allowed.
- Collection views : A Map isn't iterable directly; you iterate over keySet(), values()
                or entrySet()
- Key Contract : Custom key classes must properly implement both equals() and hashCode()
                (or a Comparator/Comparable for sorted maps) so lookups and ordering behave
                predicatbly.

Common Map implementions
- HashMap
    - No ordering, as its hash-based
    - 1 null key, multiple null values
    - Fast average O(1) lookup/insert; not thread safe

- LinkedHashMap
    - Insertion order preserved
    - 1 null key, multiple null values
    - Adds a doubly-linked list over a hash table

- TreeMap
    - Sorted by key (Comparable or Comparator)
    - No null keys, allows null values
    - Red-black tree with O(log n) operations and range views

- EnumMap
    - Enum declaration order
    - No null keys; allows null values
    - Compact array-backed map specifically for Enum keys—very fast and memory-efficient.

- ConcurrentHashMap
    - No ordering
    - Neither null keys nor null values
    - Thread safe concurrent map

## HashMap

```java
Map<String,Integer> scores = new HashMap<>();
		
// Insert/Update
scores.put("Alice", 90); // {Alice=90}
scores.put("Bob", 85); // {Alice=90, Bob=85}
scores.put("Alice", 95); //{Alice=95, Bob=85}
scores.putIfAbsent("Bob", 100); // {Bob=85, Alice=95}
		
// Read safely
int aliceScore = scores.get("Alice"); //95
int charlieScore = scores.getOrDefault("Charlie", 0); //0
		
// Check and remove
boolean hasBob = scores.containsKey("Bob"); //true
scores.remove("Bob"); // {Bob=85}
```
## internal implementation

Internally, HashMap maintains an array of buckets.
Each bucket can hold a node containing a key, value, hash and reference to next node.

```java
static class Node<K,V> implements Map.Entry<K,V> {

    final int hash;
    final K key;
    V value;

    Node<K,V> next;

    Node(int hash, K key, V value, Node<K,V> next) {
        this.hash = hash;
        this.key = key;
        this.value = value;
        this.next = next;
    }
}

static final int hash(Object key) {
    int h;

    return (key == null) ? 0 :
        (h = key.hashCode()) ^ (h >>> 16); //hash-spreading
}

if (existing.hash == hash &&
    (existing.key == key ||
     key.equals(existing.key))) {

    existing.value = newValue; //value with same hash overwrites 
}
```
When the number of entries exceeds the threshold, HashMap increases its capacity.

Treeification is the process of converting a linked list of HashMap entries into a Red-Black 
Tree when too many entries accumulate in the same bucket.

During resizing, if a tree bin becomes sufficiently small, HashMap can convert it back into a 
linked list. This is called untreeification.

## LinkedHashMap

LinkedHashMap is a HashMap implementation that maintains the insertion order of its entries.

It combines two useful properties:
- Fast lookup using hashing
- Predictable iteration order using a linked list

```java
Map<Integer, String> map = new LinkedHashMap<>();

map.put(3, "Charlie");
map.put(1, "Alice");
map.put(2, "Bob");

// {3=Charlie, 1=Alice, 2=Bob} //insertion order is preserved
System.out.println(map);
```

### internal implementation

A LinkedHashMap combines:
- Hash table (like HashMap)
- Doubly linked list (to maintain ordering)

```java
static class Entry<K,V> extends HashMap.Node<K,V> {
    Entry<K,V> before;
    Entry<K,V> after;
}
```

![Linked HashMap implementation](./res/linkedHmap.jpg)

## TreeMap

TreeMap is a Java implmentation of the NavigableMap interface, backed by a Red-Black tree.

```java
Map<Integer,String> map = new TreeMap<>();
map.put(30, "Sam");
map.put(10, "Harry");
map.put(20, "Snehal");
//{10=Harry, 20=Snehal, 30=Sam}
System.out.println(map);
```
