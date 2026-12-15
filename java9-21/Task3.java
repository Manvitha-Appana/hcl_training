
public class Task3 {
    public static void main(String[] args) {

        Object obj1 = "Hello Java";
        Object obj2 = 100;
        Object obj3 = 85.5;

        System.out.println("Using instanceof:");

        if (obj1 instanceof String s) {
            System.out.println("String: " + s);
        }

        if (obj2 instanceof Integer i) {
            System.out.println("Integer: " + i);
        }

        if (obj3 instanceof Double d) {
            System.out.println("Double: " + d);
        }

        System.out.println("\nUsing Pattern Matching with Switch:");

        Object[] values = {"Java", 25, 95.5, true};

        for (Object value : values) {

            switch (value) {
                case String s ->
                    System.out.println("String: " + s);

                case Integer i ->
                    System.out.println("Integer: " + i);

                case Double d ->
                    System.out.println("Double: " + d);

                default ->
                    System.out.println("Other type");
            }
        }
    }
}

