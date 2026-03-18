 public class HelloMessage {
    public static void main(String[] args) {
        
        // Check if command-line argument is given
        if (args.length > 0) {
            System.out.println("Hello, " + args[0] + "!");
        } else {
            // Default message if no argument is provided
            System.out.println("Hello, World!");
        }
    }
} 
