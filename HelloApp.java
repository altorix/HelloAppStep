/**
 * UC 5: Display "Hello" with Multiple Command-Line Arguments using Enhanced For
 * Loop or Default Message - The application should accept multiple names as
 * command-line arguments and display a personalized greeting for each user using
 * an enhanced for loop. If no names are provided, it should display "Hello, World!".
 * * Usage: java HelloApp [name1] [name2] ... [nameN]
 * - If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * - If no names are provided, it will display "Hello, World!"
 * * @author Developer Name
 * @version 5.0
 * @since UC1
 */

public class HelloApp {

    public static void main(String[] args) {
        
        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;

            // Using Enhanced For Loop to traverse all arguments
            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false;
            }

            System.out.println("Hello, " + nameBuilder.toString() + "!");
        } else {
            // Default Values: Providing a fallback when no arguments are provided
            System.out.println("Hello, World!");
        }
    }
}