// HelloWorld.jsh - jshell script to demonstrate a simple Java program

// Define the HelloWorld class
class HelloWorld {
    public static void main(String[] args) {
        // Print "Hello, World!"
        System.out.println("Hello, World!");

        // Check if there are any command-line arguments
        if (args.length > 0) {
            System.out.println("Command-line arguments:");
            for (String arg : args) {
                System.out.println(arg);
            }
        } else {
            System.out.println("No command-line arguments provided.");
        }
    }
}

// Create an instance of the HelloWorld class and call the main method
HelloWorld.main(new String[] {"arg1", "arg2", "arg3"}); // Replace with actual arguments if needed

// Exit JShell after running the script
System.exit(0);