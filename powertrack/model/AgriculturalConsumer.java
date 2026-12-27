package powertrack.model;

/**
 * Agricultural Consumer
 * Subsidized flat rate tariff for irrigation tubewells
 */
public class AgriculturalConsumer extends Consumer {
    private static final double SUBSIDIZED_RATE = 0.75; // Rs. 0.75 per unit

    public AgriculturalConsumer(String name, String address, double sanctionedLoad) {
        super(name, address, sanctionedLoad, "Agricultural");
    }

    public AgriculturalConsumer(String serviceNumber, String name, String address, double sanctionedLoad) {
        super(serviceNumber, name, address, sanctionedLoad, "Agricultural");
    }

    @Override
    public double computeEnergyCharge(int units) {
        return Math.round((units * SUBSIDIZED_RATE) * 100.0) / 100.0;
    }
}
