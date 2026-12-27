package powertrack.model;

/**
 * Commercial Consumer
 * Part of multilevel hierarchy: Consumer -> CommercialConsumer -> IndustrialConsumer
 * Adds:
 * - businessType field
 * - Surcharge based on commercial establishment type
 */
public class CommercialConsumer extends Consumer {
    private String businessType; // e.g. "Retail", "Hotel", "Mall", "Office"

    private final double[][] commercialSlabs = {
        {200, 5.80},             // 0 - 200 units @ Rs. 5.80
        {Double.MAX_VALUE, 8.90} // > 200 units @ Rs. 8.90
    };

    public CommercialConsumer(String name, String address, double sanctionedLoad, String businessType) {
        super(name, address, sanctionedLoad, "Commercial");
        this.businessType = businessType;
    }

    public CommercialConsumer(String serviceNumber, String name, String address, double sanctionedLoad, String businessType) {
        super(serviceNumber, name, address, sanctionedLoad, "Commercial");
        this.businessType = businessType;
    }

    public String getBusinessType() { return businessType; }
    public void setBusinessType(String businessType) { this.businessType = businessType; }

    @Override
    public double computeEnergyCharge(int units) {
        double charge = 0.0;
        int remaining = units;

        int s1 = (int) Math.min(remaining, commercialSlabs[0][0]);
        charge += s1 * commercialSlabs[0][1];
        remaining -= s1;

        if (remaining > 0) {
            charge += remaining * commercialSlabs[1][1];
        }

        // Business type surcharge
        double multiplier = 1.0;
        if ("Hotel".equalsIgnoreCase(businessType) || "Restaurant".equalsIgnoreCase(businessType)) {
            multiplier = 1.10;
        } else if ("Mall".equalsIgnoreCase(businessType)) {
            multiplier = 1.15;
        } else if ("IT/Office".equalsIgnoreCase(businessType)) {
            multiplier = 1.05;
        }

        return Math.round((charge * multiplier) * 100.0) / 100.0;
    }
}
