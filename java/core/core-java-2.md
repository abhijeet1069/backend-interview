# Core Java 2

## Access modifiers

In Java, access modifiers control the visibility and accessibility of classes

### private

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

### default (package-private)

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

### protected

### public