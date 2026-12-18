// 7. Operators -> Assignment Operators

public class AssignmentOperators {
    public static void main(String[] args) {
        // Assignment Operators

        // 1. Simple Assignment Operator (=)
        //     -> Assigns the right-side value to the left-side variable.

        // 2. Addition Assignment Operator (+=)
        //     -> Adds the right-side value to the left-side variable.

        // 3. Subtraction Assignment Operator (-=)
        //     -> Subtracts the right-side value from the left-side variable.

        // 4. Multiplication Assignment Operator (*=)
        //     -> Multiplies the left-side variable by the right-side value.

        // 5. Division Assignment Operator (/=)
        //     -> Divides the left-side variable by the right-side value.

        // 6. Modulus Assignment Operator (%=)
        //     -> Assigns the remainder after division to the left-side variable.

        // 7. Left Shift Assignment Operator (<<=)
        //     -> Shifts bits to the left and assigns the result.

        // 8. Right Shift Assignment Operator (>>=)
        //     -> Shifts bits to the right and assigns the result.

        int a = 10;

        a += 10; // a = 10 + 10 = 20
        System.out.println(a);

        a -= 5;  // a = 20 - 5 = 15
        System.out.println(a);

        a *= 5;  // a = 15 * 5 = 75
        System.out.println(a);

        a /= 5;  // a = 75 / 5 = 15
        System.out.println(a);

        a %= 4;  // a = 15 % 4 = 3
        System.out.println(a);

        a <<= 3; // a = 3 * 2^3 = 24
        System.out.println(a);

        a >>= 3; // a = 24 / 2^3 = 3
        System.out.println(a);

        // --------------------------------------------------------------------------------

        // A) Implicit Type Casting
        //     -> Automatically converts one data type into another.

        byte b = 10;
        byte c = 10;

        b++;    // b = 10 + 1 = 11
        System.out.println(b); 

        c += 1; // c = 10 + 1 = 11
        System.out.println(c);

        // --------------------------------------------------------------------------------

        // B) Explicit Type Casting
        //     -> Manually converts one data type into another using the casting operator.
        
        byte d = 10;

        // d = d + 1; // Compilation error (int cannot be converted to byte)

        d = (byte)(d + 1); 
        // d = (byte)(10 + 1) 
        // d = (byte)(11) 
        // d = 11
        System.out.println(d); 
    }
}