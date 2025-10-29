// Program 7: Exception Handling

// Custom exception class
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    // Method that throws custom exception
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance. Available: $" + balance + ", Requested: $" + amount
            );
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Amount: $" + amount);
        System.out.println("Remaining balance: $" + balance);
    }
    
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        System.out.println("Deposit successful. Amount: $" + amount);
        System.out.println("New balance: $" + balance);
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }
}

class Student {
    private String name;
    private int age;
    
    public Student(String name, int age) throws InvalidAgeException {
        this.name = name;
        setAge(age); // This will validate age
    }
    
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0 and 150. Provided: " + age);
        }
        this.age = age;
    }
    
    public void displayInfo() {
        System.out.println("Student: " + name + ", Age: " + age);
    }
}

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        System.out.println("=== EXCEPTION HANDLING DEMONSTRATION ===\n");
        
        // 1. Try-Catch-Finally with built-in exceptions
        System.out.println("1. Handling ArithmeticException:");
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
            System.out.println("Exception message: " + e.getMessage());
        } finally {
            System.out.println("Finally block: This always executes");
        }
        System.out.println();
        
        // 2. Handling ArrayIndexOutOfBoundsException
        System.out.println("2. Handling ArrayIndexOutOfBoundsException:");
        try {
            int[] numbers = {1, 2, 3, 4, 5};
            System.out.println("Array length: " + numbers.length);
            System.out.println("Trying to access index 10...");
            System.out.println("Value: " + numbers[10]); // This will throw exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds!");
            System.out.println("Exception message: " + e.getMessage());
        }
        System.out.println();
        
        // 3. Handling NumberFormatException
        System.out.println("3. Handling NumberFormatException:");
        try {
            String invalidNumber = "abc123";
            int number = Integer.parseInt(invalidNumber); // This will throw exception
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format!");
            System.out.println("Exception message: " + e.getMessage());
        }
        System.out.println();
        
        // 4. Multiple catch blocks
        System.out.println("4. Multiple catch blocks:");
        try {
            String str = null;
            System.out.println("String length: " + str.length()); // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Error: Null pointer exception occurred!");
        } catch (Exception e) {
            System.out.println("Error: General exception occurred!");
        }
        System.out.println();
        
        // 5. Custom exceptions with BankAccount
        System.out.println("5. Custom Exception - InsufficientBalanceException:");
        BankAccount account = new BankAccount("12345", "John Doe", 1000.0);
        account.displayAccountInfo();
        
        try {
            account.withdraw(500.0); // This should work
            System.out.println();
            account.withdraw(600.0); // This should throw custom exception
        } catch (InsufficientBalanceException e) {
            System.out.println("Banking Error: " + e.getMessage());
        }
        System.out.println();
        
        // 6. Exception with IllegalArgumentException
        System.out.println("6. Handling IllegalArgumentException:");
        try {
            account.deposit(-100.0); // This will throw IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
        
        // 7. Custom exception with Student class
        System.out.println("7. Custom Exception - InvalidAgeException:");
        try {
            Student student1 = new Student("Alice", 20);
            student1.displayInfo();
            
            Student student2 = new Student("Bob", -5); // This will throw exception
            student2.displayInfo();
        } catch (InvalidAgeException e) {
            System.out.println("Student Error: " + e.getMessage());
        }
        
        try {
            Student student3 = new Student("Charlie", 200); // This will also throw exception
            student3.displayInfo();
        } catch (InvalidAgeException e) {
            System.out.println("Student Error: " + e.getMessage());
        }
        System.out.println();
        
        // 8. Nested try-catch
        System.out.println("8. Nested try-catch:");
        try {
            System.out.println("Outer try block");
            try {
                System.out.println("Inner try block");
                int result = 10 / 0; // ArithmeticException
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: Arithmetic exception handled");
                throw new RuntimeException("Re-throwing as RuntimeException");
            }
        } catch (RuntimeException e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
        System.out.println();
        
        // 9. Method that throws exception
        System.out.println("9. Method that throws exception:");
        try {
            divide(10, 2);
            divide(10, 0); // This will throw exception
        } catch (ArithmeticException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }
    }
    
    // Method that throws exception
    public static double divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        double result = (double) a / b;
        System.out.println(a + " / " + b + " = " + result);
        return result;
    }
}

// ================================================================

// Program 8: Multithreading

// Method 1: Extending Thread class
class NumberPrinter extends Thread {
    private String threadName;
    private int start;
    private int end;
    
    public NumberPrinter(String threadName, int start, int end) {
        this.threadName = threadName;
        this.start = start;
        this.end = end;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " started");
        for (int i = start; i <= end; i++) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(500); // Sleep for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted");
                return;
            }
        }
        System.out.println(threadName + " finished");
    }
}

// Method 2: Implementing Runnable interface
class EvenNumberPrinter implements Runnable {
    private String threadName;
    private int limit;
    
