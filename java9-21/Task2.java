
import java.util.*;

public class Task2 {
    public static void main(String[] args) {

        List<String> names = List.of("Manu", "Ravi", "Priya");

        Map<Integer, String> employees = Map.of(
            101, "Manu",
            102, "Ravi",
            103, "Priya"
        );

        Set<String> departments = Set.of("CSE", "ECE", "IT");

        System.out.println("Employee Names:");
        System.out.println(names);

        System.out.println("\nEmployee Details:");
        System.out.println(employees);

        System.out.println("\nDepartments:");
        System.out.println(departments);

        try {
            names.add("Rahul");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot modify List");
        }

        try {
            employees.put(104, "Rahul");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify Map");
        }

        try {
            departments.add("EEE");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify Set");
        }
    }
}

