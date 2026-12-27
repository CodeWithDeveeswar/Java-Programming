// 10. Packages -> Built-In Packages

import java.util.Date; // Import Date class from java.util package

public class Built_In_Packages {
    // Built-In Packages

    //  -> Built-in packages are predefined packages provided by Java.
    //  -> They contain predefined classes and interfaces.
    //  -> We can use these classes by importing their packages.

    // ------------------------------------------------------------------

    // Commonly Used Built-in Packages in Java

    // 1. java.lang Package
    //     -> Contains commonly used classes like String, Math, System.
    //     -> Automatically imported by Java.

    // 2. java.util Package
    //     -> Contains utility classes like Scanner, ArrayList, Date.

    // 3. java.io Package
    //     -> Contains classes for input and output operations.

    // 4. java.sql Package
    //     -> Contains classes and interfaces for database connectivity.
    
    // 5. java.net Package
    //     -> Contains classes for networking operations.

    // 6. java.awt Package
    //     -> Contains classes for GUI and window-based applications.

    // 7. javax.swing Package
    //     -> Contains classes for creating GUI components.

    // ------------------------------------------------------------------

    // Ways to Import Packages

    // 1. Import a specific class (Recommended)
    //     -> import java.util.Date;

    // 2. Import an entire package
    //     -> import java.util.*;

    // ------------------------------------------------------------------

    // Structure of Built-in Packages

    // java        -> Main package
    // lang, util  -> Sub-packages of java
    // Date        -> Class of java.util package
    // String      -> Class of java.lang package

    // ------------------------------------------------------------------
    
    public static void main(String[] args) {
        // Date class belongs to java.util package
        Date d = new Date();
        System.out.println(d);

        // String class belongs to java.lang package
        String str = "Hello Java";
        System.out.println(str);
    }
}