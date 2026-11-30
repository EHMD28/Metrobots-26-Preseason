/**
 * Loops allow you to run the same block of code multiple times. Each time the
 * block runs is called an iteration. Java has three kinds of loops: while,
 * do-while, and for. Which one you pick depends on whether you know how many
 * times you need to loop.
 */
public class Loops {
    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * While Loops
         * A while loop checks its condition before every iteration and keeps going for
         * as long as the condition is true. If the condition is false the first time,
         * the body never runs at all. Make sure something inside the loop eventually
         * makes the condition false, otherwise you will have an infinite loop.
         */
        int count = 0;
        while (count < 3) {
            System.out.println("Count: " + count); // 0, 1, 2
            count++; // Shorthand for `count = count + 1`. There is also `count--`.
        }
        /*
         * Do-While Loops
         * A do-while loop is the same as a while loop, except it checks its condition
         * after each iteration. This guarantees that the body runs at least once. It
         * is rarely used, but it is handy when you need to do something before you can
         * decide whether to continue.
         */
        int attempts = 0;
        do {
            attempts++;
            System.out.println("Attempt " + attempts);
        } while (attempts < 3);
        /*
         * For Loops
         * A for loop is a compact way to write a loop that counts. It has three parts
         * separated by semicolons: `for ([initialization]; [condition]; [update])`.
         * The initialization runs once before the loop starts, the condition is
         * checked before each iteration, and the update runs after each iteration.
         * Programmers conventionally name the counter variable `i`, and counting
         * starts from 0.
         */
        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i); // 0, 1, 2, 3, 4
        }
        // You can count by any step, or even count backwards.
        for (int i = 10; i > 0; i -= 3) {
            System.out.println("Countdown: " + i); // 10, 7, 4, 1
        }
        /*
         * Arrays
         * An array holds a fixed number of values of the same type. The size is set
         * when the array is created and can never change. Elements are accessed by
         * their index, starting from 0. Trying to access an index that doesn't exist
         * throws an ArrayIndexOutOfBoundsException. Arrays and loops go hand-in-hand.
         */
        int[] numbers = { 4, 8, 15, 16, 23, 42 }; // Create an array with starting values.
        int[] zeros = new int[5]; // Create an array of a given size. Every element starts at 0.
        int first = numbers[0]; // 4
        int last = numbers[numbers.length - 1]; // 42. The length field is the number of elements.
        numbers[1] = 9; // Elements can be changed.
        // Use a regular for loop when you need the index.
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i]; // Shorthand for `total = total + numbers[i]`.
        }
        /*
         * Enhanced For Loops
         * If you only need the values and not the indices, an enhanced for loop (also
         * called a for-each loop) is shorter and avoids off-by-one mistakes. The syntax
         * is `for ([type] [name] : [array])`. It can't be used to change the elements
         * of a primitive array, since the loop variable is only a copy.
         */
        for (int number : numbers) {
            System.out.println(number);
        }
        /*
         * Break and Continue
         * The `break` keyword immediately exits the loop. The `continue` keyword
         * skips the rest of the current iteration and moves on to the next one.
         */
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue; // Skip even numbers.
            }
            if (i > 7) {
                break; // Stop the loop entirely.
            }
            System.out.println("Odd: " + i); // 1, 3, 5, 7
        }
        // A `while (true)` loop runs forever, so it must contain a break somewhere.
        int guess = 0;
        while (true) {
            guess++;
            if (guess * guess > 50) {
                break;
            }
        } // guess is 8
        /*
         * Nested Loops
         * Loops can be placed inside of other loops. The inner loop runs completely
         * for every single iteration of the outer loop. A `break` only exits the
         * innermost loop it is in.
         */
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(row * 3 + col + " "); // Prints without a new line.
            }
            System.out.println(); // Ends the row.
        }
        // NOTE: In FRC, the robot code is run by calling methods like teleopPeriodic()
        // over and over, roughly every 20 milliseconds. You almost never write a loop
        // that waits for something to happen. A loop that doesn't finish quickly will
        // freeze the entire robot. Use loops to process data (like a list of
        // motors), not to wait.
    }
}
