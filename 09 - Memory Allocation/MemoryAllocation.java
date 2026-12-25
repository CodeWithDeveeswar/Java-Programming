// 9. Memory Allocation

public class MemoryAllocation {
    // Memory Allocation
    
    //  -> Memory allocation is the process of allocating memory to variables, objects and methods.
    //  -> JVM divides memory into different areas to execute a Java program.

    // 1. Method Area (Class Area)
    //     -> Stores class information, method information, static variables and bytecode.

    //     | Variable / Method | Value |
    //     |-------------------|-------|
    //     | b                 | 20    |
    //     | main()            |       |
    //     | add()             |       |

    // 2. Heap Memory
    //     -> Stores objects and instance variables.
    //     -> Memory is allocated dynamically when objects are created using the new keyword.

    //     | Address | Object Variable | Value |
    //     |---------|-----------------|-------|
    //     | 1000    | a               | 10    |

    // 3. Stack Memory
    //     -> Stores method execution details and local variables.
    //     -> Each method call creates a separate stack frame.
    //     -> Stack memory is automatically cleared when method execution is completed.

    //     | Method | Variable | Value |
    //     |--------|----------|-------|
    //     | main() | obj      | 1000  |
    //     | add()  | c        | 30    |

    // 4. PC Register (Program Counter Register)
    //     -> Stores the address of the currently executing JVM instruction for each thread.

    // 5. Native Method Stack
    //     -> Used to execute native methods written in languages like C and C++.
    //     -> Native methods are methods implemented in languages other than Java.
    //     -> Java uses JNI (Java Native Interface) to interact with native methods.

    // ---------------------------------------------------------------------------------------------

    int a = 10;        // Instance Variable (Heap Memory)
    static int b = 20; // Static Variable (Method Area)

    void add(){
        int c = a + b; // Local Variable (Stack Memory)
        System.out.println(c);
    }

    public static void main(String[] args) {
        // Object created in Heap Memory
        MemoryAllocation obj = new MemoryAllocation(); 

        // Method call (Stack Memory)
        obj.add(); // 30

        // Accessing Instance Variable
        System.out.println(obj.a); // 10

        // Accessing Static Variable
        System.out.println(b);     // 20
    }
}   