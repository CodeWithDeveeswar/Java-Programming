// 4. Instance Variable

public class InstanceVariable {
    int a = 100; // instance variable
    int b;       // instance variable (int default value is 0)
    
    public static void main(String[] args) {
        // Object creation
        InstanceVariable obj = new InstanceVariable(); 
        
        // Access instance variable using object reference
        System.out.println(obj.a);
        System.out.println(obj.b);
    }
}