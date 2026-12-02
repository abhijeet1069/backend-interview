# Classes and Objects

## Class

A class is a programmer defined type that defines the state and behavior that its objects will have.

* State : represented by fields
* Behavior : represented by methods

(A type defines the set of values an expression can represent and the operations that can be performed on those values.)

- A class can be a supertype of another class.
- An interface can be a supertype of a class.
- An interface can also be a supertype of another interface.

## Objects

An object is a concrete entity created at runtime that has identity, state and behavior.

## Constructor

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