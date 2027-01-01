// 13. Control Statements -> Jumping Statements

public class JumpingStatements {
    // Jumping Statements

    //  -> Jumping statements are used to transfer control
    //     from one part of the program to another.

    // 1. break statement
    //     -> Terminates the loop or switch statement.

    // 2. continue statement
    //     -> Skips the current iteration and moves to the next iteration of the loop.

    // 3. return statement
    //     -> Terminates the execution of the current method.
    //     -> Can also return a value to the calling method.

    // --------------------------------------------------------------------------------

    public static void main(String[] args) {
        // 1. break statement
        
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break; 
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // ----------------------------------------------------------------------------

        // 2. continue statement

        for (int j = 1; j <= 10; j++) {
            if (j == 5) {
                continue; 
            }
            System.out.print(j + " ");
        }
    }
}