    public EvenNumberPrinter(String threadName, int limit) {
        this.threadName = threadName;
        this.limit = limit;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " started");
        for (int i = 2; i <= limit; i += 2) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted");
                return;
            }
        }
        System.out.println(threadName + " finished");
    }
}

// Shared resource for synchronization demonstration
class Counter {
    private int count = 0;
    
    // Synchronized method
    public synchronized void increment() {
        count++;
        System.out.println(Thread.currentThread().getName() + " incremented count to: " + count);
    }
    
    public synchronized int getCount() {
        return count;
    }
    
    // Non-synchronized method for comparison
    public void incrementUnsafe() {
        count++;
        System.out.println(Thread.currentThread().getName() + " incremented count to: " + count);
    }
}

// Thread for counter demonstration
class CounterThread extends Thread {
    private Counter counter;
    private boolean useSynchronized;
    
    public CounterThread(String name, Counter counter, boolean useSynchronized) {
        super(name);
        this.counter = counter;
        this.useSynchronized = useSynchronized;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            if (useSynchronized) {
                counter.increment();
            } else {
                counter.incrementUnsafe();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

// Producer-Consumer example
class SharedBuffer {
    private int buffer = -1;
    private boolean isEmpty = true;
    
    public synchronized void produce(int value) {
        while (!isEmpty) {
            try {
                wait(); // Wait until buffer is consumed
            } catch (InterruptedException e) {
                return;
            }
        }
        buffer = value;
        isEmpty = false;
        System.out.println("Produced: " + value);
        notify(); // Notify consumer
    }
    
    public synchronized int consume() {
        while (isEmpty) {
            try {
                wait(); // Wait until something is produced
            } catch (InterruptedException e) {
                return -1;
            }
        }
        int value = buffer;
        isEmpty = true;
        System.out.println("Consumed: " + value);
        notify(); // Notify producer
        return value;
    }
}

class Producer extends Thread {
    private SharedBuffer buffer;
    
    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.produce(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

class Consumer extends Thread {
    private SharedBuffer buffer;
    
    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.consume();
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        System.out.println("=== MULTITHREADING DEMONSTRATION ===\n");
        
        // 1. Creating threads by extending Thread class
        System.out.println("1. Creating threads by extending Thread class:");
        NumberPrinter thread1 = new NumberPrinter("Thread-1", 1, 5);
        NumberPrinter thread2 = new NumberPrinter("Thread-2", 6, 10);
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join(); // Wait for thread1 to complete
            thread2.join(); // Wait for thread2 to complete
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        System.out.println();
        
        // 2. Creating threads by implementing Runnable interface
        System.out.println("2. Creating threads by implementing Runnable interface:");
        EvenNumberPrinter evenPrinter = new EvenNumberPrinter("EvenThread", 10);
        Thread evenThread = new Thread(evenPrinter);
        evenThread.start();
        
        try {
            evenThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        System.out.println();
        
        // 3. Thread priorities
        System.out.println("3. Thread priorities:");
        Thread highPriorityThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("High Priority Thread: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        Thread lowPriorityThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Low Priority Thread: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);
        lowPriorityThread.setPriority(Thread.MIN_PRIORITY);
        
        highPriorityThread.start();
        lowPriorityThread.start();
        
        try {
            highPriorityThread.join();
            lowPriorityThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        System.out.println();
        
        // 4. Synchronization demonstration
        System.out.println("4. Synchronization demonstration:");
        Counter counter = new Counter();
        
        System.out.println("With synchronization:");
        CounterThread t1 = new CounterThread("SyncThread-1", counter, true);
        CounterThread t2 = new CounterThread("SyncThread-2", counter, true);
        
        t1.start();
        t2.start();
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("Final synchronized count: " + counter.getCount());
        System.out.println();
        
        // 5. Producer-Consumer problem
        System.out.println("5. Producer-Consumer problem:");
        SharedBuffer buffer = new SharedBuffer();
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        System.out.println();
        
        // 6. Thread states and lifecycle
        System.out.println("6. Thread states and lifecycle:");
        Thread lifecycleThread = new Thread(() -> {
            System.out.println("Thread is running");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
            System.out.println("Thread finished execution");
        });
        
        System.out.println("Thread state before start: " + lifecycleThread.getState());
        lifecycleThread.start();
        System.out.println("Thread state after start: " + lifecycleThread.getState());
        
        try {
            Thread.sleep(500);
            System.out.println("Thread state during sleep: " + lifecycleThread.getState());
            lifecycleThread.join();
            System.out.println("Thread state after completion: " + lifecycleThread.getState());
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\n=== MULTITHREADING CONCEPTS DEMONSTRATED ===");
        System.out.println("✓ Thread creation using Thread class and Runnable interface");
        System.out.println("✓ Thread lifecycle and states");
        System.out.println("✓ Thread priorities");
        System.out.println("✓ Thread synchronization using synchronized methods");
        System.out.println("✓ Inter-thread communication using wait() and notify()");
        System.out.println("✓ Producer-Consumer problem solution");
        System.out.println("✓ Thread joining and coordination");
    }
}