// 6. Local Variable

public class LocalVariable {
    int a = 100; // instance variable
    int b;       // instance variable (int default value is 0)       

    static String name = "Java"; // static variable
    static String s;             // static variable (String default value is null)

    public static void main(String[] args) {
        // object creation
        LocalVariable obj = new LocalVariable(); 
        
        // access instance variable using object reference
        System.out.println(obj.a);
        System.out.println(obj.b);

        // access static variable using class name
        System.out.println(LocalVariable.name);
        System.out.println(LocalVariable.s);

        float c = 10.5f;  // local variable
        System.out.println(c);
    }
}