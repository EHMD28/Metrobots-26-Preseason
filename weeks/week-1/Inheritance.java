/**
 * Inheritance lets one class build on top of another. The new class, called the
 * subclass (or child), automatically gets all of the fields and methods of the
 * existing class, called the superclass (or parent). It can then add new
 * members or replace inherited methods with its own version. Inheritance models
 * an "is-a" relationship: a Drivetrain is a Subsystem. In FRC, you will
 * constantly use it, because every subsystem you write extends WPILib's
 * SubsystemBase.
 *
 * Like classes, each of the classes below would normally go in its own file.
 */
public class Inheritance {
    static class Subsystem {
        // The `protected` keyword means this can be used by this class and by its
        // subclasses (and a few others). A `private` field would be hidden even from
        // subclasses. See lesson 13 for the full rules.
        protected String name;

        Subsystem(String name) {
            this.name = name;
        }

        void periodic() {
            System.out.println(name + " base periodic");
        }

        // The `final` keyword on a method means no subclass is allowed to override it.
        // Putting it on a class means no one is allowed to extend it.
        final String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "Subsystem[" + name + "]";
        }
    }

    static class Drivetrain extends Subsystem {
        private double leftSpeed;
        private double rightSpeed;

        // If a superclass has a constructor with parameters, the subclass constructor
        // must start by calling it with `super(...)`. This must be the first line.
        Drivetrain() {
            super("Drivetrain");
        }

        void tankDrive(double left, double right) {
            leftSpeed = left;
            rightSpeed = right;
        }

        @Override
        void periodic() {
            super.periodic(); // `super` can also call the parent's version of a method.
            System.out.println("Left: " + leftSpeed + ", Right: " + rightSpeed);
        }
    }

    static class Intake extends Subsystem {
        Intake() {
            super("Intake");
        }

        @Override
        void periodic() {
            System.out.println(name + " is spinning the rollers"); // `name` is inherited.
        }
    }

    static abstract class AutoRoutine {
        // Abstract method. No body, and every concrete subclass must provide one.
        abstract void run();

        // Regular method that subclasses inherit. getClass().getSimpleName() returns
        // the name of the object's actual class.
        String describe() {
            return "Routine: " + getClass().getSimpleName();
        }
    }

    static class DriveForward extends AutoRoutine {
        @Override
        void run() {
            System.out.println("Driving forward 2 meters...");
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Extending Classes
         * A subclass is declared using the `extends` keyword. Drivetrain didn't declare
         * getName(), but it has one anyway because Subsystem did. A class can only
         * extend one class.
         */
        Drivetrain drivetrain = new Drivetrain();
        String name = drivetrain.getName(); // "Drivetrain". Inherited from Subsystem.
        drivetrain.tankDrive(0.5, 0.5); // Declared in Drivetrain.
        /*
         * Overriding
         * A subclass can replace an inherited method by declaring a method with the
         * same signature. Adding the @Override annotation is not required, but it makes
         * the compiler double check that you really are replacing something. This
         * catches typos like writing `perodic()`.
         */
        Intake intake = new Intake();
        intake.periodic(); // Runs Intake's version, not Subsystem's.
        drivetrain.periodic(); // Runs Drivetrain's version, which also calls the parent's.
        /*
         * Polymorphism
         * Since a Drivetrain is a Subsystem, you can store it in a variable of type
         * Subsystem. When you call a method, Java runs the version belonging to the
         * actual object. This is the same idea as with interfaces, and it lets you
         * handle many different kinds of objects through one common type. Storing a
         * subclass in a superclass variable is called upcasting, and it is always safe.
         */
        Subsystem[] subsystems = { drivetrain, intake };
        for (Subsystem subsystem : subsystems) {
            subsystem.periodic(); // Each one runs its own version.
        }
        // The variable's type decides which members you can use. A Subsystem variable
        // doesn't know about tankDrive(), even if it is holding a Drivetrain.
        Subsystem generic = drivetrain;
        // generic.tankDrive(0.5, 0.5); // Error!
        // Going back the other way is called downcasting, and it can fail, so check
        // with
        // instanceof first. Otherwise, a ClassCastException is thrown.
        if (generic instanceof Drivetrain drive) {
            drive.tankDrive(0.5, 0.5);
        }
        Drivetrain casted = (Drivetrain) generic; // Works, since it really is a Drivetrain.
        // Intake wrong = (Intake) generic; // Crash! generic is not an Intake.
        /*
         * Abstract Classes
         * An abstract class is a class that can't be instantiated by itself. It exists
         * only to be extended. It can contain abstract methods, which have no body and
         * must be implemented by every non-abstract subclass. This is a cross between a
         * regular class and an interface: it can have fields and regular methods like
         * a class, but also forces subclasses to follow a contract like an interface.
         */
        // AutoRoutine routine = new AutoRoutine(); // Error! AutoRoutine is abstract.
        AutoRoutine routine = new DriveForward();
        System.out.println(routine.describe()); // Routine: DriveForward
        routine.run();
        /*
         * The Object Class
         * Every class in Java, even if you didn't write `extends`, secretly extends a
         * class called Object. This is where the toString() method comes from, which we
         * replaced in the classes lesson. Subsystem overrides it, so every subclass
         * inherits that version.
         */
        System.out.println(drivetrain); // Subsystem[Drivetrain]
    }
}
