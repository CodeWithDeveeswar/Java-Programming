// 3. Data Types

public class DataTypes {
    public static void main(String[] args) {
        // 1. PRIMITIVE DATA TYPES

        // byte: Stores whole numbers from -128 to 127 (1 byte)
        byte myByte = 100;

        // short: Stores whole numbers from -32,768 to 32,767 (2 bytes)
        short myShort = 5000;

        // int: Stores standard whole numbers (4 bytes)
        int myInt = 100000;

        // long: Stores very large whole numbers, ends with 'L' (8 bytes)
        long myLong = 15000000000L;

        // float: Stores fractional numbers up to 6-7 decimal digits, ends with 'f' (4 bytes)
        float myFloat = 4.1234567890f;

        // double: Stores fractional numbers up to 15-16 decimal digits (8 bytes)
        double myDouble = 46.1234567890123456789;

        // char: Stores a single character/letter inside single quotes (2 bytes)
        char myChar = 'A';

        // boolean: Stores only true or false values (1 bit)
        boolean myBoolean = true;

        // -----------------------------------------------------------------------------------

        // 2. NON-PRIMITIVE DATA TYPES

        // String: Stores a sequence of characters inside double quotes
        String myText = "Hello Java!";

        // -----------------------------------------------------------------------------------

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