// 8. Methods -> Predefined Methods

public class Pre_Defined_Methods {
    // Predefined Methods

    //  -> Predefined methods are already defined in Java libraries.
    //  -> We can directly use these methods by calling their names.
    
    // I. Math Class Methods

    // 1. Math.max()  -> Returns the maximum value between two numbers.
    // 2. Math.min()  -> Returns the minimum value between two numbers.
    // 3. Math.sqrt() -> Returns the square root of a number.
    // 4. Math.abs()  -> Returns the absolute (positive) value of a number.

    // II. String Class Methods

    // 5. length()      -> Returns the number of characters in a string.
    // 6. replace()     -> Replaces the specified old character or string with a new one.
    // 7. toUpperCase() -> Converts all characters into uppercase.
    // 8. toLowerCase() -> Converts all characters into lowercase.

    // Math and String classes belong to java.lang package (Automatically imported by Java).

    public static void main(String[] args) {
        System.out.println(Math.max(20, 10)); // 20
        System.out.println(Math.min(20, 10)); // 10
        System.out.println(Math.sqrt(16));    // 4.0
        System.out.println(Math.abs(-16));    // 16

        System.out.println("Methods".length());                   // 7
        System.out.println("Methods".replace("Methods", "Java")); // Java
        System.out.println("Methods".toUpperCase());              // METHODS
        System.out.println("Methods".toLowerCase());              // methods
    }
}