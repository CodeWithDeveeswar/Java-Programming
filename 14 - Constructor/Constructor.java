// 14. Constructor

public class Constructor {
    // Types of Constructors

    // 1. Default Constructor
    //     -> Automatically provided by the compiler when no constructor is defined.

    // 2. No-Arguments Constructor
    //     -> A constructor defined by the programmer without parameters.

    // 3. Parameterized Constructor
    //     -> A constructor defined with parameters to initialize objects.

    // --------------------------------------------------------------------------------

    int id;
    String name;

    // No-Arguments Constructor
    Constructor() {
        System.out.println("No-Arguments Constructor called\n");
    }

    // Parameterized Constructor
    Constructor(int student_id, String student_name){
        id = student_id;
        name = student_name;
        System.out.println("Student " + name + " details collected");
    }

    public static void main(String[] args) {
        // Calling No-Arguments Constructor
        new Constructor();
    
        // Calling Parameterized Constructor
        Constructor obj1 = new Constructor(101, "Deveeswar");
        Constructor obj2 = new Constructor(102, "Sentamizh");
        Constructor obj3 = new Constructor(103, "Jaiyanth");

        // Displaying object values
        System.out.println(obj1.id + " " + obj1.name);
        System.out.println(obj2.id + " " + obj2.name);
        System.out.println(obj3.id + " " + obj3.name);
    }
}