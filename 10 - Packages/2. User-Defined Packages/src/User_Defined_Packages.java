// 10. Packages -> User-Defined Packages

import MyPackage.Calculator; // Import Calculator class from MyPackage 
    
public class User_Defined_Packages {
    // User-Defined Packages

    //  -> User-defined packages are packages created by programmers.
    //  -> They are used to organize related classes and interfaces.
    //  -> We can create our own packages using the package keyword.
    //  -> We can access package classes using the import keyword.

    // ----------------------------------------------------------------

    // Ways to Import Packages

    // 1. Import a specific class (Recommended)
    //     -> import MyPackage.Calculator;

    // 2. Import an entire package
    //     -> import MyPackage.*;

    // ----------------------------------------------------------------

    // Structure of User-Defined Packages

    // src                            -> Source folder
    // │
    // ├── MyPackage                  -> User-defined package
    // │   └── Calculator.java        -> Class of MyPackage package
    // │
    // └── User_Defined_Packages.java -> Main class

    // ----------------------------------------------------------------

    public static void main(String[] args) {
        // Creating an object of Calculator class from MyPackage
        Calculator obj = new Calculator();

        // Calling methods of Calculator class from MyPackage
        obj.add(10, 5);
        obj.subtract(10, 5);
        obj.multiply(10, 5);
        obj.divide(10, 5);
    }
}