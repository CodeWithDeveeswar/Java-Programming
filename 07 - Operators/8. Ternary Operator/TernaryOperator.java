// 7. Operators -> Ternary Operator

public class TernaryOperator {
    public static void main(String[] args) {
        // Ternary Operator (?:)

        //  -> It is a shorthand for the if-else statement.
        //  -> Returns the first value if the condition is true.
        //  -> Returns the second value if the condition is false.

        // Syntax: (condition) ? expression1 : expression2;

        int a = 10;
        int b = 20;

        System.out.println((a > b) ? true : false);        // false
        System.out.println((a % 2 == 0) ? "Even" : "Odd"); // Even
    }
}
