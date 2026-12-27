// 5. Static Variable

public class StaticVariable {
    int a = 100; // instance variable
    int b;       // instance variable (int default value is 0)       

    static String name = "Java"; // static variable
    static String s;             // static variable (String default value is null)

    public static void main(String[] args) {
        // object creation
        StaticVariable obj = new StaticVariable(); 
        
        // access instance variable using object reference
        System.out.println(obj.a); // 100
        System.out.println(obj.b); // 0

        // access static variable using class name
        System.out.println(StaticVariable.name); // Java
        System.out.println(StaticVariable.s);    // null
    }
}