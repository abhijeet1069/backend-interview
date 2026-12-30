# OOPS

OOPs (or OOP) stands for Object-Oriented Programming (or Object-Oriented Programming System), 
a way of organizing code around objects that bundle data and actions together. 

## Encapsulation

Encapsulation means bundling data and methods that operate on that data together, while controlling
access to the internal state.

```java
class BankAccount {
    private double balance; //protect internal state and expose controlled operatons

    public void deposit(double amount) { //controlled operation, no one can deposit negative balance
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() { //controlled operation, always performs a read
        return balance;
    }
}
```

## Inheritance

Inheritance allows one class to acquire and extend the properties and behaviors of another class.

```java
class Employee {
    String name;

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee { // reuse and specialize behavior through an is-a relationship
    void writeCode() {
        System.out.println("Writing code");
    }
}

Developer developer = new Developer();

developer.name = "John";
developer.work(); //can access parent's method
developer.writeCode(); //can access its own method
```

## Polymorphism

Polymorphism means one interface, multiple implementations.

```java
class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {
    @Override
    void work() {
        System.out.println("Developer is writing code");
    }
}

class Manager extends Employee {
    @Override
    void work() {
        System.out.println("Manager is managing the team");
    }
}

//Both variables have the reference type Employee, but the actual method executed depends on 
// the runtime object.
// This is called runtime polymorphism (dynamic method dispatch).

Employee e1 = new Developer();
Employee e2 = new Manager();

e1.work();
e2.work();
```

## Abstraction

Abstraction is about exposing essential operations and hiding implementation complexity.

```java
interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using credit card: " + amount);
    }
}

class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}
// The calling code only knows about the Payment interface. 
// It doesn't need to know how UPI payment is implemented.
// The key idea: Separate what an object does from how it does it.
Payment payment = new UpiPayment();
payment.pay(1000);
```