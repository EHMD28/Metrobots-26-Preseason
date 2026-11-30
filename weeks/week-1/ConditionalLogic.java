/**
 * Conditional logic allows a program to make decisions. Instead of running
 * every line of code from top to bottom, a program can choose to run different
 * blocks of code depending on whether a condition is true or false. A condition
 * is any expression that evaluates to a boolean, such as the equality and
 * logical operators from the previous lesson.
 */
public class ConditionalLogic {
    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * If Statements
         * An if statement runs a block of code only if its condition is true. An
         * optional else block runs when the condition is false. You can chain
         * additional checks together using else if. Java checks the conditions from
         * top to bottom and only runs the first block whose condition is true. All of
         * the remaining blocks are skipped.
         */
        int batteryPercent = 45;
        if (batteryPercent < 20) {
            System.out.println("Battery is critically low."); // Skipped
        } else if (batteryPercent < 50) {
            System.out.println("Battery is getting low."); // Runs
        } else {
            System.out.println("Battery is fine."); // Skipped
        }
        // The curly braces are technically optional if the block is a single
        // statement. However, this is discouraged because it makes it very easy to
        // introduce bugs when you add another line to the block later.
        if (batteryPercent > 90)
            System.out.println("Fully charged.");
        // Conditions can be combined using the logical operators from the last lesson.
        boolean isEnabled = true;
        if (isEnabled && batteryPercent >= 20) {
            System.out.println("Robot is ready to drive.");
        }
        // Logical AND and OR are "short-circuiting". This means Java stops evaluating
        // as soon as it knows the final answer. If the left side of an AND is false,
        // the right side is never evaluated. This is commonly used to avoid errors
        // like calling a method on a null value.
        String message = null;
        if (message != null && message.length() > 0) {
            System.out.println(message); // Never runs, and never crashes.
        }
        /*
         * Comparing Decimals
         * Floating-point numbers are not exact, so you should almost never compare
         * them using ==. Instead, check whether they are within a small tolerance of
         * each other. This pattern is also used for joystick deadbands, where a
         * joystick that is "close enough" to zero is treated as exactly zero.
         */
        double sum = 0.1 + 0.2;
        boolean badCheck = sum == 0.3; // false (sum is actually 0.30000000000000004)
        boolean goodCheck = Math.abs(sum - 0.3) < 1e-9; // true
        double joystick = 0.04;
        if (Math.abs(joystick) < 0.1) {
            joystick = 0.0; // Ignore tiny joystick drift.
        }
        /*
         * Ternary Operator
         * The ternary operator is a compact if/else that produces a value. The syntax
         * is `[condition] ? [value-if-true] : [value-if-false]`. It is the only
         * operator in Java that takes three values. Use it for simple choices; if the
         * logic gets complicated, use a regular if statement instead.
         */
        int speed = 7;
        String label = speed > 5 ? "Fast" : "Slow"; // "Fast"
        // The above line is equivalent to this:
        String label2;
        if (speed > 5) {
            label2 = "Fast";
        } else {
            label2 = "Slow";
        }
        /*
         * Switch Statements
         * A switch statement compares one value against several possible cases. It
         * works with integers, chars, strings, and enums (which we will cover later).
         * In the classic syntax, each case ends with a `break`. If you forget the
         * break, Java will "fall through" and keep running the next case's code too.
         * Sometimes this is useful, as with cases 2 and 3 below, but it is a common
         * source of bugs.
         */
        int gear = 2;
        switch (gear) {
            case 1:
                System.out.println("Low gear");
                break;
            case 2: // Falls through to case 3 on purpose.
            case 3:
                System.out.println("Medium gear"); // Runs
                break;
            default: // Runs if no other case matches.
                System.out.println("High gear");
                break;
        }
        // Modern Java has a cleaner arrow syntax. There is no fall-through, so you
        // don't need break. Multiple values can share a case by separating them with
        // commas.
        String mode = "teleop";
        switch (mode) {
            case "auto" -> System.out.println("Running autonomous.");
            case "teleop" -> System.out.println("Running teleoperated."); // Runs
            case "test", "practice" -> System.out.println("Running test mode.");
            default -> System.out.println("Unknown mode.");
        }
        // A switch can also be used as an expression, which means it produces a value.
        // When used this way, every possible input must be handled, so a default case
        // is required.
        String gearName = switch (gear) {
            case 1 -> "Low";
            case 2, 3 -> "Medium";
            default -> "High";
        }; // "Medium"
        /*
         * Instanceof Operator
         * The instanceof operator checks whether an object is a certain type. The
         * result is a boolean. This is mostly useful when you have a variable whose
         * type is more general than the object it actually holds (we will see more of
         * this in the inheritance lesson). Object is the most general type in Java;
         * every other type can be stored in an Object variable.
         */
        Object thing = "Hello";
        boolean isString = thing instanceof String; // true
        boolean isInteger = thing instanceof Integer; // false
        // You can also declare a variable in the same line. If the check passes, Java
        // automatically casts the object to that type for you.
        if (thing instanceof String text) {
            System.out.println(text.length()); // 5
        }
    }
}
