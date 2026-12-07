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
        float myFloat = 5.75f;

        // double: Stores fractional numbers up to 15 decimal digits (8 bytes)
        double myDouble = 19.99;

        // char: Stores a single character/letter inside single quotes (2 bytes)
        char myChar = 'A';

        // boolean: Stores only true or false values (1 bit)
        boolean myBoolean = true;


        // 2. NON-PRIMITIVE DATA TYPES

        // String: Stores a sequence of characters inside double quotes
        String myText = "Hello Java!";


        // Printing all variables to the console
        System.out.println("Byte value: " + myByte);
        System.out.println("Short value: " + myShort);
        System.out.println("Integer value: " + myInt);
        System.out.println("Long value: " + myLong);
        System.out.println("Float value: " + myFloat);
        System.out.println("Double value: " + myDouble);
        System.out.println("Character value: " + myChar);
        System.out.println("Boolean value: " + myBoolean);
        System.out.println("String value: " + myText);
    }
}
