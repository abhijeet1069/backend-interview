# Abstract classes

Abstract classes are useful when you have closely related classes that share a common state
and behavior, but also have some behaviour that must be implemented differently.

Think of abstract class as a partially implemented blueprint.

```java
abstract class Employee {

    protected String name;
    protected int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    void displayDetails() {
        System.out.println(name + " " + employeeId);
    }

    abstract void work(); //this is not mandatory
}

class Developer extends Employee {

    Developer(String name, int id) {
        super(name, id);
    }

    @Override
    void work() {
        System.out.println("Writing code");
    }
}

class Manager extends Employee {

    Manager(String name, int id) { //a constructor is mandatory
        super(name, id);
    }

    @Override
    void work() {
        System.out.println("Managing team");
    }
}

//Output : Satyam 20232
public class Main{
	public static void main(String[] args) {
		Employee emp = new Developer("Satyam",20232);
		emp.displayDetails();
	}
}
```