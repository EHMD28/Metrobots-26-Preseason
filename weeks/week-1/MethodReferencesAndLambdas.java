
// Imports let us use classes that are part of Java's standard library. We will
// explain them in detail in lesson 13. For now, just know that these lines are
// what allow us to use Supplier, Consumer, and so on.
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleSupplier;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Sometimes you want to pass a piece of behavior around the same way you pass
 * around a number or a string. For example, you might want to tell a button
 * "run this code when you are pressed". Lambdas and method references make that
 * possible. They are used all over WPILib, particularly with commands.
 *
 * A lambda is a short, nameless function written inline. A method reference is
 * a shorthand for a lambda that does nothing except call an existing method.
 * Both can be stored in variables whose type is a functional interface, meaning
 * an interface with exactly one abstract method.
 *
 * NOTE: You will see angle brackets, like Supplier<String>, in this lesson.
 * This
 * is called generics, and will be covered in the next lesson. For now, read
 * `Supplier<String>` as "a Supplier that gives back a String".
 */
public class MethodReferencesAndLambdas {
    @FunctionalInterface // This is technically unecessary, but still useful to communicate your
                         // intentions.
    interface MathOperation {
        double apply(double a, double b);
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static void repeat(int times, Runnable action) {
        for (int i = 0; i < times; i++) {
            action.run();
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Functional Interfaces
         * Here is a functional interface, declared at the bottom of this file. It has
         * a single abstract method, so a lambda can be used to implement it. The
         * 
         * @FunctionalInterface annotation is optional, but makes the compiler check
         * that there really is only one abstract method.
         */
        // The syntax for a lambda is `([parameters]) -> [expression]`. The types of the
        // parameters are figured out automatically from the interface.
        MathOperation add = (a, b) -> a + b;
        MathOperation multiply = (a, b) -> a * b;
        double sum = add.apply(2, 3); // 5.0
        double product = multiply.apply(2, 3); // 6.0
        // If the body needs more than one statement, use curly braces. You then need an
        // explicit return statement if the function returns a value.
        MathOperation hypotenuse = (a, b) -> {
            double squares = a * a + b * b;
            return Math.sqrt(squares);
        };
        double h = hypotenuse.apply(3, 4); // 5.0
        // If there's exactly one parameter, the parentheses are optional. If there are
        // no parameters, you need to write empty parentheses.
        DoubleUnaryOperator doubler = x -> x * 2;
        /*
         * Built-In Functional Interfaces
         * You rarely need to write your own functional interface, because Java already
         * has most of the ones you need.
         *
         * Runnable: takes nothing, returns nothing.
         * Supplier<T>: takes nothing, returns a T.
         * Consumer<T>: takes a T, returns nothing.
         * Function<T, R>: takes a T, returns an R.
         * Predicate<T>: takes a T, returns a boolean.
         * BiFunction<T, U, R>: takes a T and a U, returns an R.
         *
         * There are also versions for primitive types that avoid wrapper classes,
         * like DoubleSupplier, BooleanSupplier, and DoubleUnaryOperator. WPILib uses
         * these a lot. For instance, a drive command might take a DoubleSupplier so it
         * can read the joystick fresh on every loop instead of just once.
         */
        Runnable greet = () -> System.out.println("Hello!");
        greet.run(); // Calling a lambda means calling the interface's method.
        Supplier<String> getName = () -> "Alice";
        String name = getName.get(); // "Alice"
        Consumer<String> printer = text -> System.out.println(text);
        printer.accept("Printing!");
        Function<String, Integer> length = text -> text.length();
        int len = length.apply("Hello"); // 5
        Predicate<Integer> isPositive = n -> n > 0;
        boolean positive = isPositive.test(-3); // false
        BiFunction<Integer, Integer, Integer> subtract = (a, b) -> a - b;
        int difference = subtract.apply(10, 4); // 6
        DoubleSupplier joystick = () -> 0.5; // In a real robot, this would read the joystick.
        BooleanSupplier isPressed = () -> true;
        /*
         * Capturing Variables
         * A lambda can use variables from the code around it. However, those variables
         * must be effectively final, meaning that they never change after being set.
         */
        int base = 10;
        Function<Integer, Integer> addBase = n -> n + base;
        int result = addBase.apply(5); // 15
        // base++; // Error! If base changed, the lambda above would no longer compile.
        /*
         * Passing Lambdas To Functions
         * The most common use of a lambda is to hand it to another function, which will
         * decide when to run it. The repeat() function below is declared at the bottom
         * of this file.
         */
        repeat(3, () -> System.out.println("Beep!")); // Prints "Beep!" 3 times.
        /*
         * Method References
         * If a lambda just calls one existing method, you can write a method reference
         * instead, using two colons (::). It is shorter and often easier to read. There
         * are four kinds.
         */
        // 1. A static method: [ClassName]::[method]
        DoubleUnaryOperator absolute = Math::abs; // Same as x -> Math.abs(x)
        Predicate<Integer> even = MethodReferencesAndLambdas::isEven;
        // 2. A method on a specific object: [object]::[method]. Inside an instance
        // method, `this::[method]` is the version you will use most in FRC.
        Consumer<String> printer2 = System.out::println; // Same as text -> System.out.println(text)
        // 3. A method on whichever object is passed in: [ClassName]::[method]
        Function<String, Integer> length2 = String::length; // Same as text -> text.length()
        // 4. A constructor: [ClassName]::new
        Supplier<StringBuilder> makeBuilder = StringBuilder::new; // Same as () -> new StringBuilder()
        // Method references work anywhere a lambda would. Here, forEach() runs a
        // Consumer on every element of a list.
        List<String> teams = List.of("254", "1678", "971");
        teams.forEach(System.out::println);
        teams.forEach(team -> System.out.println("Team " + team)); // Equivalent lambda.
    }
}
