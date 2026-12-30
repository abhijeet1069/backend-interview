# Access modifiers

In Java, access modifiers control the visibility and accessibility of classes

## private

Accessible only within the declaring class

```java
class Employee {
    //outside the class neither salary nor calculateSalary() can be accessed
    private int salary = 50000;
    
    private void calculateSalary() { 
        System.out.println(salary);
    }

    void display() {
        calculateSalary(); // Allowed
    }
}
```

## default (package-private)

When you don't specify an access modifier, Java uses default access

```java
class Employee {
    int salary = 50000;

    void display() {
        System.out.println(salary);
    }
}

// Another class in the same package
class Test {
    void test() {
        Employee e = new Employee();
        System.out.println(e.salary); // Allowed
    }
}
```

## protected

Accessible
- Within same package
- In subclasses, even if they are in different packages

```java
package company;

public class Employee {
    protected int salary = 50000;
}

package other;

import company.Employee;

class Manager extends Employee {
    void display() {
        System.out.println(salary); // Allowed
    }
}
```

## public

Accessible from anywhere, provided the declaring class itself is accessible.

```java
public class Employee {
    public int salary = 50000;

    public void display() {
        System.out.println(salary);
    }
}
```

## Important rules

- You cannot make a top-level class private or protected
- An overriding method can maintain or widen visibility, but cannot reduce it
- Constructors can have all four access modifiers