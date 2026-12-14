// 7. Operators -> Unary Operators

public class UnaryOperators {
    public static void main(String[] args) { 
        // Unary Operators

        // 1. Increment Operator (++)
        //     -> Pre-Increment (++a)
        //     -> Post-Increment (a++)

        // 2. Decrement Operator (--)
        //     -> Pre-Decrement (--a)
        //     -> Post-Decrement (a--)

        // --------------------------------------------------------------

        // Case 1: Inside println(): Pre and Post give DIFFERENT results

        // 1. Pre-Increment (++a): Add 1 first, then print  
        int a = 10;
        System.out.println(++a); // 11

        // 2. Post-Increment (b++): Print first, then add 1
        int b = 20;
        System.out.println(b++); // 20
        System.out.println(b);   // 21

        // 3. Pre-Decrement (--c): Subtract 1 first, then print
        int c = 10;
        System.out.println(--c); // 9

        // 4. Post-Decrement (d--): Print first, then subtract 1
        int d = 10;
        System.out.println(d--); // 10
        System.out.println(d);   // 9

        // --------------------------------------------------------------
   
        // Case 2: Outside println(): Pre and Post give the SAME result

        // 1. Post-Increment (e++): Add 1, then print
        int e = 30;
        e++;
        System.out.println(e);   // 31

        // 2. Pre-Increment (++f): Add 1, then print
        int f = 25;
        ++f;
        System.out.println(f);   // 26

        // 3. Post-Decrement (g--): Subtract 1, then print
        int g = 30;
        g--;
        System.out.println(g);   // 29

        // 4. Pre-Decrement (--h): Subtract 1, then print
        int h = 25;
        --h;
        System.out.println(h);   // 24
    }
}