
import java.util.*;

record Student(int id, String name, int marks) {
}

public class Task1 {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Manu", 85);
        Student s2 = new Student(102, "Ravi", 72);
        Student s3 = new Student(103, "Priya", 45);

        List<Student> students = List.of(s1, s2, s3);

        for (Student s : students) {
            System.out.println("Student ID: " + s.id());
            System.out.println("Student Name: " + s.name());
            System.out.println("Marks: " + s.marks());

            String grade = switch (s.marks() / 10) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                default -> "F";
            };

            System.out.println("Grade: " + grade);
            System.out.println();
        }
    }
}

