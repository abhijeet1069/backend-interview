# Java exception handling

An exception is an event that interrupts the normal flow of program execution.

Examples:

- Dividing a number by zero
- Accessing an invalid array index
- Reading a file that does not exist
- Establishing a database connection that fails

Java provides an exception handling mechanism to deal with runtime failures without
abruptly terminating the application.

## Exception hierarchy

All throwable conditions originate from Throwable.

- Throwable: Root class of Java's exception handling mechanism
- Error : Serious problems generally outside application level recovery
- Exception : Conditions applications may want to handle

```text
                 Object
                    |
                Throwable
                /       \
             Error     Exception
                         |
                  RuntimeException
```

## Checked Exceptions

Checked exceptions are exceptions that the compiler required you to handle or declare.
They are checked at compile time.

Examples:

- IOException
- SQLException
- ClassNotFoundException
- FileNotFoundException
- InterruptedException

```java
//compilation error, as FileReader may throw FileNotFoundException
public void readFile() {
    FileReader reader = new FileReader("data.txt");
}

//handle using try-catch
public void readFile() {
    try {
        FileReader reader = new FileReader("data.txt");
    } catch (FileNotFoundException e) {
        System.out.println(e.getMessage());
    }
}

// declare using throws
// responsibility of handling the exception is passed to the caller
public void readFile() throws FileNotFoundException {
    FileReader reader = new FileReader("data.txt");
}
```

## Unchecked exceptions

Unchecked exceptions are not enforced by the compiler.
They are a subclass of RuntimeException

Examples:

- NullPointerException
- ArithmeticException
- ArrayIndexOutOfBoundsException
- IllegalArgumentException
- ClassCastException
- NumberFormatException

```java
//compiles but throws ArithmeticException at runtime
public void calculate() {
    int result = 10 / 0;
}

//throws NullPointerException
String name = null;
System.out.println(name.length());
```

Unchecked exceptions commonly indicate:

- Programming mistake
- Invalid assumptions
- Incorrect arguments
- Violations of application invariants

The compiler does not force every caller to handle these scenarios

## Error vs Exception

Both Error and Exception extend Throwable

### Error

Error represent serious JVM or runtime environment problems
Are not recoverable and are generally no caught

Examples

- OutOfMemoryError
- StackOverflowError
- NoClassDefFoundError
- VirtualMachineError

These are generally not intended to be caught and handled by ordinary application code

### Exception

Exception represent conditions that an application may reasonably handle

- IOException
- SQLEcxeption
- IllegalArgumentException

## try / catch / finally

Java provides three important blocks for exception handling.

### try

Contains code that might not throw an exception

### catch

Handles an exception thrown from the associated try block

### finally

Contains cleanup code that normally executes whether an exception occurs or not
Avoid returning from finally because it can override an earlier return value or 
suppress an exception.

```java
try {
    int result = 10 / 0;
    System.out.println(result);

} catch (ArithmeticException e) {
    System.out.println("Division by zero");

} finally {
    System.out.println("Cleanup executed");
}
```

## Try-with-resources

Try-with-resources was introduced in Java 7
It automatically closes resources after the try block completes Useful for resources
implementing AutoCloseable

The resource is automatically closed when execution leaves the try block

Examples

- FileInputStream
- BufferedReader
- Connection
- Statement
- ResultSet

```java
//without try with resources
BufferedReader reader = null;

try {
    reader = new BufferedReader(
        new FileReader("data.txt")
    );

    System.out.println(reader.readLine());

} catch (IOException e) {
    e.printStackTrace();

} finally {
    if (reader != null) {
        try {
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

```java
//with try with resources
try (BufferedReader reader =
         new BufferedReader(new FileReader("data.txt"))) {

    System.out.println(reader.readLine());

} catch (IOException e) {
    e.printStackTrace();
}
```

## Custom Exceptions

Java allows you to define your own exception classes. Useful for application specific
failures.

Examples:

- UserNotFoundException
- InsufficientBalanceException
- InvalidAccountException
- PaymentFailedException

```java
//custom checked exception

class UserNotFoundException extends Exception {

    public UserNotFoundException(String message) {
        super(message);
    }
}

//use
public User findUser(int id)
        throws UserNotFoundException {

    if (id <= 0) {
        throw new UserNotFoundException(
            "Invalid user ID"
        );
    }

    return new User();
}
```

```java
//custom unchecked exception
class InsufficientBalanceException
        extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

//use
public void withdraw(double balance, double amount) {

    if (amount > balance) {
        throw new InsufficientBalanceException(
            "Insufficient balance"
        );
    }
}
```

## throw vs throws

```java
//throw an exception
throw new IllegalArgumentException("Invalid input");

// Used in method declaration to indicate that an exception may propagate
// to the caller
public void readFile() throws IOException {
    // File operations
}
```

## Best practices

1. Never swallow exceptions silently
2. Avoid catching Exception or Throwable without a good reason
3. Use try-with-resources for resource management
4. Don't use exceptions for normal program flow
5. Preserve the original exception when wrapping another exception
6. Include meaningful messages in custom exceptions
7. Don't expose sensitive information in exception messages returned to clients
8. Avoid catching an exception only to log it and rethrow it, as it creates 
duplicate logs
9. Choose checked vs unchecked exceptions based on the API contract and recovery
expectations, not merely by habit.