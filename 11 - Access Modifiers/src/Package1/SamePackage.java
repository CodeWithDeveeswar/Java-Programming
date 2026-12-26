package Package1;

public class SamePackage {
    public static void main(String[] args) {
        AccessModifiers obj = new AccessModifiers();

        // Accessing Variables within the Same Package.
        System.out.println(obj.a); // public variable
        System.out.println(obj.b); // protected variable
        System.out.println(obj.c); // default variable

        // Private variable cannot be accessed outside its class.
        // System.out.println(obj.d); // Error

        // Accessing Methods within the Same Package.
        obj.publicMethod();    // public method
        obj.protectedMethod(); // protected method
        obj.defaultMethod();   // default method

        // Private method cannot be accessed outside its class.
        // obj.privateMethod(); // Error
    }
}