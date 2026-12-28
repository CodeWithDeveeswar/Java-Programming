// 3. Data Types

public class DataTypes {
    // Data Types

    //  -> Data types specify the size and type of the value a variable can store.
    
    // Types of Data Types
    
    // I. Primitive Data Types
    
    //     1. Integer Data Types        -> byte, short, int, long 
    //     2. Floating-Point Data Types -> float, double
    //     3. Character Data Type       -> char
    //     4. Boolean Data Type         -> boolean
    
    // II. Non-Primitive Data Types     -> String, Array, Class, Interface, Object
    
    // --------------------------------------------------------------------------------

    // I. PRIMITIVE DATA TYPES
    //     -> Primitive data types are predefined data types.
    //     -> Their sizes are fixed except boolean.

    // A. Integer Data Types 
    //     -> Integer data types are signed data types.
    //     -> They can store both positive and negative whole numbers.

    //    1. byte
    //        -> Stores whole numbers from -128 to 127.
    //        -> Default value: 0.
    //        -> Size: 1 byte (8 bits).

    //    2. short
    //        -> Stores whole numbers from -32,768 to 32,767.
    //        -> Default value: 0.
    //        -> Size: 2 bytes (16 bits).

    //    3. int
    //        -> Stores standard whole numbers from -2^31 to 2^31 - 1.
    //        -> Default value: 0.
    //        -> Size: 4 bytes (32 bits).

    //    4. long
    //        -> Stores very large whole numbers from -2^63 to 2^63 - 1.
    //        -> Must end with 'L' or 'l'.
    //        -> Default value: 0L.
    //        -> Size: 8 bytes (64 bits).

    // B. Floating-Point Data Types

    //    5. float
    //        -> Stores floating-point numbers up to 6-7 significant decimal digits.
    //        -> Must end with 'f' or 'F'.
    //        -> Default value: 0.0f.
    //        -> Size: 4 bytes (32 bits).

    //    6. double
    //        -> Stores floating-point numbers up to 15-16 significant decimal digits.
    //        -> Default data type for decimal literals.
    //        -> Default value: 0.0d.
    //        -> Size: 8 bytes (64 bits).
    
    // C. Character Data Type
    
    //    7. char
    //        -> Stores a single character/letter inside single quotes.
    //        -> Default value: '\u0000' (Null character).
    //        -> Size: 2 bytes (16 bits).
    
    // D. Boolean Data Type
    
    //    8. boolean
    //        -> Stores only true or false values.
    //        -> Default value: false.
    //        -> Size: JVM-dependent.
    
    // --------------------------------------------------------------------------------

    // II. NON-PRIMITIVE DATA TYPES
    //     -> Non-primitive data types store references to objects.
    //     -> Their size is not fixed.

    //     1. String
    //         -> Stores a sequence of characters inside double quotes.
    //         -> Default value: null.

    // --------------------------------------------------------------------------------

    public static void main(String[] args) {
        // I. Primitive Data Types

        // Integer Data Types
        byte myByte = 100;
        short myShort = 5000;
        int myInt = 100000;
        long myLong = 15000000000L;

        // Floating-Point Data Types
        float myFloat = 4.1234567890f;
        double myDouble = 46.1234567890123456789;

        // Character Data Type
        char myChar = 'A';

        // Boolean Data Type
        boolean myBoolean = true;

        // II. Non-Primitive Data Type

        // String Data Type
        String myText = "Hello Java!";

        System.out.println("Byte value: " + myByte);       // 100
        System.out.println("Short value: " + myShort);     // 5000
        System.out.println("Integer value: " + myInt);     // 100000
        System.out.println("Long value: " + myLong);       // 15000000000
        System.out.println("Float value: " + myFloat);     // 4.1234565
        System.out.println("Double value: " + myDouble);   // 46.123456789012344
        System.out.println("Character value: " + myChar);  // A
        System.out.println("Boolean value: " + myBoolean); // true
        System.out.println("String value: " + myText);     // Hello Java!
    }
}

// --------------------------------------------------------------------------------

// Calculate the range of signed data types (byte, short, int, long)

// Formula: -2^(n-1) to 2^(n-1) - 1

// 1. byte Data Type
// 1 byte = 8 bits
// n = 8
// Range = -2^(8-1) to 2^(8-1) - 1
//       = -2^7 to 2^7 - 1
//       = -128 to 127

// 2. short Data Type
// 2 bytes = 16 bits
// n = 16
// Range = -2^(16-1) to 2^(16-1) - 1
//       = -2^15 to 2^15 - 1
//       = -32,768 to 32,767

// 3. int Data Type
// 4 bytes = 32 bits
// n = 32
// Range = -2^(32-1) to 2^(32-1) - 1
//       = -2^31 to 2^31 - 1
//       = -2,147,483,648 to 2,147,483,647

// 4. long Data Type
// 8 bytes = 64 bits
// n = 64
// Range = -2^(64-1) to 2^(64-1) - 1
//       = -2^63 to 2^63 - 1
//       = -9,223,372,036,854,775,808 to
//          9,223,372,036,854,775,807