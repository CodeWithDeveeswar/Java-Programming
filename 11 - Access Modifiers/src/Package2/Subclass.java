package Package2;

import Package1.AccessModifiers;

public class Subclass extends AccessModifiers {

    public static void main(String[] args) {
        Subclass obj = new Subclass();

        // Accessing public variable from another package.
        System.out.println(obj.a); 

        // Accessing protected variable from another package through inheritance.
        System.out.println(obj.b); 
   
        // Default and private variables cannot be accessed from another package.
        // System.out.println(obj.c); // Error
        // System.out.println(obj.d); // Error

        // Accessing public method from another package.
        obj.publicMethod();

        // Accessing protected method from another package through inheritance.
        obj.protectedMethod();

        // Default and private methods cannot be accessed from another package.
        // obj.defaultMethod(); // Error
        // obj.privateMethod(); // Error
    }
}