// 2. Class and Object

class Student {
    String name = "Deveeswar";
}

public class ClassAndObject {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.name);
    }
}

// Student       --> Class
// new Student() --> Object creation
// Student()     --> Default Constructor
// new           --> Keyword (memory allocation)
// s             --> Reference variable (stores object reference)
// s.name        --> Accessing the object's variable (name)