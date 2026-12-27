package powertrack.model;

/**
 * Domestic Consumer
 * Demonstrates:
 * - Subclassing Consumer
 * - Multi-dimensional array: double[][] slab table [slab_limit, rate]
 * - Method overriding for computeEnergyCharge
 * - Calling super(...) constructor
 */
public class DomesticConsumer extends Consumer {
    // 2D Array: [Slab Upper Bound, Rate per unit]
    private final double[][] slabTable = {
        {100, 1.90},   // 0 - 100 units @ Rs. 1.90
        {200, 4.20},   // Next 200 units (101 - 300) @ Rs. 4.20
        {Double.MAX_VALUE, 7.50} // Excess (> 300) @ Rs. 7.50
    };

    public DomesticConsumer(String name, String address, double sanctionedLoad) {
        super(name, address, sanctionedLoad, "Domestic");
    }

    public DomesticConsumer(String serviceNumber, String name, String address, double sanctionedLoad) {
        super(serviceNumber, name, address, sanctionedLoad, "Domestic");
    }

    @Override
    public double computeEnergyCharge(int units) {
        double totalCharge = 0.0;
        int remainingUnits = units;

        // Slab 1: 0 - 100
        int s1 = (int) Math.min(remainingUnits, slabTable[0][0]);
        totalCharge += s1 * slabTable[0][1];
        remainingUnits -= s1;

        // Slab 2: 101 - 300
        if (remainingUnits > 0) {
            int s2 = (int) Math.min(remainingUnits, slabTable[1][0]);
            totalCharge += s2 * slabTable[1][1];
            remainingUnits -= s2;
        }

        // Slab 3: > 300
        if (remainingUnits > 0) {
            totalCharge += remainingUnits * slabTable[2][1];
        }

        return Math.round(totalCharge * 100.0) / 100.0;
    }
}
