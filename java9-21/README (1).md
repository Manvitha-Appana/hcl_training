
# Modern Java Features – Java 9 to Java 21

---

# 1. var Keyword – Java 10

## Without var

```java
public class Main {
    public static void main(String[] args) {

        String name = "Raghu";
        int age = 26;
        double marks = 89.5;
        boolean isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);
    }
}
```

## With var

```java
public class Main {
    public static void main(String[] args) {

        var name = "Raghu";
        var age = 26;
        var marks = 89.5;
        var isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);
    }
}
```

## var with Collections

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        var names = new ArrayList<String>();

        names.add("Raghu");
        names.add("Kiran");
        names.add("Arun");

        for (var name : names) {
            System.out.println(name);
        }
    }
}
```

---

# 2. Text Blocks – Java 15

## Without Text Blocks

```java
public class Main {
    public static void main(String[] args) {

        String json = "{\n" +
                      "    \"name\": \"Raghu\",\n" +
                      "    \"age\": 26,\n" +
                      "    \"course\": \"Java\"\n" +
                      "}";

        System.out.println(json);
    }
}
```

## With Text Blocks

```java
public class Main {
    public static void main(String[] args) {

        String json = """
                {
                    "name": "Raghu",
                    "age": 26,
                    "course": "Java"
                }
                """;

        System.out.println(json);
    }
}
```

## SQL Query – Without Text Blocks

```java
public class Main {
    public static void main(String[] args) {

        String query = "SELECT * FROM students " +
                       "WHERE marks > 80 " +
                       "ORDER BY marks DESC";

        System.out.println(query);
    }
}
```

## SQL Query – With Text Blocks

```java
public class Main {
    public static void main(String[] args) {

        String query = """
                SELECT *
                FROM students
                WHERE marks > 80
                ORDER BY marks DESC
                """;

        System.out.println(query);
    }
}
```

---

# 3. Switch Expressions – Java 14

## Without Switch Expressions

```java
public class Main {
    public static void main(String[] args) {

        int day = 2;
        String result;

        switch (day) {

            case 1:
                result = "Monday";
                break;

            case 2:
                result = "Tuesday";
                break;

            case 3:
                result = "Wednesday";
                break;

            default:
                result = "Invalid Day";
        }

        System.out.println(result);
    }
}
```

## With Switch Expressions

```java
public class Main {
    public static void main(String[] args) {

        int day = 2;

        String result = switch (day) {

            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid Day";
        };

        System.out.println(result);
    }
}
```

## Student Grading – Without Switch Expressions

```java
public class Main {
    public static void main(String[] args) {

        int marks = 85;
        String grade;

        switch (marks / 10) {

            case 10:
            case 9:
                grade = "A Grade";
                break;

            case 8:
                grade = "B Grade";
                break;

            case 7:
                grade = "C Grade";
                break;

            case 6:
                grade = "D Grade";
                break;

            default:
                grade = "Fail";
        }

        System.out.println(grade);
    }
}
```

## Student Grading – With Switch Expressions

```java
public class Main {
    public static void main(String[] args) {

        int marks = 85;

        String grade = switch (marks / 10) {

            case 10, 9 -> "A Grade";
            case 8 -> "B Grade";
            case 7 -> "C Grade";
            case 6 -> "D Grade";
            default -> "Fail";
        };

        System.out.println(grade);
    }
}
```

## Switch Expression – Using yield

```java
public class Main {
    public static void main(String[] args) {

        int marks = 95;

        String grade = switch (marks / 10) {

            case 10, 9 -> {
                System.out.println("Excellent Performance");
                yield "A Grade";
            }

            case 8 -> {
                System.out.println("Good Performance");
                yield "B Grade";
            }

            default -> "Fail";
        };

        System.out.println(grade);
    }
}
```

---

# 4. Immutable Collections – Java 9

## Without Immutable Collections

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Raghu");
        names.add("Kiran");
        names.add("Arun");

        names.add("John");

        System.out.println(names);
    }
}
```

## With List.of()

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> names = List.of(
            "Raghu",
            "Kiran",
            "Arun"
        );

        System.out.println(names);

        // names.add("John");
        // UnsupportedOperationException
    }
}
```

## Map.of()

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Map<Integer, String> students = Map.of(
            101, "Raghu",
            102, "Kiran",
            103, "Arun"
        );

        System.out.println(students);

        // students.put(104, "John");
        // UnsupportedOperationException
    }
}
```

## Set.of()

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Set<String> courses = Set.of(
            "Java",
            "Python",
            "JavaScript"
        );

        System.out.println(courses);
    }
}
```

## Map.ofEntries()

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Map<Integer, String> students = Map.ofEntries(
            Map.entry(101, "Raghu"),
            Map.entry(102, "Kiran"),
            Map.entry(103, "Arun")
        );

        System.out.println(students);
    }
}
```

