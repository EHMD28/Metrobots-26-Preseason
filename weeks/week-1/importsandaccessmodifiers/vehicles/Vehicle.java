package importsandaccessmodifiers.vehicles;

/**
 * Part of the Imports and Access Modifiers lesson. This class shows what each
 * access modifier looks like. See Main.java for the lesson itself.
 */
public class Vehicle {
    public String name; // Visible everywhere.
    protected int speed; // Visible in this package and in subclasses.
    int wheelCount; // No modifier: package-private. Visible in this package only.
    private String vin; // Visible only inside this class.

    public Vehicle(String name, int wheelCount) {
        this.name = name;
        this.wheelCount = wheelCount;
        this.vin = generateVin(); // A class can always use its own private members.
    }

    // A public getter is the usual way to let outside code read a private field,
    // without letting it change the value.
    public String getVin() {
        return vin;
    }

    protected void accelerate(int amount) {
        speed += amount;
    }

    void service() {
        System.out.println(name + " serviced (" + wheelCount + " wheels).");
    }

    private String generateVin() {
        return "VIN-" + Math.abs(name.hashCode());
    }
}
