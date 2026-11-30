package importsandaccessmodifiers.racing;

import importsandaccessmodifiers.vehicles.Vehicle;

/**
 * Part of the Imports and Access Modifiers lesson. RaceCar is in a different
 * package than Vehicle, but it is a subclass, so it can use Vehicle's protected
 * members from inside its own methods.
 */
public class RaceCar extends Vehicle {
    public RaceCar(String name) {
        super(name, 4); // The public constructor is accessible.
    }

    public void race() {
        accelerate(100); // Protected method: allowed in a subclass.
        speed += 50; // Protected field: allowed in a subclass.
        System.out.println(name + " is going " + speed + " mph.");
        // wheelCount = 6; // Error! package-private, and RaceCar is in a different package.
        // service(); // Error! package-private method.
        // System.out.println(vin); // Error! private, even subclasses can't see it.
    }
}
