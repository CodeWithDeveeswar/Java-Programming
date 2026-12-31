// 13. Control Statements -> Jumping Statements

public class JumpingStatements {
    public static void main(String[] args) {
        // break using for loop
        
        for (int i = 1; i <= 10; i++) {
            
            if (i == 5) {
                break;
            }
            
            System.out.println(i);
        }
        
        System.out.println(); 
        
        // --------------------------------------------

        // break using while loop
        
        int i = 1;
        
        while (i <= 10) {
            
            if (i == 5) {
                break;
            }
            
            System.out.println(i);
            i++;
        }
        
        System.out.println(); 
        
        // --------------------------------------------

        // continue using for loop

        for (int j = 1; j <= 10; j++) {

            if (j == 5) {
                continue;
            }

            System.out.println(j);
        }

        System.out.println(); 

        // --------------------------------------------

        // continue using while loop

        int k = 1;

        while (k <= 10) {

            if (k == 5) {
                k++;
                continue;
            }

            System.out.println(k);
            k++;
        }
    }
}