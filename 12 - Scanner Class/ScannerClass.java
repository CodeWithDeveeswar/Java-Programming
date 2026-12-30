// 12. Scanner Class

import java.util.Scanner;

public class ScannerClass { 
    // Scanner Class
    
    //  -> Scanner is a predefined class in Java used to get input from the user.
    //  -> It belongs to java.util package (java.util.Scanner).

    // Scanner sc = new Scanner(System.in); 
    
    // java      -> Main package
    // util      -> Sub-package of java
    // Scanner   -> Class of java.util package
    // System.in -> Standard input stream (keyboard input)

    // ---------------------------------------------------------------------------

    // Commonly Used Scanner Methods

    // 1. next() 
    //     -> Reads a single word from the user.

    // 2. nextLine()
    //     -> Reads a complete line from the user.
    //     -> Also consumes leftover newline.

    // 3. charAt(index) 
    //     -> Reads a character at the specified index.

    // 4. nextInt() 
    //     -> Reads an int value from the user.

    // 5. nextFloat() 
    //     -> Reads a float value from the user.

    // 6. nextBoolean() 
    //     -> Reads a boolean value from the user.

    // 7. hasNext() 
    //     -> Checks whether the next input token is available.
    //     -> Returns true or false.

    // 8. hasNextInt() 
    //     -> Checks whether the next input token is an integer.
    //     -> Returns true or false.

    // ---------------------------------------------------------------------------

    // Static method to add two integers
    static void add(int a, int b){
        int c = a + b;
        System.out.println("Addition  : " + c);
    }

    public static void main(String[] args) {
        // Creating Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // 1. next() 
        System.out.println("\nEnter a string:");
        String s = sc.next();
        
        // 2. nextLine() 
        sc.nextLine(); 
        System.out.println("\nEnter a string:");
        String s1 = sc.nextLine();
        
        // 3. charAt(index) 
        System.out.println("\nEnter a word:");
        char c = sc.next().charAt(0);
        
        // 4. nextInt() 
        System.out.println("\nEnter int value:");
        int i = sc.nextInt();
        
        // 5. nextFloat() 
        System.out.println("\nEnter float value:");
        float f = sc.nextFloat();
        
        // 6. nextBoolean() 
        System.out.println("\nEnter boolean value:");
        boolean b = sc.nextBoolean();
        
        // Take two integer inputs
        System.out.println("\nEnter two integer values:"); 
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        
        // Display all input values
        System.out.println("\n---- Input Details ----");
        System.out.println("Word      : " + s);
        System.out.println("Sentence  : " + s1);
        System.out.println("Character : " + c);
        System.out.println("Integer   : " + i);
        System.out.println("Float     : " + f);
        System.out.println("Boolean   : " + b);

        // Call the add() method
        add(num1, num2);

        // Close the Scanner object
        sc.close();
    }    
}