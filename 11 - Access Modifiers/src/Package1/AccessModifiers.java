// 11. Access Modifiers

package Package1;

public class AccessModifiers {
    // Access Modifiers
    
    //  -> Access modifiers are used to specify the visibility (accessibility)
    //     of classes, variables, methods, and constructors.
    
    // Types of Access Modifiers

    // 1. Public Access Modifier (public)
    //     -> Accessible from anywhere.

    // 2. Protected Access Modifier (protected)
    //     -> Accessible within the same package and outside the package through inheritance.

    // 3. Default Access Modifier (No Keyword)
    //     -> Accessible only within the same package.

    // 4. Private Access Modifier (private)
    //     -> Accessible only within the same class.
    
    // Access Modifier | Within Class | Within Package | Other Package Subclass | Other Package Non-Subclass
    // ----------------|--------------|----------------|------------------------|----------------------------
    // public          | Yes          | Yes            | Yes                    | Yes
    // protected       | Yes          | Yes            | Yes                    | No
    // default         | Yes          | Yes            | No                     | No
    // private         | Yes          | No             | No                     | No
    
    // ------------------------------------------------------------------------------------------------------

    // Variables with different access modifiers

    public int a = 10;
    protected int b = 20;
    int c = 30;
    private int d = 40;

    // Methods with different access modifiers

    public void publicMethod() {
        System.out.println("Public Method");
    }

    protected void protectedMethod() {
        System.out.println("Protected Method");
    }

    void defaultMethod() {
        System.out.println("Default Method");
    }

    private void privateMethod() {
        System.out.println("Private Method");
    }

    public static void main(String[] args) {
        AccessModifiers obj = new AccessModifiers();

        // Accessing variables within the same class
        System.out.println(obj.a); // public variable
        System.out.println(obj.b); // protected variable
        System.out.println(obj.c); // default variable
        System.out.println(obj.d); // private variable

        // Accessing methods within the same class
        obj.publicMethod();    // public variable   
        obj.protectedMethod(); // protected variable
        obj.defaultMethod();   // default variable
        obj.privateMethod();   // private variable
    }
}