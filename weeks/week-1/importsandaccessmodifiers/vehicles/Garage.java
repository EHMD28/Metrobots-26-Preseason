package importsandaccessmodifiers.vehicles;

/**
 * Part of the Imports and Access Modifiers lesson. Garage is in the same package
 * as Vehicle, so it is allowed to use Vehicle's package-private and protected
 * members. It still can't touch the private ones.
 */
public class Garage {
    // This is the only method outside code needs to know about. How the tune-up
    // works is a detail that can change without breaking any callers.
    public static void tuneUp(Vehicle vehicle) {
        vehicle.service(); // Package-private method: allowed, same package.
        vehicle.wheelCount = 4; // Package-private field: allowed, same package.
        vehicle.speed = 0; // Protected members are also visible within the same package.
        // vehicle.vin = "new"; // Error! private: only inside the Vehicle class.
    }
}
