package com.ok.javainonevideo.datatypes;

public class Test {
    public static void main(String[] args) {
        System.out.println("Ok");
        int a = 1;  // 4 byte
        byte b = 1; // 1 byte
        short c = 1; // 2 byte
        long d = 9223372036854775807L;  // 8 byte

        float e = 6.4678726798f; // 4 byte
        double f = 8.892627673258227927;  // 8 byte

        boolean isAdult = false; // 1 bit
        isAdult = true;

        char sumit = 'a'; // range of char => 0 to 65535  ( 2 bytes )
        // common ASCII -> ( 0 to 127 )

        System.out.println(a + c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(isAdult);
        System.out.println( (int) sumit);

        System.out.println((char) 10017);
        System.out.println();

        System. out.println("Widening conversion Example:");  // implicit conversion
        System.out.println("---------------- ");
        byte byteValue = 10; // 1 byte  // cup
        short shortValue = byteValue; // 2 bytes  // glass
        int intValue = shortValue; // 4 bytes  // jug
        long longValue = intValue; // 8 bytes  // bucket
        float floatValue = longValue; // 4 bytes
        double doubleValue = floatValue; // 8 bytes
        System.out.println("int: " + intValue);
        System. out.println("Long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
        System.out.println();

        System. out.println("Narrowing conversion Example:");
        System. out.println("-----------");
        double doubleValue2 = 123.456;
        float floatValue2 = (float) doubleValue2; // Narrowing conversion from double to float
        long longValue2 = (long) floatValue2; // Narrowing conversion from float to long
        int intValue2 = (int) longValue2; // Narrowing conversion from long to int
        System.out.println("double: " + doubleValue2);
        System.out.println("float: " + floatValue2);
        System. out.println("Long: " + longValue2) ;
        System.out.println("int: " + intValue2);
        System. out.println();

        String s1 = "Hello";  // String literal
        String s2 = new String("Hello");  // Using constructor


        int x = 1;  // stack & heap ( string pool )
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String( "Hello");
        System.out.println(str1 == str2); // true (same reference in pool)
        System.out.println(str1 == str3); // false (different objects)
        System.out.println(str1.equals(str3)); // true (same content)

        // String Immutability
        String name = "John";
        name.toUpperCase();
        System.out.println(name); // Still prints "John"
        // Correct way
        name = name.toUpperCase(); // Creates new string

        String text = "Hello World";
        // Length
        System.out.println(text.length()); // 11
        // Accessing characters
        System.out.println(text.charAt(0)); // 'H'
        // Substring
        System.out.println(text.substring(0,5)); // "Hello"
        // Contains, startswith, endswith
        System.out.println(text.contains("World")); // true
        // Replace
        String newText = text.replace ("World", "Java");
        System.out.println(newText);

        int p = 5 + 5; // result is 10
        int q = 10 - 4; // result is 6
        int r = 6 * 7; // result is 42
        int s = 10 / 3; // result is 3 (integer division)
        double t = 10.0 / 3.0; // result is 3.333... (floating-point division)
        int u = 10% 3; // result is 1

        p += 5; // a is now 15
        p -= 3; // a is now 12
        p *= 2; // a is now 24
        p /=4; // a is now 6
        p %= 4; // a is now 2

        p++; // post increment
        ++p; // pre increment
        p--; // post decrement
        --p; // pre decrement/


        // Bitwise Operator
        a = 5; // 0101
        b = 3; // 0011

        // AND operator (&)
        System.out.println("AND Operation:");
        System.out.println("5 & 3 = " + (a & b));
        System. out.println("Binary" + Integer.toBinaryString(a & b));

        // OR operator (|)
        System. out.println("\nOR Operation:");
        System.out.println("5 | 3 = " + (a | b));
        System.out.println("Binary: " + Integer.toBinaryString(a | b));

        // XOR operator (^)
        System.out.println("\nXOR Operation:");
        System.out.println("5 ^ 3 = " + (a ^ b));
        System.out.println("Binary: " + Integer.toBinaryString( a ^ b)) ;

        // NOT operator (~)
        System.out.println("\nNOT Operation:");
        System. out.println("~5="+ (~a));
        System. out.println("Binary: " + Integer.toBinaryString(~a));

        // Left shift (<)
        System.out.println("\nLeft Shift:");
        System.out.println("5 << 1 = " + (a << 1));
        System.out.println("Binary: " + Integer.toBinaryString( a << 1));

        // Right shift (>)
        System.out.println("\nRight Shift:");
        System.out.println("5 << 1 = " + (a >> 1));
        System.out.println("Binary: " + Integer.toBinaryString( a >> 1));

        System.out.println();


        // conditional statements
        int day = 7;
        String dayName;
        if (day == 1) {
            dayName = "Monday";
        } else if (day == 2) {
            dayName = "Tuesday";
        }else if (day == 3) {
            dayName = "Wednesday";
        } else if (day == 4) {
            dayName = "Thursday";
        } else if (day == 5) {
            dayName = "Friday";
        } else if (day == 6) {
            dayName = "Saturday";
        } else if (day == 7) {
            dayName = "Sunday";
        } else {
            dayName = "Invalid day";
        }
        System.out.println(dayName);

        switch(day) {

            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tue";
                break;
            case 3:
                dayName = "Wed";
                break;
            case 4:
                dayName = "Thr";
                break;
            case 5:
                dayName = "Fri";
                break;
            case 6:
                dayName = "Sat";
                break;
            case 7:
                dayName = "Sun";
                break;
            default:
                dayName = "Invalid";

        }
        System.out.println(dayName);







    }
}
