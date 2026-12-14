// 7. Operators -> Unary Operator

public class UnaryOperator {
    public static void main(String[] args) { 
        // Unary Operator

        // 1. Increment Operator (++)
        //      -> Pre-Increment (++a)
        //      -> Post-Increment (a++)

        // 2. Decrement Operator (--)
        //      -> Pre-Decrement (--a)
        //      -> Post-Decrement (a--)

        // --------------------------------------------------------------

        // 1. Pre-Increment (++a)
        // First increment the value by 1, then print the updated value.  
        int a = 10;
        System.out.println(++a); // 11

        // 2. Post-Increment (b++)
        // First print the current value, then increment the value by 1.
        int b = 20;
        System.out.println(b++); // 20
        System.out.println(b);   // 21

        // 3. Pre-Decrement (--c)
        // First decrement the value by 1, then print the updated value.
        int c = 10;
        System.out.println(--c); // 9

        // 4. Post-Decrement (d--)
        // First print the current value, then decrement the value by 1.
        int d = 10;
        System.out.println(d--); // 10
        System.out.println(d);   // 9

        // --------------------------------------------------------------
   
        // 1. Post-Increment (e++)
        // Increment the value by 1, then print the updated value.
        int e = 30;
        e++;
        System.out.println(e);   // 31

        // 2. Pre-Increment (++f)
        // Increment the value by 1, then print the updated value.
        int f = 25;
        ++f;
        System.out.println(f);   // 26

        // 3. Post-Decrement (g--)
        // Decrement the value by 1, then print the updated value.
        int g = 30;
        g--;
        System.out.println(g);   // 29

        // 4. Pre-Decrement (--h)
        // Decrement the value by 1, then print the updated value.
        int h = 25;
        --h;
        System.out.println(h);   // 24
    }
}