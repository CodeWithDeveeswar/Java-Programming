// Instance Vs Static Variable

public class InstanceVsStatic {
    int var1 = 1000;        // instance variable
    static int var2 = 2000; // static variable

    public static void main(String[] args) {
        // creating first object
        InstanceVsStatic obj = new InstanceVsStatic();

        System.out.println("Instance Variable: " + obj.var1); 
        System.out.println("Static Variable: " + var2);

        // modifying variables
        obj.var1 = 111;
        var2 = 222;

        System.out.println("Instance Variable: " + obj.var1);
        System.out.println("Static Variable: " + var2);

        // creating second object
        InstanceVsStatic obj1 = new InstanceVsStatic();

        System.out.println("Instance Variable: " + obj1.var1);
        // System.out.println("Static Variable: " + obj1.var2);
        System.out.println("Static Variable: " + InstanceVsStatic.var2);
    }
}