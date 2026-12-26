// 8. Methods -> User Defined Methods

public class User_Defined_Methods {
    // User Defined Methods

    // -> User-defined methods are methods created by the programmer.
    // -> We can call these methods whenever required in the program.
    // -> They help in code reusability and reduce code duplication.

    // Method Characteristics or Types of User-Defined Methods
    
    // 1. Non-Return Type Without Argument
    //     -> Does not return any value and does not accept any arguments.

    // 2. Return Type Without Argument
    //     -> Returns a value but does not accept any arguments.

    // 3. Return Type With Argument
    //     -> Returns a value and accepts arguments.

    // 4. Non-Return Type With Argument
    //     -> Does not return any value but accepts arguments.

    int id = 1982005;
    static String name = "Kavya";

    // 1. Non-Return Type Without Argument
    public void add(){
        int a = 10;
        int b = 20;
        System.out.println(a + b);

        System.out.println("Instance Method: " + id + " " + name);
    }

    // 2. Return Type Without Argument
    public int sub(){
        int a = 30;
        int b = 20;
        return a - b;
    }

    // 3. Return Type With Argument
    public static String hello(String s){
        User_Defined_Methods obj1 = new User_Defined_Methods();

        System.out.println("Static Method: " + obj1.id + " " + name);

        return s;
    } 
    
    // 4. Non-Return Type With Argument
    public void displayDetails(int age, String name, char grade){
        System.out.println("Name: " + name + ", Age: " + age + ", Grade: " + grade);
    } 

    public static void main(String[] args) {
        User_Defined_Methods obj = new User_Defined_Methods();

        // Calling Non-Return Type Without Argument
        obj.add();

        // Calling Return Type Without Argument
        int sub = obj.sub();
        System.out.println(sub);

        // Calling Return Type With Argument
        System.out.println(hello("Hello Deveeswar"));
        System.out.println(hello("You are learning Methods in Java"));

        // Calling Non-Return Type With Argument
        obj.displayDetails(24, "Deveeswar", 'A');
    }
}

// Accessing Variables in Static and Non-Static Methods

// ---------------------------------------------------------------------
//  Variable Type            Method Type
// ---------------------------------------------------------------------
//  Instance Variable   ->   Instance Method (Directly access)
//  Instance Variable   ->   Static Method   (Create object and access)
//  Static Variable     ->   Instance Method (Directly access)
//  Static Variable     ->   Static Method   (Directly access)
// ---------------------------------------------------------------------