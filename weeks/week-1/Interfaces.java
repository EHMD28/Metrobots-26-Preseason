/**
 * An interface is a contract. It lists methods that a class must have, without
 * saying how those methods work. Any class that "implements" the interface
 * promises to provide every one of those methods. This lets you write code that
 * works with anything that follows the contract, without caring about the
 * specific class. For example, a robot might have many different kinds of
 * sensors. As long as they all follow the Sensor interface, the rest of the
 * code can treat them the same.
 *
 * Like classes, interfaces normally go in their own file. To keep this lesson
 * in
 * one file, they are declared below the Interfaces class.
 */
public class Interfaces {
    interface Sensor {
        // A constant.
        double UPDATES_PER_SECOND = 50.0;

        // Abstract methods. There is no body, just a signature followed by a semicolon.
        // Every method in an interface is automatically public.
        double read();

        String getName();

        // A default method. It can call the abstract methods, since the object it runs
        // on is guaranteed to have implemented them.
        default void printReading() {
            System.out.println(getName() + ": " + read());
        }

        // A static method.
        static boolean isValid(double reading) {
            return !Double.isNaN(reading);
        }
    }

    interface Resettable {
        void reset();
    }

    // The `implements` keyword declares which interfaces the class promises to
    // follow. If a method from the interface is missing, the code won't compile.
    // Since interface methods are public, the implementations have to be public
    // too.
    static class Encoder implements Sensor, Resettable {
        private final String name;
        private double ticks;

        Encoder(String name, double ticks) {
            this.name = name;
            this.ticks = ticks;
        }

        @Override
        public double read() {
            return ticks;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public void reset() {
            ticks = 0;
        }
    }

    static class Gyroscope implements Sensor {
        private final String name;

        Gyroscope(String name) {
            this.name = name;
        }

        @Override
        public double read() {
            return 90.0; // Pretend the robot is facing 90 degrees.
        }

        @Override
        public String getName() {
            return name;
        }

        // A class can replace a default method with its own version.
        @Override
        public void printReading() {
            System.out.println(name + " heading: " + read() + " degrees");
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Using Implementations
         * You can create an object of any class that implements the interface, and
         * you can store it in a variable of the interface's type. That variable can
         * only use the methods listed in the interface.
         */
        Encoder encoder = new Encoder("Left Encoder", 1024);
        Gyroscope gyro = new Gyroscope("Gyro");
        Sensor sensor = encoder; // An Encoder is a Sensor, so this is allowed.
        double reading = sensor.read(); // 1024.0
        // Sensor broken = new Sensor(); // Error! You can't create an object of an
        // interface.
        /*
         * Polymorphism
         * "Polymorphism" means "many forms". When you call a method through an
         * interface variable, Java runs the version belonging to the actual object
         * stored inside it. The code below doesn't need to know or care which kind of
         * sensor it is looking at. To add a new kind of sensor, you only have to write
         * a
         * new class, and none of this code has to change.
         */
        Sensor[] sensors = { encoder, gyro, new Encoder("Right Encoder", 2048) };
        for (Sensor s : sensors) {
            printSensor(s);
        }
        /*
         * Default and Static Methods
         * Interfaces can include a method with a body if it is marked `default`.
         * Implementing classes get it for free, but can replace it if they want to.
         * Interfaces can also have static methods, which are called using the
         * interface name.
         */
        encoder.printReading(); // Uses the default method.
        boolean valid = Sensor.isValid(encoder.read()); // true
        // Constants declared in an interface are automatically public static final.
        double rate = Sensor.UPDATES_PER_SECOND; // 50.0
        /*
         * Multiple Interfaces
         * A class can only extend one other class, but it can implement as many
         * interfaces as you want. Encoder implements both Sensor and Resettable.
         * Gyroscope only implements Sensor. You can use instanceof to check whether an
         * object has an extra ability.
         */
        for (Sensor s : sensors) {
            if (s instanceof Resettable r) {
                r.reset(); // Only runs for the encoders.
            }
        }
        // NOTE: An interface with exactly one abstract method is called a functional
        // interface. These are special, since they can be written very concisely using
        // lambdas, which we will cover in the next lesson.
    }

    static void printSensor(Sensor sensor) {
        System.out.println(sensor.getName() + " reads " + sensor.read());
    }
}
