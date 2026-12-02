# this

In Java, this is a reference to the current object - the object whose instance method or
constructor is currently executing.

## accessing instance variables

```java
public class Employee {
    String name;

    void setName(String name) {
        this.name = name; //assigning parameter value to instance variable
    }
}
```

## calling another instance method

```java
public class Calculator {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void calculate() {
        this.add(10, 20); //using this to invoke another method of same object
    }
}
```

## constructor chaining using this

```java
public class Employee {

    String name;
    int age;

    Employee() {
        this("Unknown", 0); //invokes the parameterized constructor
    }

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

## passing the current object as an argument

```java
/*
Output:
Registering...
Employee registration complete

A callback is essentially a mechanism where you give another component something it can 
invoke later when a particular event or condition occurs.
 * **/

interface RegistrationCallback{
	void onRegistrationComplete();
}

class Employee implements RegistrationCallback{

	@Override
	public void onRegistrationComplete() {
		System.out.println("Employee registration complete");
	}
	
	void register() {
		Registry.add(this); //current object is the argument here
	}
}

class Registry{
	static void add(RegistrationCallback callback) {
		System.out.println("Registering...");
		callback.onRegistrationComplete();
	}
}

public class App 
{
    public static void main( String[] args )
    {
        Employee alice = new Employee();
        Registry.add(alice);
    }
}
```

## returning the current object

```java

public class Post {
	private final String title;
	private final String text;
	private final String category;
	
	Post(Builder builder){
		this.title = builder.title;
        this.text = builder.text;
        this.category = builder.category;
	}
	
	public static class Builder {
        private String title;
        private String text;
        private String category;

        public Builder title(String title) {
            this.title = title;
            return this; //returns current object
        }

        public Builder text(String text) {
            this.text = text;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Post build() {
            return new Post(this);
        }
    }

	@Override
	public String toString() {
		return "Post [title=" + title + ", text=" + text + ", category=" + category + "]";
	}
}

public class App 
{
    public static void main( String[] args )
    {
    	Post post = new Post.Builder()
    			.title("Hello")
    			.text("Hello World!")
    			.category("new")
    			.build();
    	// Post [title=Hello, text=Hello World!, category=new]
    	System.out.println(post);
    }
}

```