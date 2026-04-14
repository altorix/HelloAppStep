public class HelloApp {

    public static void main(String[] args) {
        // Default value
        String names = "World";

        // Check if names are provided as command-line arguments
        if (args.length > 0) {
            // String.join(): A built-in method to concatenate strings with a delimiter
            names = String.join(", ", args);
        }

        System.out.println("Hello, " + names + "!");
    }
}