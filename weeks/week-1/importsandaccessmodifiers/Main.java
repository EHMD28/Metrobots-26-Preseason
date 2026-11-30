// Every Java file belongs to a package. A package is a group of related classes,
// and it works like a folder: the package name must match the folder the file is
// in. Package names are written in all lowercase, with dots separating each
// level. Since this file is in the importsandaccessmodifiers folder, that is
// its package. The vehicles folder inside it is the importsandaccessmodifiers.vehicles
// package, and so on. The package line must be the first line of the file.
package importsandaccessmodifiers;

// An import statement lets you use a class from another package by its short name.
// Without it, you would have to write the full name every time, e.g.
// `importsandaccessmodifiers.racing.RaceCar`. Imports go after the package line
// and before the class.
import importsandaccessmodifiers.racing.RaceCar; // Importing a single class.
import importsandaccessmodifiers.vehicles.Garage;
import importsandaccessmodifiers.vehicles.Vehicle;
import java.util.ArrayList;
import java.util.List;

// A wildcard import brings in every class in the package, but not the classes in
// any of its sub-packages. This is convenient, but it makes it harder to tell
// where a class came from, so most style guides prefer importing classes
// individually. For example, `import java.util.*;` would cover both of the
// imports above.

// A static import lets you use a class's static members without writing the
// class name. Use it sparingly.
import static java.lang.Math.abs;

/**
 * Packages and imports control how code is organized across files. Access
 * modifiers control which code is allowed to use which parts of a class. They
 * are how a class hides its internal details and exposes only the parts that
 * other code is supposed to use. Java has four levels of access, from most
 * restrictive to least:
 *
 * <pre>
 * Modifier        Same class   Same package   Subclass   Everywhere
 * private         yes          no             no         no
 * (no modifier)   yes          yes            no         no
 * protected       yes          yes            yes        no
 * public          yes          yes            yes        yes
 * </pre>
 *
 * Having no modifier at all is called package-private. These modifiers can be
 * used on fields, methods, and constructors. A top-level class can only be
 * public or package-private, and a file can only contain one public class, which
 * must match the file's name.
 *
 * Look at Vehicle.java, Garage.java (both in the vehicles folder), and RaceCar.java
 * (in the racing folder) alongside this file.
 */
public class Main {
    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Imports
         * Classes from the java.lang package, like String, Math, and System, are
         * imported automatically. That's why you haven't needed an import until now.
         * Everything else, such as ArrayList above, must be imported.
         */
        List<Vehicle> fleet = new ArrayList<>();
        double distance = abs(-3.5); // Uses the static import. Otherwise, this would be Math.abs(-3.5).
        // You can skip the import by writing out the full name. This is required when two
        // classes with the same name are used in one file, such as java.util.Date and
        // java.sql.Date, since you can only import one of them.
        java.util.Set<String> set = new java.util.HashSet<>();
        /*
         * Access Modifiers
         * Main is in a different package than Vehicle, and is not a subclass of it. This
         * means that it can only use the public parts of Vehicle.
         */
        Vehicle truck = new Vehicle("Truck", 6); // The constructor is public.
        System.out.println(truck.name); // public: allowed anywhere.
        System.out.println(truck.getVin()); // public getter that exposes a private field.
        // truck.speed = 100; // Error! protected: only subclasses and the same package.
        // truck.wheelCount = 8; // Error! package-private: only the same package.
        // truck.vin = "hacked"; // Error! private: only inside the Vehicle class.
        // truck.service(); // Error! package-private method.
        // truck.generateVin(); // Error! private method.
        // The Garage class is in the same package as Vehicle, so it is allowed to use
        // the package-private parts. Main doesn't have to. It just calls Garage's public
        // method, and Garage does the rest. This is the point of access modifiers:
        // other code only needs to know the public interface, and the details behind it
        // can change without breaking anything.
        Garage.tuneUp(truck);
        // RaceCar is in a different package, but it extends Vehicle, so it can use
        // Vehicle's protected members from inside its own methods.
        RaceCar raceCar = new RaceCar("Speedster");
        raceCar.race();
        fleet.add(truck);
        fleet.add(raceCar); // A RaceCar is a Vehicle, so it fits in the list.
        // NOTE: In FRC, the usual rule is to make fields private and only expose what
        // you must, using public methods. Constants are normally
        // `public static final`. Command and subsystem methods are public, since
        // WPILib's code needs to call them.
    }
}
