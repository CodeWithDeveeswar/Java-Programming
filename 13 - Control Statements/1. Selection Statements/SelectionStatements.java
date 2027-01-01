// 13. Control Statements -> Selection Statements

public class SelectionStatements {
    // Selection Statements

    //  -> Selection statements are decision-making statements
    //     used to execute different blocks of code based on specified conditions.

    // 1. if statement
    //     -> Executes a block of code only when the condition is true.

    // 2. if-else statement
    //     -> Executes the if block when the condition is true.
    //     -> Otherwise, executes the else block.

    // 3. if-else-if ladder statement
    //     -> Checks multiple conditions one by one.
    //     -> Executes the block of the first true condition.

    // 4. nested if statement
    //     -> An if statement inside another if statement.
    //     -> The inner if condition is checked only when the outer if condition is true.

    // 5. switch statement
    //     -> Used to execute one block of code based on matching case values.
    //     -> Executes the default block if no case matches.
    //     -> break is used to terminate the switch block.
    
    // -----------------------------------------------------------------------------------

    public static void main(String[] args) {
        // 1. if statement

        int mark = 60;

        if (mark >= 45) {
            System.out.println("Pass");
        }

        System.out.println();

        // -------------------------------------------------------------------------------

        // 2. if-else statement

        int mark1 = 40;

        if (mark1 >= 45) {
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }

        System.out.println();

        // -------------------------------------------------------------------------------

        // 3. if-else-if ladder statement

        int mark2 = 70;

        if (mark2 >= 90 && mark2 <= 100) {
            System.out.println("O Grade");
        }
        else if (mark2 >= 80 && mark2 < 90) {
            System.out.println("A Grade");
        }
        else if (mark2 >= 70 && mark2 < 80) {
            System.out.println("B Grade");
        }
        else if (mark2 >= 60 && mark2 < 70) {
            System.out.println("C Grade");
        }
        else {
            System.out.println("Fail");
        }

        System.out.println();

        // -------------------------------------------------------------------------------

        // 4. nested if statement
        
        int mark3 = 95;
        int per = 85;
        int rank = 5;

        if (mark3 >= 90) {
            System.out.println("First round selected");

            if (per >= 70) {
                System.out.println("Second round selected");

                if (rank < 5) {
                    System.out.println("Third round selected");
                } 
                else {
                    System.out.println("Third round not selected");
                }
            }
            else {
                System.out.println("Second round not selected");
            }
        } 
        else {
            System.out.println("First round not selected");
        }

        System.out.println();
    
        // -------------------------------------------------------------------------------

        // 5. switch statement

        byte num = 5;

        switch (num) {
            case 1:
                System.out.println("One");
                break;

            case 2:
                System.out.println("Two");
                break;
        
            case 3:
                System.out.println("Three");
                break;

            default:
                System.out.println("Not found");
                break;
        }
    }
}
