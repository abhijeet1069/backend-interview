# Interface

An interface defines a contract that implementing classes must fulfill.

```java
interface Payment {
    void pay(double amount);
}

class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying through UPI");
    }
}

class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying through Card");
    }
}

//polymorphism
Payment payment = new UpiPayment();
payment.pay(1000);
```

## A class can 