---

# 5. New String Methods – Java 11

## isBlank()

```java
public class Main {
    public static void main(String[] args) {

        String name = "   ";

        System.out.println(name.isEmpty());
        System.out.println(name.isBlank());
    }
}
```

## strip(), stripLeading(), stripTrailing()

```java
public class Main {
    public static void main(String[] args) {

        String name = "   Raghu   ";

        System.out.println(name.strip());

        System.out.println(name.stripLeading());

        System.out.println(name.stripTrailing());
    }
}
```

## repeat()

```java
public class Main {
    public static void main(String[] args) {

        String message = "Java ";

        System.out.println(message.repeat(3));
    }
}
```

## lines()

```java
public class Main {
    public static void main(String[] args) {

        String data = """
                Java
                Python
                JavaScript
                """;

        data.lines().forEach(System.out::println);
    }
}
```

## String.formatted() – Java 15

```java
public class Main {
    public static void main(String[] args) {

        String name = "Raghu";
        int age = 26;

        String result = "Name: %s, Age: %d".formatted(name, age);

        System.out.println(result);
    }
}
```

---

# 6. Records – Java 16

## Without Records

```java
class Student {

    private final int id;
    private final String name;
    private final double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }
}

public class Main {
    public static void main(String[] args) {

        Student student = new Student(101, "Raghu", 90.5);

        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getMarks());
    }
}
```

## With Records

```java
record Student(int id, String name, double marks) {}

public class Main {
    public static void main(String[] args) {

        Student student = new Student(101, "Raghu", 90.5);

        System.out.println(student.id());
        System.out.println(student.name());
        System.out.println(student.marks());

        System.out.println(student);
    }
}
```

## Record with Constructor Validation

```java
record Employee(int id, String name, double salary) {

    Employee {
        if (salary < 0) {
            throw new IllegalArgumentException("Invalid Salary");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee(101, "Raghu", 50000);

        System.out.println(emp);
    }
}
```

---

# 7. Pattern Matching with instanceof – Java 16

## Without Pattern Matching

```java
public class Main {
    public static void main(String[] args) {

        Object obj = "Hello Java";

        if (obj instanceof String) {

            String value = (String) obj;

            System.out.println(value.length());
        }
    }
}
```

## With Pattern Matching

```java
public class Main {
    public static void main(String[] args) {

        Object obj = "Hello Java";

        if (obj instanceof String value) {

            System.out.println(value.length());
        }
    }
}
```

## Pattern Matching with Conditions

```java
public class Main {
    public static void main(String[] args) {

        Object obj = "Raghu";

        if (obj instanceof String name && name.length() > 3) {

            System.out.println("Valid Name: " + name);
        }
    }
}
```

---

# 8. Sealed Classes – Java 17

## Without Sealed Classes

```java
class Vehicle {
}

class Car extends Vehicle {
}

class Bike extends Vehicle {
}

class Truck extends Vehicle {
}

public class Main {
    public static void main(String[] args) {

        Vehicle vehicle = new Car();

        System.out.println(vehicle.getClass().getSimpleName());
    }
}
```

## With Sealed Classes

```java
sealed class Vehicle permits Car, Bike {
}

final class Car extends Vehicle {
}

final class Bike extends Vehicle {
}

public class Main {
    public static void main(String[] args) {

        Vehicle vehicle = new Car();

        System.out.println(vehicle.getClass().getSimpleName());
    }
}
```

## Sealed Class with non-sealed Class

```java
sealed class Payment permits UpiPayment, CardPayment {
}

final class UpiPayment extends Payment {
}

non-sealed class CardPayment extends Payment {
}

class CreditCard extends CardPayment {
}

public class Main {
    public static void main(String[] args) {

        Payment payment = new UpiPayment();

        System.out.println(payment.getClass().getSimpleName());
    }
}
```

---

# 9. Pattern Matching with Switch – Java 21

## Without Pattern Matching

```java
public class Main {
    public static void main(String[] args) {

        Object obj = "Hello Java";

        if (obj instanceof String) {
            System.out.println("String: " + obj);
        }
        else if (obj instanceof Integer) {
            System.out.println("Integer: " + obj);
        }
        else if (obj instanceof Double) {
            System.out.println("Double: " + obj);
        }
        else {
            System.out.println("Unknown Type");
        }
    }
}
```

## With Pattern Matching

```java
public class Main {
    public static void main(String[] args) {

        Object obj = "Hello Java";

        String result = switch (obj) {

            case String s -> "String: " + s;

            case Integer i -> "Integer: " + i;

            case Double d -> "Double: " + d;

            default -> "Unknown Type";
        };

        System.out.println(result);
    }
}
```

---

# 10. Record Patterns – Java 21

## Without Record Patterns

