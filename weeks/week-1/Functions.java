/**
 * Functions are named blocks of code that you can run, or "call", whenever you
 * need them. They let you avoid copying and pasting code, and they give a name
 * to what the code does, which makes programs easier to read. Functions can
 * take
 * in values (called parameters) and can give back a value (called the return
 * value). In Java, functions are usually called methods, since they always
 * live inside a class. We will use the two terms interchangeably.
 *
 * The syntax for declaring a function is `[return-type] [name]([parameters])
 * { [body] }`. For now, put the word `static` in front of every function. We
 * will explain what it means in the classes lesson.
 */
public class Functions {
    /**
     * Returns the sum of two integers. The `int` before the name is the return
     * type, and the `return` keyword sends the value back to the caller.
     */
    static int add(int a, int b) {
        return a + b;
    }

    /**
     * A function that doesn't return anything uses the return type `void`.
     */
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    /**
     * Functions that return a boolean are commonly named like questions.
     */
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    /**
     * Limits a value to a range. This is extremely common in FRC for keeping motor
     * outputs between -1 and 1. Once a return statement runs, the function ends
     * immediately, so no `else` is needed.
     */
    static double clamp(double value, double min, double max) {
        if (value < min) {
            return min;
        }
        if (value > max) {
            return max;
        }
        return value;
    }

    static int max(int a, int b) {
        return a > b ? a : b;
    }

    static double max(double a, double b) {
        return a > b ? a : b;
    }

    static double average(double... numbers) {
        if (numbers.length == 0) {
            return 0.0;
        }
        double total = 0;
        for (double number : numbers) {
            total += number;
        }
        return total / numbers.length;
    }

    static void increment(int n) {
        n++; // Only changes the local copy.
    }

    static void setFirstToZero(int[] array) {
        array[0] = 0; // Changes the real array.
    }

    static int factorial(int n) {
        if (n <= 1) {
            return 1; // Base case.
        }
        return n * factorial(n - 1); // Recursive case.
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Calling Functions
         * To call a function, write its name followed by its arguments in parentheses.
         * An argument is the actual value you pass in, while a parameter is the
         * variable in the function declaration that receives it. The functions
         * themselves are declared below main.
         */
        int sum = add(2, 3); // 5
        greet("Alice"); // Prints "Hello, Alice!". This function returns nothing.
        boolean even = isEven(10); // true
        double clamped = clamp(1.5, -1.0, 1.0); // 1.0
        // The result of a function can be used anywhere a value of that type could be
        // used, including as the argument of another function.
        int bigger = add(add(1, 2), add(3, 4)); // 10
        /*
         * Overloading
         * You can have multiple functions with the same name as long as their
         * parameters are different. Java chooses which one to run based on the
         * arguments you give it. Note that the return type alone is not enough to
         * tell two functions apart.
         */
        int maxInt = max(3, 7); // Calls the int version. 7
        double maxDouble = max(2.5, 1.5); // Calls the double version. 2.5
        /*
         * Varargs
         * A parameter declared with `...` accepts any number of arguments, including
         * zero. Inside the function, it is treated like an array. A function can only
         * have one varargs parameter, and it must be the last one.
         */
        double avg = average(1, 2, 3, 4); // 2.5
        double noArgs = average(); // 0.0
        /*
         * Pass By Value
         * When you pass a variable into a function, Java gives the function a copy of
         * the value. Changing the parameter inside the function does NOT change the
         * original variable.
         */
        int x = 5;
        increment(x);
        System.out.println(x); // Still 5.
        // Arrays (and every other object) work a little differently. What gets copied
        // is the reference, meaning the function gets its own link to the same
        // array. Changing the contents of the array is visible to the caller.
        int[] values = { 1, 2, 3 };
        setFirstToZero(values);
        System.out.println(values[0]); // 0
        /*
         * Scope
         * A variable only exists inside the curly braces where it was declared. This
         * is called its scope. Variables declared in one function can't be seen by
         * another function.
         */
        {
            int inner = 10;
        }
        // System.out.println(inner); // Error! `inner` doesn't exist out here.
        /*
         * Recursion
         * A function is allowed to call itself. This is called recursion. Every
         * recursive function needs a base case that stops the recursion; otherwise,
         * it will run until the program crashes with a StackOverflowError. Anything
         * that can be done with recursion can also be done with a loop, and loops are
         * usually easier to read.
         */
        int fact = factorial(5); // 5 * 4 * 3 * 2 * 1 = 120
    }
}
