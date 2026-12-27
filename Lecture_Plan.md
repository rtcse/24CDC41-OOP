# 24CDC41 – Object Oriented Programming | Semester Lecture Plan

Kongu Engineering College — II B.E. CSD, Semester IV, Regulation R2024

26 December 2026 – 31 March 2027 | Dr. R. Thangarajan

45 lecture hours; 30 practical hours; 45 self-learning hours; 4 credits.

Dates are tentative; adjust against the actual timetable and CAT calendar. Each row represents one lecture hour. Actual dates intentionally blank.

Source: 24CDC41_OOP_Curr_Syl.pdf (R2024, pp. 3–4).

## Unit 1: Introduction to Java, Classes and Objects (9 hours)
CO1: Apply the concepts of classes and objects to model simple problems.
| Lecture | Planned date | Topic | Learning outcome | Demonstration file | Classroom task | Actual date |
|---:|---|---|---|---|---|---|
| 01 | 26 Dec 2026 (Sat) | Java platform, JVM/JDK; primitive types and operators | Explain Java portability; apply arithmetic and type conversion. | Unit01/L01_JavaBasics/JavaBasics.java | Compute simple interest; compare integer and floating-point division. | |
| 02 | 28 Dec 2026 (Mon) | Arrays, if/else, switch, loops and operators | Use arrays and selection/iteration to summarize marks. | Unit01/L02_ArraysAndControl/ArraysAndControl.java | Add a count of students scoring at least 75 and determine maximum. | |
| 03 | 30 Dec 2026 (Wed) | Classes, objects, reference variable assignment | Model a student; distinguish aliasing from creating a new object. | Unit01/L03_ClassObjects/ClassObjects.java | Create a second independent student and contrast its marks with the alias. | |
| 04 | 04 Jan 2027 (Mon) | Methods, constructors, this keyword; constructor chaining | Initialize objects and disambiguate parameters from fields. | Unit01/L04_ConstructorsThis/ConstructorsThis.java | Add a constructor taking only a product name; call it using this(...). | |
| 05 | 06 Jan 2027 (Wed) | Method overloading and parameter lists | Choose suitable overloads and predict compile-time method resolution. | Unit01/L05_MethodOverloading/MethodOverloading.java | Add area(double base, double height, boolean triangle) and test it. | |
| 06 | 08 Jan 2027 (Fri) | Objects as parameters, argument passing, returning objects | Demonstrate pass-by-value for primitive values and references; return a new object. | Unit01/L06_ArgumentPassing/ArgumentPassing.java | Try assigning another object to p inside change and explain why caller reference is unchanged. | |
| 07 | 11 Jan 2027 (Mon) | Recursion, base case and call stack | Implement a recursive function and trace the calls. | Unit01/L07_RecursionDemo/RecursionDemo.java | Write recursive sum of digits for a non-negative integer. | |
| 08 | 12 Jan 2027 (Tue) | Access control, encapsulation, static and final | Build an encapsulated account; differentiate class and instance state. | Unit01/L08_AccessStaticFinal/AccessStaticFinal.java | Reject invalid deposits; create a third account and verify the static count. | |
| 09 | 13 Jan 2027 (Wed) | Command-line arguments, variable-length arguments, garbage collection | Process command-line input with varargs and identify unreachable objects. | Unit01/L09_VarargsAndGC/VarargsAndGC.java | Pass 3 4 9; explain why System.gc() cannot guarantee collection. | |
## Unit 2: Inheritance, Packages and Interfaces (9 hours)
CO2: Develop programs using inheritance, packages and interfaces.
| Lecture | Planned date | Topic | Learning outcome | Demonstration file | Classroom task | Actual date |
|---:|---|---|---|---|---|---|
| 10 | 18 Jan 2027 (Mon) | Inheritance basics, superclass and subclass | Reuse superclass state and behavior in a derived class. | Unit02/L10_InheritanceBasics/InheritanceBasics.java | Create a Faculty subclass with an extra department field. | |
| 11 | 20 Jan 2027 (Wed) | super keyword; superclass constructor and method | Invoke a superclass constructor and method from a subclass. | Unit02/L11_SuperKeyword/SuperKeyword.java | Add a bonus and use super to reuse the base calculation. | |
| 12 | 22 Jan 2027 (Fri) | Multilevel hierarchy and constructor execution | Construct a three-level inheritance hierarchy. | Unit02/L12_MultilevelHierarchy/MultilevelHierarchy.java | Insert a Vehicle subclass and trace constructor order. | |
| 13 | 25 Jan 2027 (Mon) | Method overriding; dynamic method dispatch | Use superclass references to invoke subclass methods at runtime. | Unit02/L13_DynamicDispatch/DynamicDispatch.java | Add a Triangle class and compute its area through Shape reference. | |
| 14 | 27 Jan 2027 (Wed) | Abstract classes; final methods and final classes | Implement abstract methods and explain restrictions imposed by final. | Unit02/L14_AbstractAndFinal/AbstractAndFinal.java | Create a ContractEmployee subclass; try overriding the final method separately to observe compilation error. | |
| 15 | 29 Jan 2027 (Fri) | Defining/importing packages; public member access | Organize a reusable class in a named package and import it. | Unit02/L15_PackageDemo/PackageDemo.java | Add a netPay method and test with different salaries. | |
| 16 | 01 Feb 2027 (Mon) | Packages and member access: public, protected, package-private, private | Distinguish accessibility within and across packages. | Unit02/L16_PackageAccess/PackageAccess.java | Uncomment the marked inaccessible member in a copy; describe the compile error. | |
| 17 | 02 Feb 2027 (Tue) | Interfaces, implementing multiple interfaces | Implement contracts and invoke operations using interface references. | Unit02/L17_InterfaceDemo/InterfaceDemo.java | Create a second implementation of Printable that represents an invoice. | |
| 18 | 03 Feb 2027 (Wed) | Interface default, static and private methods | Use Java 9+ interface private helpers, Java 8+ static/default methods. | Unit02/L18_InterfaceMethods/InterfaceMethods.java | Override the default method and demonstrate interface static call. | |
## Unit 3: Exception Handling and Multithreading (9 hours)
CO3: Make use of exception handling mechanisms and multithreading to build robust and efficient programs.
| Lecture | Planned date | Topic | Learning outcome | Demonstration file | Classroom task | Actual date |
|---:|---|---|---|---|---|---|
| 19 | 05 Feb 2027 (Fri) | Exception handling: try, catch, finally | Handle arithmetic errors and explain finally execution. | Unit03/L19_ExceptionBasics/ExceptionBasics.java | Replace divisor with 2; explain the two control paths. | |
| 20 | 08 Feb 2027 (Mon) | Multiple catch clauses; ordering of handlers | Handle alternative runtime failures using specific exception types. | Unit03/L20_MultipleCatch/MultipleCatch.java | Try input "0", "abc", and "7"; predict the chosen handler. | |
| 21 | 10 Feb 2027 (Wed) | Nested try statements; propagation of exceptions | Trace inner versus outer catch blocks. | Unit03/L21_NestedTry/NestedTry.java | Remove the inner catch in a copy and catch ArithmeticException in outer try. | |
| 22 | 12 Feb 2027 (Fri) | Exception types; checked/unchecked; throw and throws; user-defined exception | Declare a checked application exception and handle it at caller. | Unit03/L22_CustomException/CustomException.java | Add validation for amount <= 0 using IllegalArgumentException. | |
| 23 | 15 Feb 2027 (Mon) | Java thread model; creating a thread (Thread and Runnable) | Start two workers and wait for completion with join. | Unit03/L23_ThreadCreation/ThreadCreation.java | Replace start() with run() in a copy; compare the thread names. | |
| 24 | 17 Feb 2027 (Wed) | Multiple threads, thread priorities, states and scheduling | Set priorities and recognize that execution order is not guaranteed. | Unit03/L24_ThreadPriorities/ThreadPriorities.java | Run several times; compare order without assuming high priority always wins. | |
| 25 | 18 Feb 2027 (Thu) | Synchronization; race conditions and shared state | Protect a shared counter using a synchronized method. | Unit03/L25_Synchronization/Synchronization.java | Remove synchronized in a copy and run repeatedly; explain why incorrect results may occur. | |
| 26 | 19 Feb 2027 (Fri) | Inter-thread communication: wait, notifyAll | Coordinate producer and consumer with a one-slot buffer and guarded loops. | Unit03/L26_ProducerConsumer/ProducerConsumer.java | Change production count to five; preserve equal consumption count. | |
| 27 | 22 Feb 2027 (Mon) | Wrapper classes, autoboxing, unboxing | Convert strings and primitives using wrapper classes; recognize null-unboxing risk. | Unit03/L27_WrapperBoxing/WrapperBoxing.java | Parse a double, add boxed integers and compare using equals. | |
## Unit 4: I/O, Generics and String Handling (9 hours)
CO4: Build Java applications with I/O packages and string classes.
| Lecture | Planned date | Topic | Learning outcome | Demonstration file | Classroom task | Actual date |
|---:|---|---|---|---|---|---|
| 28 | 24 Feb 2027 (Wed) | I/O basics; reading and writing console I/O | Read typed input using Scanner and write formatted output. | Unit04/L28_ConsoleIO/ConsoleIO.java | Add a second subject and validate numeric range. | |
| 29 | 26 Feb 2027 (Fri) | Reading and writing files; character streams | Use buffered readers/writers and try-with-resources to process text. | Unit04/L29_TextFileIO/TextFileIO.java | Add another student record and count the lines. | |
| 30 | 01 Mar 2027 (Mon) | Byte streams and binary file I/O | Read and write primitive binary values using data streams. | Unit04/L30_BinaryFileIO/BinaryFileIO.java | Add a double field and read it in exactly the same order. | |
| 31 | 02 Mar 2027 (Tue) | Generics introduction; type parameter, generic class general form | Create a parameterized class to avoid unsafe casts. | Unit04/L31_GenericClass/GenericClass.java | Create Box<Double>; in a copy attempt to assign a String to Box<Integer>. | |
| 32 | 03 Mar 2027 (Wed) | Multiple type parameters; bounded type parameters; generic interfaces | Implement a generic interface and use bounds for numeric behavior. | Unit04/L32_GenericParameters/GenericParameters.java | Use Pair<String,Double>; test sum for two integer values. | |
| 33 | 05 Mar 2027 (Fri) | Generic methods; type inference and bounded comparison | Write a reusable generic method for finding a maximum. | Unit04/L33_GenericMethods/GenericMethods.java | Test with Double and String; explain why non-Comparable types fail. | |
| 34 | 08 Mar 2027 (Mon) | String class, creation, immutability and comparison | Use equals and compare immutable String values. | Unit04/L34_StringBasics/StringBasics.java | Compare new String("Java") with a literal; test equalsIgnoreCase. | |
| 35 | 09 Mar 2027 (Tue) | String methods: length, substring, search, split, replace | Parse a comma-separated student record and transform string data. | Unit04/L35_StringMethods/StringMethods.java | Parse a record with a third field and display it neatly. | |
| 36 | 10 Mar 2027 (Wed) | StringBuffer class; append, insert, delete and reverse | Modify a mutable string buffer and contrast it with String. | Unit04/L36_StringBufferDemo/StringBufferDemo.java | Build a formatted student report using append and insert. | |
## Unit 5: Advanced Java Concepts – Swing and Servlet (9 hours)
CO5: Demonstrate Java applications utilizing the Swing framework and Java servlets.
| Lecture | Planned date | Topic | Learning outcome | Demonstration file | Classroom task | Actual date |
|---:|---|---|---|---|---|---|
| 37 | 12 Mar 2027 (Fri) | Swing overview, packages, components and containers | Create a JFrame containing JLabel and JPanel on the event-dispatch thread. | Unit05/L37_SwingComponents/SwingComponents.java | Add another label and change the frame size. | |
| 38 | 15 Mar 2027 (Mon) | Swing containers and layout managers; text fields | Arrange components using BorderLayout and GridLayout. | Unit05/L38_SwingLayouts/SwingLayouts.java | Add an email field; resize the window and observe layout. | |
| 39 | 17 Mar 2027 (Wed) | Swing buttons and action events | Connect JButton to an ActionListener and update a label. | Unit05/L39_SwingButtons/SwingButtons.java | Add a clear button; prevent blank names. | |
| 40 | 19 Mar 2027 (Fri) | Swing menu bar, menu items and tooltips | Create menus and connect menu actions and helpful tooltips. | Unit05/L40_SwingMenus/SwingMenus.java | Add a Help menu with About dialog and a keyboard mnemonic. | |
| 41 | 22 Mar 2027 (Mon) | Servlet lifecycle, compilation, Tomcat deployment | Explain init, service/doGet and destroy; deploy a WAR. | Unit05/ServletLab/src/main/java/edu/kec/oop/LifecycleServlet.java | Reload the page and then undeploy the application; compare server log messages. | |
| 42 | 24 Mar 2027 (Wed) | Servlet API; javax.servlet and javax.servlet.http; HTTP GET | Read request parameters and write an HTTP response. | Unit05/ServletLab/src/main/java/edu/kec/oop/RequestResponseServlet.java | Supply different user parameters; inspect method and content type in browser dev tools. | |
| 43 | 26 Mar 2027 (Fri) | Handling HTTP POST requests and responses; simple login form | Process submitted form data and return a suitable HTTP status. | Unit05/ServletLab/src/main/java/edu/kec/oop/LoginServlet.java | Try wrong/missing credentials; observe HTTP 401. Explain why this is only a teaching mock. | |
| 44 | 29 Mar 2027 (Mon) | Cookies; retrieving and setting cookie values | Store a simple visit preference using an HTTP cookie. | Unit05/ServletLab/src/main/java/edu/kec/oop/CookieServlet.java | Refresh, clear cookies and observe changes using browser dev tools. | |
| 45 | 31 Mar 2027 (Wed) | Session tracking; HttpSession and invalidation | Maintain per-session state and invalidate it on a reset request. | Unit05/ServletLab/src/main/java/edu/kec/oop/SessionServlet.java | Use a private browser window; compare counters and invoke /session?reset=1. | |
