public class HelloApp {

    public static void main(String[] args) {
        // StringBuilder: A mutable sequence of characters for efficient concatenation
        StringBuilder nameBuilder = new StringBuilder();

        // Enhanced For Loop: Iterating over args without needing an index variable
        for (String name : args) {
            // Append the name followed by a comma and space
            nameBuilder.append(name).append(", ");
        }

        String finalNames = "World";

        // Trailing Character Removal: Remove the last ", " if names were added
        if (nameBuilder.length() > 0) {
            // substring() modifies the string after construction
            // length() - 2 removes the extra comma and space at the very end
            finalNames = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + finalNames + "!");
    }
}