public class Constructor {
    int id;
    String name;

    // No-Arguments Constructor
    Constructor() {
        id = 100;
        name = "Phavalan";
        System.out.println(id + " " + name);
    }

    // Parameterized Constructor
    Constructor(int student_id, String student_name){
        id = student_id;
        name = student_name;
        System.out.println("Student " + name + " details collected");
    }

    public static void main(String[] args) {
        Constructor obj = new Constructor();

        Constructor obj1 = new Constructor(101, "Deveeswar");
        Constructor obj2 = new Constructor(102, "Sentamizh");
        Constructor obj3 = new Constructor(103, "Jaiyanth");

        System.out.println(obj1.id + " " + obj1.name);
        System.out.println(obj2.id + " " + obj2.name);
        System.out.println(obj3.id + " " + obj3.name);
    }
}