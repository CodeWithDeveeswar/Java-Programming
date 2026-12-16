// 7. Operators -> Logical Operators

public class LogicalOperators {
    public static void main(String[] args) {
        // Logical Operators (Return Boolean Value)

        // 1. Logical AND Operator (&&)
        //     -> It will return true if both conditions are true.

        // 2. Logical OR Operator (||)
        //     -> It will return true if any one condition is true.

        // 3. Logical NOT Operator (!)
        //     -> It will reverse the result (returns false if true and true if false).

        // Short-Circuit Evaluation
        //     -> AND (&&) will not check the second condition if the first is false.
        //     -> OR (||) will not check the second condition if the first is true.

        int a = 10;
        int b = 20;
        int c = 30;

        System.out.println(a < b && b < c);   // true
        System.out.println(a > b && b < c);   // false
        System.out.println(a > b && b < ++c); // false (Second condition is not evaluated)
        System.out.println(c);                // 30

        System.out.println(a < b || b < c);   // true
        System.out.println(a > b || b < c);   // true
        System.out.println(a > b || b < ++c); // true (Second condition is evaluated)
        System.out.println(c);                // 31

        System.out.println(!(a < b && b < c)); // false
        System.out.println(!(a > b && b < c)); // true
    }
}