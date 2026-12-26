package Package2;

import Package1.AccessModifiers;

public class NonSubclass {
    public static void main(String[] args) {
        AccessModifiers obj = new AccessModifiers();

        // Accessing public variable from another package.
        System.out.println(obj.a); 

        // Protected, default and private variables cannot be accessed from another package.
        // System.out.println(obj.b); // Error
        // System.out.println(obj.c); // Error
        // System.out.println(obj.d); // Error

        // Accessing public method from another package.
        obj.publicMethod();

        // Protected, default and private methods cannot be accessed from another package.
        // obj.protectedMethod(); // Error
        // obj.defaultMethod();   // Error
        // obj.privateMethod();   // Error
    }
}