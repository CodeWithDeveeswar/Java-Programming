// 7. Operators -> Bitwise Operators

public class BitwiseOperators {
    public static void main(String[] args) {
        // Bitwise Operators

        // 1. Bitwise AND Operator (&)
        //     -> Returns 1 if both corresponding bits are 1.

        // 2. Bitwise OR Operator (|)
        //     -> Returns 1 if at least one corresponding bit is 1.

        // 3. Bitwise XOR Operator (^)
        //     -> Returns 1 if corresponding bits are different.

        // 4. Bitwise NOT Operator (~)
        //     -> Reverses all bits (0 becomes 1 and 1 becomes 0).

        // Bitwise Operators (& and |) with Boolean Conditions
        //     -> Both conditions are evaluated (no short-circuit evaluation).

        int a = 4; 
        int b = 5; 
        int c = 6;

        System.out.println(a & b); // 4
        System.out.println(a | b); // 5
        System.out.println(a ^ b); // 1
        System.out.println(~a);    // -5

        System.out.println(a > b & b < ++c); // false (Second condition is evaluated)
        System.out.println(c);               // 7 

        System.out.println(a < b | b < ++c); // true (Second condition is evaluated)
        System.out.println(c);               // 8 
    }
}

// 1. Bitwise AND (&)
//      0100  (4)
//    & 0101  (5)
//    -------
//      0100  (4)

// 2. Bitwise OR (|)
//      0100  (4)
//    | 0101  (5)
//    -------
//      0101  (5)

// 3. Bitwise XOR (^)
//      0100  (4)
//    ^ 0101  (5)
//    -------
//      0001  (1)

// 4. Bitwise NOT (~)
//     4  =  0100
//    ~4  =  1011  (Inverted bits)
//    ~4  = -5
//    Formula: ~a = -(a + 1)
//             ~4 = -(4 + 1) = -5
//             ~4 = -5