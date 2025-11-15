import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Custom exception for Appliance related errors.
 */
class ApplianceException extends Exception {
    public ApplianceException(String message) {
        super(message);
    }
}

/**
 * Abstract base class representing a generic Electrical Appliance.
 * Contains common properties like name, power consumption, and electromagnetic emission.
 */
abstract class ElectricalAppliance {
    private String name;
    private double power; // Power in Watts (W)
    private double emission; // Electromagnetic emission level (arbitrary units, e.g., μT)
    private boolean isPluggedIn;

    public ElectricalAppliance(String name, double power, double emission) {
        if (power < 0 || emission < 0) {
            throw new IllegalArgumentException("Power and emission must be non-negative.");
        }
        this.name = name;
        this.power = power;
        this.emission = emission;
        this.isPluggedIn = false;
    }

    public void plugIn() {
        isPluggedIn = true;
    }

    public void unplug() {
        isPluggedIn = false;
    }

    public boolean isPluggedIn() {
        return isPluggedIn;
    }

    public String getName() {
        return name;
    }

    public double getPower() {
        return power;
    }

    public double getEmission() {
        return emission;
    }

    @Override
    public String toString() {
        return String.format("%-20s | Power: %6.1f W | Emission: %4.1f | Plugged In: %s", 
                name, power, emission, (isPluggedIn ? "Yes" : "No"));
    }
}

/**
 * Subclass 1: Kitchen Appliances (e.g., Microwave, Blender).
 */
class KitchenAppliance extends ElectricalAppliance {
    public KitchenAppliance(String name, double power, double emission) {
        super(name, power, emission);
    }
}

/**
 * Subclass 2: Computing Devices (e.g., Laptop, Router).
 */
class ComputingDevice extends ElectricalAppliance {
    public ComputingDevice(String name, double power, double emission) {
        super(name, power, emission);
    }
}

/**
 * Subclass 3: Entertainment Devices (e.g., TV, Console).
 */
class EntertainmentDevice extends ElectricalAppliance {
    public EntertainmentDevice(String name, double power, double emission) {
        super(name, power, emission);
    }
}

/**
 * Container class representing an Apartment.
 * Manages a collection of electrical appliances.
 */
class Apartment {
    private List<ElectricalAppliance> appliances;

    public Apartment() {
        this.appliances = new ArrayList<>();
    }

    /**
     * Adds an appliance to the apartment.
     */
    public void addAppliance(ElectricalAppliance appliance) {
        appliances.add(appliance);
    }

    /**
     * Simulates plugging in specific appliances.
     */
    public void plugInAppliance(int index) throws ApplianceException {
        if (index < 0 || index >= appliances.size()) {
            throw new ApplianceException("Invalid appliance index: " + index);
        }
        appliances.get(index).plugIn();
    }

    /**
     * Calculates total power consumption of all PLUGGED IN appliances.
     */
    public double calculateTotalPower() {
        double total = 0;
        for (ElectricalAppliance app : appliances) {
            if (app.isPluggedIn()) {
                total += app.getPower();
            }
        }
        return total;
    }

    /**
     * Sorts appliances by Power consumption (Ascending).
     */
    public void sortByPower() {
        Collections.sort(appliances, Comparator.comparingDouble(ElectricalAppliance::getPower));
    }

    /**
     * Finds appliances within a specific range of Electromagnetic Emission.
     */
    public List<ElectricalAppliance> findByEmissionRange(double min, double max) throws ApplianceException {
        if (min > max) {
            throw new ApplianceException("Invalid range: min > max");
        }
        
        List<ElectricalAppliance> result = new ArrayList<>();
        for (ElectricalAppliance app : appliances) {
            if (app.getEmission() >= min && app.getEmission() <= max) {
                result.add(app);
            }
        }
        
        if (result.isEmpty()) {
            throw new ApplianceException("No appliances found in emission range [" + min + " - " + max + "]");
        }
        return result;
    }

    public void printAppliances() {
        for (ElectricalAppliance app : appliances) {
            System.out.println(app);
        }
    }
}

/**
 * Main class for Lab 5 (Variant 2).
 */
public class lab5 {
    public static void main(String[] args) {
        System.out.println("Lab Work No.5 - Java Hierarchy");
        System.out.println("Student: Tsyhanenko Hryhorii, Variant 2\n");

        try {
            Apartment myApartment = new Apartment();

            // 1. Creating and adding appliances
            myApartment.addAppliance(new KitchenAppliance("Microwave", 1200.0, 5.5));
            myApartment.addAppliance(new KitchenAppliance("Fridge", 300.0, 1.2));
            myApartment.addAppliance(new ComputingDevice("Gaming Laptop", 250.0, 2.1));
            myApartment.addAppliance(new ComputingDevice("WiFi Router", 15.0, 8.5));
            myApartment.addAppliance(new EntertainmentDevice("OLED TV 65\"", 150.0, 3.0));
            myApartment.addAppliance(new EntertainmentDevice("PlayStation 5", 350.0, 2.5));

            System.out.println("--- Initial List of Appliances ---");
            myApartment.printAppliances();

            // 2. Plugging in some devices
            myApartment.plugInAppliance(0); // Microwave
            myApartment.plugInAppliance(1); // Fridge
            myApartment.plugInAppliance(3); // Router
            myApartment.plugInAppliance(4); // TV

            // 3. Calculating total power
            double totalPower = myApartment.calculateTotalPower();
            System.out.println("\n--- Total Consumed Power (Plugged In only) ---");
            System.out.println("Total Power: " + totalPower + " Watts");

            // 4. Sorting by Power
            System.out.println("\n--- Appliances Sorted by Power (Ascending) ---");
            myApartment.sortByPower();
            myApartment.printAppliances();

            // 5. Finding by Emission Range
            double minEmission = 2.0;
            double maxEmission = 4.0;
            System.out.println("\n--- Finding Appliances with Emission between " + minEmission + " and " + maxEmission + " ---");
            
            List<ElectricalAppliance> found = myApartment.findByEmissionRange(minEmission, maxEmission);
            for (ElectricalAppliance app : found) {
                System.out.println("Found: " + app.getName() + " (Emission: " + app.getEmission() + ")");
            }

        } catch (ApplianceException e) {
            System.err.println("Business Logic Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Data Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected Error: " + e.getMessage());
        }
    }
}