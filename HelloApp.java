/**
 * HelloApp - UC4 - A simple Java application that greets multiple users by name if
 * provided as command-line arguments, or defaults to greeting "World" if no names are given.
 * * Greet Multiple Users - The application should accept multiple names as command-line
 * arguments and display a personalized greeting for each user.
 * Usage: java HelloApp [name1] [name2] ... [nameN]
 * - If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * - If no names are provided, it will display "Hello, World!"
 * * @author Developer Name
 * @version 4.0
 * @since UC1
 */

public class HelloApp {

    public static void main(String[] args) {
        String name;

        // Check if names are provided as command-line arguments
        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();
            
            // Loop through all arguments to build a comma-separated string
            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);
                
                // Add a comma and space if it's not the last name in the list
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }
            name = nameBuilder.toString(); // Use the provided names
        } else {
            // Default name if no arguments are provided
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}