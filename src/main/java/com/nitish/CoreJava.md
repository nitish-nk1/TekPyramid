
# Q1. Basic structure of java program. 
Java program generally consists of the following components:
1. Package declaration (optional).
2. Import statements (optional).
3. Class declaration.
4. Variables and fields.
5. Constructors.
6. Methods.
7. Main method (entry point for a standalone application).

# Q2. What are comments in Java?
Comments are non-executable statements used to explain code, improve readability, and document program functionality.
    
Java supports three types of comments.
1. Single-line comments
2. Multi-line comments
3. Documentation comments (Javadoc)

# Q3. What are the features of Java?
Java is a high-level, class-based, object-oriented programming language.

Its major features include:
1. Platform independent: Bytecode can run on different operating systems using compatible JVMs.
2. Object-oriented	Supports encapsulation, inheritance, polymorphism, and abstraction.
3. Secure	Provides bytecode verification, class loading security, and runtime checks.
4. Robust	Supports exception handling, strong type checking, and garbage collection.
5. Multithreaded	Supports concurrent execution using threads and concurrency APIs.
6. High performance	Uses JIT compilation and runtime optimizations.

# Q4. What are keywords in Java?
Keywords are reserved words that have predefined meanings in the Java language. They cannot be used as identifiers.
# Q5. What are identifiers in Java?
Identifiers are names given to program elements such as:
- Variables
- Methods
- Classes
- Interfaces
- Packages
- Objects (through their reference variables)

# Q6. What are the rules for identifiers in Java?
1. An identifier can contain letters, digits, underscores (_), and dollar signs ($).
2. It cannot start with a digit.
3. It cannot be a Java keyword.
4. It cannot contain spaces.
5. Java identifiers are case-sensitive.
6. It cannot be true, false, or null.
7. A standalone underscore (_) is not allowed as an identifier in modern Java.
8. Java supports Unicode characters in identifiers.

# Q7. What is the difference between JDK, JRE, and JVM?
JDK(Java Development Kit) is used to develop, compile, debug, and run Java applications.

It includes tools such as:
- javac – compiler
- java – application launcher
- javadoc – documentation generator
- jdb – debugger
- JVM and runtime components
  JRE (Java Runtime Environment)

JRE provides the runtime environment required to execute Java applications.

Conceptually, it contains:
- JVM
- Java class libraries
- Supporting runtime files
  JVM (Java Virtual Machine)

JVM is responsible for executing Java bytecode.

Its major responsibilities include:
- Class loading
- Bytecode verification
- Memory management
- Garbage collection
- Execution engine
- Runtime optimization

# Q8. What is the difference between a compiler and an interpreter?
Compiler	     
Translates source code into another representation before execution.	
Compilation can identify syntax and type errors.
Often produces an intermediate or executable representation.
Can enable optimizations before execution.

Interpreter
Executes or translates instructions during execution.
Runtime interpretation can identify execution errors.
Commonly executes instructions incrementally.
Can adapt execution based on runtime behavior.

# Q9. Explain the JIT compiler.
JIT stands for Just-In-Time compiler.
It is a component of the JVM that improves application performance by compiling frequently executed bytecode into native machine code at runtime.
How it works:
1. Java source code is compiled into bytecode.
2. JVM starts executing the bytecode.
3. The interpreter initially executes methods and tracks execution behavior.
4. The JVM identifies frequently executed methods and code paths.
5. The JIT compiler compiles suitable hot code into native machine code.
6. Future executions can use the compiled native code instead of interpreting the same bytecode repeatedly.

# Q10.  Which are the packages implicitly imported in Java?
In Java, the java.lang package is implicitly imported by default into every Java source file. It contains fundamental classes such as String, Object, System, Math, Thread, and wrapper classes like Integer and Double.
Therefore, we can use these classes directly without explicitly importing them. Other packages, such as java.util and java.io, must be imported explicitly or accessed using their fully qualified names.

# Q11. In System.out.println(); describe System, out, and println().
In System.out.println(), System is a predefined class from the java.lang package, out is a static field of the System class that refers to a PrintStream object representing the standard output stream, and println() is a method of the PrintStream class that prints the given output to the console and moves the cursor to the next line.

# Q12 What is the difference between println() and print()? 
Both print() and println() are methods of the PrintStream class used to display output on the console.
The main difference is that print() displays the output without moving the cursor to the next line, whereas println() displays the output and automatically moves the cursor to the next line.

# Q13. What is the purpose of the javac command?
The javac command is used to compile Java source code (.java files) into bytecode (.class files), which can be executed by the JVM.
It also checks the source code for compile-time errors and reports them before generating the class file.
 
# Q14. What is the difference between run-time and compile-time?
In Java, compile-time refers to the phase when the Java compiler checks and converts source code into bytecode, whereas runtime refers to the phase when the JVM executes the compiled bytecode.
Compile-time errors occur during compilation, while runtime errors occur during program execution.
For example, syntax errors and type mismatch errors are compile-time errors, whereas NullPointerException and ArithmeticException are runtime errors.

# Q15- What are tokens? List the types
In Java, tokens are the smallest individual units of a program that are recognized by the compiler.

Java tokens are classified into five types:
1. Keywords: Reserved words such as class, int, static, and public.
2. Identifiers: User-defined names such as Student, display(), and age.
3. Literals: Constant values such as 10, "Hello", 'A', and true.
4. Operators: Symbols such as +, -, *, /, ==, and &&.
5. Separators: Symbols such as (), {}, [], ;, ,, and ..

# Q16. What are literals?
Literals in Java are fixed values that are directly represented in the source code and assigned to variables or used in expressions.
They represent constant values such as integer, floating-point, character, string, boolean, and null values.
For example: 100, 10.5, 'A', "Java", true, and null.

