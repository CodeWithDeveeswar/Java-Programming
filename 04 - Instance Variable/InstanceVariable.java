// 4. Instance Variable

public class InstanceVariable {
    int a = 100; // instance variable
    int b;       // instance variable (int default value is 0)
    
    public static void main(String[] args) {
        // object creation
        InstanceVariable obj = new InstanceVariable(); 
        
        // access instance variable using object reference
        System.out.println(obj.a); // 100
        System.out.println(obj.b); // 0
    }
}