/**
 * Variables are used to store data. The type of data the variable stores is
 * called its data type. The syntax for declaring a variable is `[data-type]
 * [variable-name] = [value]`.
 * 
 * A literal is a fixed value which shows up directly in the source code. For
 * example, 1 is an integer literal, 3.14 is a decimal literal, and "Hello,
 * World" is a string literal. This is in contrast to values which are
 * referenced using variables.
 */
public class Variables {
    @SuppressWarnings("unused") // This is a type annotation. It doesn't affect how the code functions, but it
                                // gives useful information that other tools, like Visual Studio Code, can use
                                // to interact with the codebase (e.g., supressing any warnings related to
                                // unused variables).
    public static void main(String[] args) {
        /*
         * Integers
         * Integers are used to store whole numbers without any decimal part. You can
         * use underscores to separate the digits of an integer literal to make numbers
         * easier to read.
         */
        byte a = 100; // 8 bits [-128, 127]
        short b = 1_000; // 16 bits [-32,768, 32,767]
        int c = 1_000_000; // 32 bits [-4,294,967,296, -4,294,967,295]
        long d = 1_000_000_000; // 64 bits [-2^64, 2^64 - 1]
        int e; // Declaring variable without initializing it. Java will throw an error if you
               // try to access an uninitialized variable.
        int f = 0, g = 1; // You can declare multiple variables at once by separating them with a comma.
                          // However, this is discouraged.
        /*
         * Decimals
         * Floating-point numbers, a.k.a. floats, are used for storing decimal numbers.
         * They have much larger ranges than integers, but they are far less precise.
         * The internal represenation is based on the IEEE-754 standard. The `float`
         * type uses 32 bits, while double uses 64-bits (hence, it is a double-precison
         * floating-point number).
         */
        float pi = 3.14159f; // 32-bits
        // This is an example of declaring a decimal literal using scientific notation.
        // For a number of the form n * 10^m, the literal should be written as either
        // [n]e^[m] or [n]E^[m].
        double G = 6.674E-11; // 64 bits
        /*
         * Booleans
         * A boolean variable is only capable of holding one of two values. These can be
         * any two values, 1 and 0, high and low, on and off, but the one most
         * programming languages use is true and false. Java is no different.
         */
        boolean isBlue = false; // Can store `true` or `false`.
        boolean isDog = true;
        /*
         * Text
         * Text can be stored in one of two ways: as a single character using the `char`
         * data type, or a sequence of characters using the string data type. Character
         * literals are created using apostrohpes (e.g., `'c'`) while strings are
         * created using double quotes (e.g., "Hello").
         */
        char ch = 'ö'; // Char can store any 16-bit unicode character.
        String s = "All your base are belong to us."; // String can be of arbitrary length. Be careful not to take up
                                                      // too much memory.
        /**
         * Arrays
         * It's possible to store multiple values in sequence using an array. In Java,
         * arrays are immutable, so while you can change the values within the array,
         * you cannot change the number of elements in the array. For a mutable array,
         * use `ArrayList` instead.
         */
        int[] zeroes = new int[5]; // An empty list of 5 integers, all 0;
        int[] nums = new int[] { 1, 2, 3, 4, 5 }; // An array of integers initialized with the values 1 through 5.
        int firstNum = nums[0]; // To access an individual element of an array, use the syntax arrayName[index],
                                // where index is a non-negative integer. It's important to note that the first
                                // element of the array is at index 0, not index 1. This is the case in most
                                // programming languages. The valid indexes of an array are from 0 to
                                // array.length - 1.
        // You can declare a mutli-dimensional array (in this case, 2D) using the
        // following syntax.
        char[][] board = new char[][] {
                { 'X', ' ', 'O' },
                { 'O', 'X', ' ' },
                { 'X', ' ', 'X' }
        };
        // In this case, you would access a specific element using the syntax
        // array[row][column].
    }
}