# Q17. Variables and Data Types
A variable is a named memory location used to store data, while a data type defines the kind of value a variable can hold.

Java variables are classified into three types:
1. Local Variables: Declared inside methods or blocks.
2. Instance Variables: Declared inside a class and associated with objects.
3. Static Variables: Shared among all objects of a class.
   Java data types are divided into two categories:
1. Primitive: byte, short, int, long, float, double, char, boolean.
2. Non-Primitive: String, arrays, classes, and interfaces.
   Example: int age = 25; — int is the data type, age is the variable, and 25 is its value.

# Q18. Primitive Data Types
Primitive data types are predefined data types used to store simple values. Java has 8 primitive data types

# Q19. List all the primitive data types in Java with their default values and sizes.
Java has eight primitive data types:
Data type	Size	Default value
byte	1 byte	0
short	2 bytes	0
int	4 bytes	0
long	8 bytes	0L
float	4 bytes	0.0f
double	8 bytes	0.0d
char	2 bytes	'\u0000'
boolean	JVM-dependent	false
Important points:
- Java has eight primitive data types.
- Boolean has no officially specified size in Java.
- Char uses 2 bytes because Java uses UTF-16 code units.
- Default values apply to instance and static variables, not local variables.

# Q20. List primitive data types in increasing order of their sizes.
1. byte – 1 byte
2. short – 2 bytes
3. char – 2 bytes
4. int – 4 bytes
5. float – 4 bytes
6. long – 8 bytes
7. double – 8 bytes
8. boolean – JVM-dependent size.
   Note: Boolean cannot be placed in a strictly defined size order.

# Q 21. Why does float (4 bytes) have a larger range than long (8 bytes)?
A float does not have a larger size than a long. A float occupies 4 bytes (32 bits), whereas a long occupies 8 bytes (64 bits).

The difference comes from their storage formats:
- long: Stores 64-bit integer values (whole numbers).
- float: Stores 32-bit floating-point values using IEEE 754 representation, with a sign bit, exponent, and significand.
  Although float uses less memory, it can represent a much wider range of magnitudes than long, but with less precision for large numbers.

# Q22. Wrapper Classes for Primitive Types
Wrapper classes are object representations of primitive data types. They allow primitive values to be treated as objects.

Java provides 8 wrapper classes:
Primitive Type	Wrapper Class
byte	Byte
short	Short
int	    Integer
long	Long
float	Float
double	Double
char	Character
boolean	Boolean

Example:
int a = 10;               // Primitive
Integer b = Integer.valueOf(a); // Wrapper object

Important points:
- Wrapper classes allow primitives to be used in collections like ArrayList.
- Autoboxing: Automatic conversion from primitive to wrapper object.
- Unboxing: Automatic conversion from wrapper object to primitive.
Interview answer: Wrapper classes convert primitive data types into objects, allowing us to use primitive values where objects are required.

# Q23. What is type casting? List its types.
Type casting is the process of converting a value from one data type to another in Java.

There are two types:
1. Widening (Implicit Casting): Automatically converts a smaller data type into a larger compatible data type.
   Example:
   int a = 10;
   double b = a;
2. Narrowing (Explicit Casting): Manually converts a larger data type into a smaller data type using the cast operator.
     Example:
     double a = 10.5;
     int b = (int) a; 
# Q24. What is the disadvantage of narrowing?
The main disadvantage of narrowing type casting is data loss. When a larger data type is converted into a smaller data type, some information may be lost, such as decimal precision or higher-order bits, and the resulting value may change.

# Q25. Can we convert boolean into int in Java?
No, we cannot convert boolean into int in Java, either implicitly or explicitly, because Java does not support type casting between boolean and numeric data types.

# Q26. Can we convert char into int?
Yes, we can convert char into int in Java using widening (implicit) type casting. The integer variable stores the Unicode value of the character.

# Q27. Can we convert char into long?
Yes, we can convert char into long in Java using widening (implicit) type casting because long can store the Unicode value of a char.

# Q28. Can we convert long into char? 
Yes, we can convert long into char in Java using narrowing (explicit) type casting. However, data loss may occur because char can store only values from 0 to 65,535.

# Q29. Can we convert double into char?
Yes, we can convert double into char in Java using narrowing (explicit) type casting. The decimal part is discarded, and the resulting integer value is converted to its corresponding Unicode character.
Example:
double value = 65.5;
char ch = (char) value;

System.out.println(ch); // A

# Q30. Variable Declaration, Initialization, and Scope 
1. Variable Declaration
    Declaring a variable means specifying its data type and name.
    int age;
2. Variable Initialization
   Assigning a value to a variable is called initialization.
   age = 25;

  Declaration and initialization together:
  int age = 25;


3. Variable Scope
   Scope defines where a variable can be accessed in a program.

Java has three main types:
1. Local Variable: Declared inside a method, constructor, or block. Accessible only within that scope.
2. Instance Variable: Declared inside a class but outside methods and constructors. Each object has its own copy.
3. Static Variable: Declared using static. Belongs to the class and is shared among all objects.
   Important: Instance and static variables get default values automatically. Local variables must be initialized before use.

# Q31. 1. Setting up the Development Environment (JDK Installation, PATH Configuration)

To set up a Java development environment, I follow these steps:
1. Install JDK: Download and install the appropriate JDK version from Oracle or an OpenJDK distribution.
2. Configure JAVA_HOME: Set the JAVA_HOME environment variable to the JDK installation directory.
3. Configure PATH: Add the JDK bin directory to the system Path variable so Java commands can be executed from any terminal.
4. Verify Installation: Open Command Prompt and execute:
   java -version
   javac -version
   If both commands display the installed versions, the Java development environment is configured successfully.

Note: JDK provides the tools required to develop, compile, and run Java applications.