// 7. Operators -> Shift Operators

public class ShiftOperators {
    // Shift Operators

    // 1. Left Shift Operator (<<)
    //     -> Moves bits to the left (multiplies by 2 raised to the power of shift positions).

    // 2. Right Shift Operator (>>)
    //     -> Moves bits to the right (divides by 2 raised to the power of shift positions).

    public static void main(String[] args) {
        int a = 10;

        System.out.println(a << 3); // 80
        System.out.println(a >> 3); // 1
    }
}

// 1. Left Shift (<<)
//    a = 10 (00001010)
//    a << 3 ==> a * 2 ^ 3
//           ==> 10 * 8
//           ==> 80 (01010000)


// 2. Right Shift (>>)
//    a = 10 (00001010)
//    a >> 3 ==> a / 2 ^ 3
//           ==> 10 / 8
//           ==> 1 (00000001)