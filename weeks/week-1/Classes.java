/**
 * A class is a blueprint for creating objects. It bundles together data (called
 * fields) and the functions that work with that data (called methods). An
 * object is a single instance of a class, created from the blueprint. For
 * example, if Motor is a class, then the left drive motor and the right drive
 * motor are two separate objects, each with their own data. Almost everything
 * in
 * FRC code is an object: subsystems, motors, sensors, and controllers.
 *
 * Normally, every class goes in its own file. To keep this lesson in one file,
 * the Motor class is declared below the Classes class. Only one class in a file
 * is allowed to be public, and it must match the name of the file.
 */
public class Classes {
    static class Motor {
        /*
         * Fields
         * Fields are variables that belong to an object. Each object gets its own copy.
         */
        String name;
        int port;
        // The `private` keyword means that this field can only be accessed from inside
        // the Motor class. This is part of the access modifiers lesson, but the idea is
        // to prevent outside code from setting the speed to an invalid value. Instead,
        // outside code must go through the set() method below.
        private double speed;

        // A static field is shared by every Motor. It's often used for constants. The
        // `final` keyword means that the value can never be changed after it is set.
        static final double MAX_SPEED = 1.0;
        static int motorCount = 0;

        /*
         * Constructors
         * A constructor is a special method that runs when an object is created. It has
         * the same name as the class and no return type. Its job is to set up the
         * object's fields. The `this` keyword refers to the current object, and it is
         * necessary here to tell the field `name` apart from the parameter `name`. If
         * you don't write any constructor, Java gives you an empty one for free.
         */
        Motor(String name, int port) {
            this.name = name;
            this.port = port;
            this.speed = 0.0;
            motorCount++;
        }

        // Constructors can be overloaded, just like regular methods. Calling
        // `this(...)` runs a different constructor in the same class.
        Motor(int port) {
            this("Unnamed", port);
        }

        /*
         * Methods
         * Methods without the `static` keyword belong to an object, and they can use
         * that object's fields directly.
         */
        void set(double speed) {
            this.speed = Math.max(-MAX_SPEED, Math.min(MAX_SPEED, speed)); // Keep it between -1 and 1.
        }

        // A getter lets outside code read a private field.
        double get() {
            return speed;
        }

        void stop() {
            set(0.0);
        }

        // Every class automatically has a toString() method which we can replace with
        // our own version. Ignore the @Override line for now; we will explain it in the
        // inheritance lesson.
        @Override
        public String toString() {
            return name + " (port " + port + "): " + speed;
        }

        static int getMotorCount() {
            return motorCount;
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Creating Objects
         * You create an object with the `new` keyword followed by a call to the class's
         * constructor. The variable stores a reference to the object, not the object
         * itself. You can then use the dot (.) operator to access the object's fields
         * and call its methods.
         */
        Motor leftDrive = new Motor("Left Drive", 1);
        leftDrive.set(0.75); // Calls a method.
        double speed = leftDrive.get(); // 0.75
        String name = leftDrive.name; // Accesses a field. "Left Drive"
        Motor rightDrive = new Motor("Right Drive", 2);
        rightDrive.set(5.0); // Motor clamps this to 1.0.
        System.out.println(leftDrive.get() + " " + rightDrive.get()); // The two objects are independent.
        // This uses the second constructor, which fills in a default name.
        Motor spare = new Motor(9);
        // Every object can be converted to a String. Printing an object automatically
        // calls its toString() method.
        System.out.println(leftDrive); // Left Drive (port 1): 0.75
        /*
         * Static Members
         * Fields and methods marked `static` belong to the class itself rather than to
         * any one object. You access them through the class name. A static field is
         * shared by every object. This is why `main` is static: it can run without
         * creating an object first.
         */
        int total = Motor.getMotorCount(); // 3
        double max = Motor.MAX_SPEED; // 1.0
        /*
         * References
         * Since variables hold references, assigning one object variable to another
         * does NOT copy the object. Both variables now point to the same object.
         */
        Motor alias = leftDrive;
        alias.set(0.2);
        System.out.println(leftDrive.get()); // 0.2, because alias and leftDrive are the same object.
        // The == operator on objects checks whether two variables point to the exact
        // same
        // object, not whether the objects have equal contents.
        Motor motorA = new Motor("Test", 7);
        Motor motorB = new Motor("Test", 7);
        boolean sameObject = motorA == motorB; // false
        boolean aliasCheck = alias == leftDrive; // true
        /*
         * Null
         * The special value `null` means that a variable doesn't refer to any object.
         * Calling a method or accessing a field on null crashes the program with a
         * NullPointerException, one of the most common errors in Java.
         */
        Motor missing = null;
        if (missing != null) {
            missing.stop(); // Without the check above, this would crash.
        }
    }
}