```java
record Student(String name, int marks) {}

public class Main {
    public static void main(String[] args) {

        Object obj = new Student("Raghu", 90);

        if (obj instanceof Student) {

            Student student = (Student) obj;

            System.out.println(student.name());
            System.out.println(student.marks());
        }
    }
}
```

## With Record Patterns

```java
record Student(String name, int marks) {}

public class Main {
    public static void main(String[] args) {

        Object obj = new Student("Raghu", 90);

        if (obj instanceof Student(String name, int marks)) {

            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
        }
    }
}
```

## Record Patterns with Switch

```java
record Student(String name, int marks) {}

record Employee(String name, double salary) {}

public class Main {
    public static void main(String[] args) {

        Object obj = new Student("Raghu", 90);

        String result = switch (obj) {

            case Student(String name, int marks) ->
                "Student: " + name + ", Marks: " + marks;

            case Employee(String name, double salary) ->
                "Employee: " + name + ", Salary: " + salary;

            default -> "Unknown Object";
        };

        System.out.println(result);
    }
}
```

---

# 11. Additional Modern Java APIs

## List.copyOf() – Java 10

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> original = new ArrayList<>();

        original.add("Java");
        original.add("Python");

        List<String> copy = List.copyOf(original);

        System.out.println(copy);

        // copy.add("React");
        // UnsupportedOperationException
    }
}
```

## Set.copyOf() – Java 10

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Set<String> original = new HashSet<>();

        original.add("Java");
        original.add("Python");

        Set<String> copy = Set.copyOf(original);

        System.out.println(copy);
    }
}
```

## Map.copyOf() – Java 10

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Map<Integer, String> original = new HashMap<>();

        original.put(101, "Raghu");
        original.put(102, "Kiran");

        Map<Integer, String> copy = Map.copyOf(original);

        System.out.println(copy);
    }
}
```

## Optional.isEmpty() – Java 11

```java
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        Optional<String> name = Optional.empty();

        if (name.isEmpty()) {
            System.out.println("Name is not available");
        }
    }
}
```

---

# 12. Important Java Version Reference

| Feature | Java Version |
|---|---|
| List.of(), Set.of(), Map.of() | Java 9 |
| Map.ofEntries() | Java 9 |
| var Keyword | Java 10 |
| List.copyOf(), Set.copyOf(), Map.copyOf() | Java 10 |
| New String Methods | Java 11 |
| String.isBlank() | Java 11 |
| String.strip() | Java 11 |
| String.repeat() | Java 11 |
| String.lines() | Java 11 |
| Switch Expressions | Java 14 |
| Text Blocks | Java 15 |
| String.formatted() | Java 15 |
| Records | Java 16 |
| Pattern Matching instanceof | Java 16 |
| Sealed Classes | Java 17 |
| Pattern Matching with Switch | Java 21 |
| Record Patterns | Java 21 |

---

# 13. Practice Tasks

## Task 1 – Student Management using Records

Create a Student record with:

- Student ID
- Student Name
- Marks

Requirements:

1. Create at least three students.
2. Store students in a List.
3. Display all students.
4. Use a switch expression to display grades.

## Task 2 – Immutable Employee Data

Create an employee collection using:

- List.of()
- Map.of()
- Set.of()

Requirements:

1. Store employee names.
2. Store employee IDs and names.
3. Display all records.
4. Try modifying the collections and observe the exception.

## Task 3 – Pattern Matching

Create a program that accepts different object types.

Requirements:

1. Check String values.
2. Check Integer values.
3. Check Double values.
4. Use instanceof pattern matching.
5. Use pattern matching with switch.

## Task 4 – Sealed Payment System

Create a sealed Payment class.

Requirements:

1. UpiPayment
2. CardPayment
3. CashPayment

Use permitted subclasses and demonstrate inheritance restrictions.

## Task 5 – Modern String Processing

Create a program that:

1. Removes unwanted spaces.
2. Checks blank strings.
3. Repeats a given message.
4. Splits multiline text using lines().
5. Formats student details using formatted().

---

# 14. Important Notes

- var provides local variable type inference. It does not make Java dynamically typed.
- Text Blocks simplify multiline string creation.
- Switch Expressions return values directly.
- List.of(), Set.of(), and Map.of() create unmodifiable collections.
- Records reduce boilerplate when creating data carrier classes.
- Pattern Matching simplifies type checking and casting.
- Sealed Classes restrict which classes can extend or implement a type.
- Record Patterns allow record components to be extracted directly.
- Java 21 Pattern Matching with Switch simplifies handling different object types.

---

# 15. Java Compilation and Execution

Check Java version:

```bash
java -version
```

Check compiler version:

```bash
javac -version
```

Compile:

```bash
javac Main.java
```

Run:

```bash
java Main
```

For Java 21 features, use JDK 21 or later.

---

# End of Modern Java Features – Java 9 to Java 21
