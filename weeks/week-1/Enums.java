/**
 * An enum (short for enumeration) is a type that can only be one of a fixed set
 * of named constants. Enums are used any time a variable should be limited to a
 * small list of choices, such as the state of a mechanism, an autonomous
 * routine, or an alliance color. They are better than using integers or
 * strings, because the compiler will catch typos and invalid values for you.
 *
 * Like classes, enums normally go in their own file. To keep this lesson in one
 * file, they are declared below the Enums class.
 */
public class Enums {
    enum IntakeState {
        IDLE,
        INTAKING,
        OUTTAKING // The last constant doesn't need a comma.
    }

    enum DriveMode {
        // Each constant calls the constructor below. The semicolon at the end of the
        // list is required whenever the enum has anything after the constants.
        TANK("Tank Drive", 1.0),
        ARCADE("Arcade Drive", 1.0),
        SLOW("Slow Mode", 0.3);

        private final String displayName;
        private final double maxSpeed;

        DriveMode(String displayName, double maxSpeed) {
            this.displayName = displayName;
            this.maxSpeed = maxSpeed;
        }

        String getDisplayName() {
            return displayName;
        }

        double getMaxSpeed() {
            return maxSpeed;
        }

        String describe() {
            return displayName + " limits output to " + (int) (maxSpeed * 100) + "%";
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Using Enums
         * You refer to an enum constant by writing the enum's name, a dot, and then the
         * constant's name. By convention, the constants are written in
         * UPPER_SNAKE_CASE. A variable of an enum type can't hold anything else.
         */
        IntakeState state = IntakeState.IDLE;
        state = IntakeState.INTAKING;
        // state = "INTAKING"; // Error! A string is not an IntakeState.
        // state = IntakeState.SPINNING; // Error! That constant doesn't exist.
        // Because there is only ever one instance of each constant, you can safely
        // compare enums using ==.
        boolean isIntaking = state == IntakeState.INTAKING; // true
        /*
         * Enums and Switch
         * Enums work great in switch statements. Inside the switch, you don't need to
         * write the enum's name before each constant.
         */
        switch (state) {
            case IDLE -> System.out.println("Rollers stopped.");
            case INTAKING -> System.out.println("Rollers pulling in."); // Runs
            case OUTTAKING -> System.out.println("Rollers pushing out.");
        }
        // As a switch expression, Java will check that you handled every constant.
        // If you add a new constant later, the compiler will point out every switch you
        // forgot to update, so no default case is needed.
        double rollerSpeed = switch (state) {
            case IDLE -> 0.0;
            case INTAKING -> 0.8;
            case OUTTAKING -> -0.8;
        };
        /*
         * Built-in Methods
         * Every enum comes with a few useful methods.
         */
        String name = state.name(); // "INTAKING"
        int position = state.ordinal(); // 1. The position in the list, starting from 0.
        IntakeState[] all = IntakeState.values(); // An array of every constant, in order.
        for (IntakeState s : all) {
            System.out.println(s);
        }
        // valueOf() converts a string into the matching constant. The text has to match
        // the name exactly, or else an IllegalArgumentException is thrown.
        IntakeState parsed = IntakeState.valueOf("OUTTAKING");
        // IntakeState.valueOf("outtaking"); // Crash! Capitalization matters.
        /*
         * Enums With Data
         * Enums are actually special classes, so they can have fields, constructors,
         * and methods. The values in parentheses after each constant are passed to the
         * constructor. The constructor of an enum is always private, since you aren't
         * allowed to create new constants while the program is running.
         */
        DriveMode mode = DriveMode.SLOW;
        String display = mode.getDisplayName(); // "Slow Mode"
        double limit = mode.getMaxSpeed(); // 0.3
        double joystick = 1.0;
        double output = joystick * mode.getMaxSpeed(); // 0.3
        System.out.println(mode.describe());
    }
}
