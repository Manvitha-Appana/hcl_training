
public class Task5 {
    public static void main(String[] args) {

        String name = "   Manvitha   ";

        // Remove unwanted spaces using strip()
        System.out.println("Name: " + name.strip());

        // Check blank string using isBlank()
        String text = "   ";
        System.out.println("Is blank: " + text.isBlank());

        // Repeat a message using repeat()
        String message = "Welcome ";
        System.out.println(message.repeat(3));

        // Split multiline text using lines()
        String courses = """
                Java
                Python
                HTML
                """;

        System.out.println("\nCourses:");

        courses.lines().forEach(System.out::println);

        // Format student details using formatted()
        String details = "Student Name: %s, Marks: %d"
                .formatted("Manvitha", 90);

        System.out.println("\n" + details);
    }
}

