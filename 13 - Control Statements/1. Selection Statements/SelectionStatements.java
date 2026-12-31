// 13. Control Statements -> Selection Statements

public class SelectionStatements {
    // Selection Statements

    // 1. if statement
    // 2. if-else statement
    // 3. if-else-if ladder statement
    // 4. nested if statement
    // 5. switch statement
    
    public static void main(String[] args) {
        // 1. if statement
        
        int mark = 60;

        if (mark >= 45) {
            System.out.println("Pass");
        }

        // 2. if-else statement

        int mark1 = 40;

        if (mark1 >= 45) {
            System.out.println("Pass");
        }
        else {
            System.out.println("Fail");
        }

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
