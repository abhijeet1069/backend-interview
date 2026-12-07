# Interface

## As a contract

An interface establishes a common contract.

```java
interface Payment {
    void pay(double amount);
}

class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("UPI payment");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Card payment");
    }
}
```

## For polymorphism

We can write code that works with different implementations.

```java
void processPayment(Payment payment) {
    payment.pay(1000);
}

// The method doesen't care which payment implementation it receives,
// thus avoiding coupling to a particular implmentation
processPayment(new UpiPayment());
processPayment(new CardPayment());
```

## For dependency injection

Instead of depending on a concrete class, depend on an interface.

```java
class OrderService {

    private final Payment payment;

    OrderService(Payment payment) {
        this.payment = payment;
    }

    void placeOrder() {
        payment.pay(1000);
    }
}
```

## For multiple inheritance of type

An object can have multiple capabilities without inheriting multiple classes

```java
//not allowed
class MyClass extends ClassA, ClassB {

}

class MyPrinter implements Printable, Scannable, Faxable {

}

interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

interface Faxable {
    void fax();
}
```

## For strategy pattern

Interfaces allow us to change algorithms without changing the calling code.

```java
interface SortingStrategy {
    void sort(int[] array);
}

// application can choose sorting strategy at runtime
class QuickSort implements SortingStrategy {
    public void sort(int[] array) {
        // Quick sort implementation
    }
}

class MergeSort implements SortingStrategy {
    public void sort(int[] array) {
        // Merge sort implementation
    }
}
```

## For callbacks and event handling

An interface can define a callback that another component invokes when an operation
completes or an event occurs.

```java
// a component can accept this interface and invoke onComplete() when its work finishes
// used in asynchronous programming and event-driven systems
interface CompletionListener {
    void onComplete();
}
```

## For functional programming

Functional interfaces allow us to pass behaviour as an argument
Java's Predicate, Function, Consumer and Supplier follow this idea

```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

Calculator addition = (a, b) -> a + b;
Calculator multiplication = (a, b) -> a * b;
```