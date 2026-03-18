    class HelloArgss {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello! No arguments provided.");
        } else {
            System.out.println("Hello, you entered:");
            
            // Enhanced for loop
            for (String arg : args) {
                System.out.println("Hello " + arg);
            }
        }
    }
} 
