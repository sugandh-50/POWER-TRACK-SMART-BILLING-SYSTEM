package powertrack.model;

/**
 * Abstract Class Consumer
 * Demonstrates:
 * - Abstract class and abstract method computeEnergyCharge(int units)
 * - Constructor overloading and this(...) constructor chaining
 * - Encapsulation with private fields and public/protected getters
 * - final constant ELECTRICITY_DUTY_RATE
 * - final method serviceNumberFormat() that cannot be overridden
 * - Arrays: int[6] for 6-month historical consumption
 */
public abstract class Consumer {
    public static final double ELECTRICITY_DUTY_RATE = 0.05; // 5% duty

    private final String serviceNumber;
    private String name;
    private String address;
    private double sanctionedLoad; // in kW
    private String category;
    private int[] previousSixReadings; // int[6] array for abnormality checks
    private boolean meterFaulty;

    // Overloaded Constructor 1: Default address and load
    public Consumer(String name) {
        this(name, "Apex Nagar Main", 1.0, "Domestic");
    }

    // Overloaded Constructor 2: Custom name and address, default load
    public Consumer(String name, String address) {
        this(name, address, 2.0, "Domestic");
    }

    // Overloaded Constructor 3: Full parameter initialization
    public Consumer(String name, String address, double sanctionedLoad, String category) {
        this.name = name;
        this.address = address;
        this.sanctionedLoad = sanctionedLoad;
        this.category = category;
        this.serviceNumber = generateServiceNumber();
        this.previousSixReadings = new int[6];
        this.meterFaulty = false;
    }

    // Constructor with explicit service number (e.g. from database)
    public Consumer(String serviceNumber, String name, String address, double sanctionedLoad, String category) {
        this.serviceNumber = serviceNumber;
        this.name = name;
        this.address = address;
        this.sanctionedLoad = sanctionedLoad;
        this.category = category;
        this.previousSixReadings = new int[6];
        this.meterFaulty = false;
    }

    // Static counter for unique ID generation
    private static int sequenceCounter = 100;

    private static synchronized String generateServiceNumber() {
        return "4521-" + String.format("%04d", ++sequenceCounter);
    }

    // final method - cannot be overridden by any subclass
    public final String serviceNumberFormat() {
        return "[" + this.category.toUpperCase() + "] " + this.serviceNumber;
    }

    // Abstract method to be overridden by subclasses (Runtime Polymorphism)
    public abstract double computeEnergyCharge(int units);

    // Abnormality check: calculate 6-month average from int[6]
    public double getSixMonthAverage() {
        int sum = 0;
        int count = 0;
        for (int r : this.previousSixReadings) {
            if (r > 0) {
                sum += r;
                count++;
            }
        }
        return count == 0 ? 100.0 : (double) sum / count;
    }

    public boolean isAbnormal(int currentUnits) {
        double avg = getSixMonthAverage();
        return avg > 0 && currentUnits > (2.0 * avg);
    }

    // Getters and Setters
    public String getServiceNumber() { return serviceNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getSanctionedLoad() { return sanctionedLoad; }
    public void setSanctionedLoad(double load) { this.sanctionedLoad = load; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int[] getPreviousSixReadings() { return previousSixReadings; }
    public void setPreviousSixReadings(int[] readings) { this.previousSixReadings = readings; }
    public boolean isMeterFaulty() { return meterFaulty; }
    public void setMeterFaulty(boolean faulty) { this.meterFaulty = faulty; }

    @Override
    public String toString() {
        return serviceNumber + " | " + name + " (" + category + ") - Load: " + sanctionedLoad + " kW";
    }
}
