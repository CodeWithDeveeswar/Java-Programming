// 13. Control Statements -> Looping Statements

import java.util.Scanner;

public class LoopingStatements {
    // Looping Statements

    // 1. for loop
    // 2. while loop
    // 3. do-while loop
    // 4. for-each loop

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. for loop

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nEnter Username " + i + ":");
            String name = sc.nextLine();

            System.out.println("Hello " + name);
        }

        // 2. while loop

        int i = 1;

        while (i <= 3) {
            System.out.println("\nEnter Subject " + i + " Marks:");
            int marks = sc.nextInt();

            System.out.println("Subject " + i + " Marks: " + marks);

            i++;
        }

        // 3. do-while loop

        int correct_pin = 12345;
        int entered_pin;

        do {
            System.out.println("\nEnter PIN number:");
            entered_pin = sc.nextInt();

            if (entered_pin != correct_pin) {
                System.out.println("Incorrect PIN, try again");
            }

        } while (entered_pin != correct_pin);

        System.out.println("PIN verified, access granted\n");

        // 4. for-each loop

        String[] languages = {"Java", "Python", "C++"};

        for (String lang : languages) {
            System.out.println(lang);
        }

        sc.close();
    }
}