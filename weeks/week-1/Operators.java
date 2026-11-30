/**
 * Operators are used to perform some sort of computation on one or more
 * variables. They are built into the languages, which is different from a
 * traditional function. Unary operators only take in one value, binary
 * operators take in two values, and the ternary operator takes in three values.
 * Regardless of how many values the operator takes, all operators only output a
 * single value.
 */
public class Operators {
    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /**
         * Arithmetic Operators
         * The arithmetic operators are the same ones you are familiar with from math
         * class, with one glaring exception.
         */
        int a = 2;
        int b = 5;
        int c = a + b; // 2 + 5 = 7
        int d = a - b; // 2 - 5 = -3
        int e = a * b; // 2 * 5 = 10
        // In Java, if you divide an integer by another integer, then the result will
        // also be an integer. Instead of rounding to the nearest values, Java will just
        // truncate the decimal part off. For example, 6 / 10 is equal to 0.6, which
        // would normally be rounded up to 1. However, Java just removes the decimal
        // part, meaning the expression 6 / 10 is actually equal to 0. To get the
        // correct result, you need to cast (which is another way of saying "convert")
        // one of the variables to be a floating-point, preferrably a double. The syntax
        // for casting a variable to another type is ([cast-type]) [variable-name]
        // (e.g., `(double) x`). You can only cast between "compatible" types. For
        // example, you can cast an integer to a float and vice-versa, but you can't
        // cast a string to an integer.
        int f = a / b; // 2 / 5 = 0 (NOT 0.4)
        double g = (double) a / b; // 2.0 / 5 = 0.4
        // The modulo (%) operator gives you the remainder of an integer division. It's
        // useful for finding if a number is evenly divisble by another number. For
        // example, to check if a number is divisible by 2, then `n % 2` equals 0.
        int remainder = b % a; // b mod a = 1
        /**
         * Logical Operators.
         * Logical operators are used to compare two diferent boolean values. AND only
         * outputs true if both of the inputs are true. OR only outputs true if either
         * of the outputs are true. NOT inverts the input (e.g., true becomes false and
         * false becomes true).
         */
        boolean isTall = false;
        boolean isStrong = true;
        boolean isBoth = isTall && isStrong; // Logical AND
        boolean isEither = isTall || isStrong; // Logical OR
        boolean isShort = !isTall; // Logical NOT
        /**
         * Equality Operators
         * Equality operators in Java, like in math, are used to compare two different
         * values. The result of an equality operatoris always a boolean.
         */
        boolean isEqual = a == b; // Equality operator.
        boolean isNotEqual = a != b; // Inequality operator./
        boolean greaterThan = a > b; // Greater than operator
        boolean greatherThanOrEqual = a >= b; // Greater than or equal to operator
        boolean lessThan = a < b; // Less than operator.
        boolean lessThanOrEqual = a <= b; // Less than or equal to.
        // NOTE: Equality operator does not work on String, because String is a class.
        // Use String.equals() instead.
        String s1 = "Hello";
        String s2 = "Hello";
        boolean test1 = s1 == s2; // false
        boolean test2 = s1.equals(s2); // true
        /**
         * Bitwise operator
         * Bitwise operators are used to perform operations on the binary digits of a
         * number. Bitwise operators aren't typically used in FRC, but it's worth being
         * aware of them. Bitwise operators can only be called on integers.
         */
        int n1 = 0b1010; // You can declare binary literals using the `0b` or `0B` prefix. This is
                         // equivalent to 0x0A.
        int n2 = 0x05; // You can declare a hexidecimal literal using the `0x` or `0X` prefix. This is
                       // equivalent to 0b0101.
        int bitAnd = n1 & n2; // Bitwise AND. If the two bits in the same position are both 1, then the
                              // corresponding bit in the output number is 1.
        int bitOr = n1 | n2; // Bitwise OR. If either one of the bits in the same position are 1, then the
                             // corresponding bit in the output number is 1.
        int bitNot = ~n1; // Bitwise NOT. Flips all the bits of the number. 1s become 0 and 0s become 1.
        int bitXor = n1 ^ n2; // Bitwise XOR. If either of the bits in the same position are 1, but not both
                              // of them, then the corresponding output bit is 1.
        /**
         * Compound Assignment Operators
         * Java has a special syntax if you want to apply an operator and assign the
         * result to a variable at the same time.
         */
        a += b; // Equivalent to `a = a + b`.
        a -= b; // Equivalent to `a = a - b`.
        a *= b; // Equivalent to `a = a * b`.
        a /= b; // Equivavlent to `a = a / b`.
        a %= b; // Equivalent to `a = a % b`.
        a &= b; // Equivalent to `a = a & b`.
        a |= b; // Equivalent to `a = a | b`.
        a ^= b; // Equivalent to `a = a ^ b`.
        a++; // This is the increment operator. It is equivalent to `a = a + 1`.
        a--; // This is the decrement operator. It is equivalent to `a = a - 1`.
        // We will cover the ternary and instanceof operators in the conditional logic
        // section.
    }
}