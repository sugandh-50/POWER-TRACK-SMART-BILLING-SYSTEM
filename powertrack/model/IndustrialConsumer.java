package powertrack.model;

import powertrack.exception.LoadExceededException;

/**
 * Industrial Consumer
 * Level 3 Multilevel Chain: Consumer -> CommercialConsumer -> IndustrialConsumer
 * Declared FINAL so it cannot be extended further.
 * Adds:
 * - recordedDemand (kW)
 * - powerFactor (0.0 to 1.0)
 * - Demand charges & Power Factor penalties/rebates
 * - Throws LoadExceededException if recordedDemand > sanctionedLoad
 */
public final class IndustrialConsumer extends CommercialConsumer {
    private double recordedDemand; // in kW
    private double powerFactor;    // e.g. 0.88
    private static final double BASE_RATE = 6.80; // Rs. 6.80 per unit
    private static final double DEMAND_RATE_PER_KVA = 250.0; // Rs. 250 per kVA

    public IndustrialConsumer(String name, String address, double sanctionedLoad,
                              double recordedDemand, double powerFactor) {
        super(name, address, sanctionedLoad, "Industrial-Manufacturing");
        this.setCategory("Industrial");
        this.recordedDemand = recordedDemand;
        this.powerFactor = powerFactor;
    }

    public IndustrialConsumer(String serviceNumber, String name, String address, double sanctionedLoad,
                              double recordedDemand, double powerFactor) {
        super(serviceNumber, name, address, sanctionedLoad, "Industrial-Manufacturing");
        this.setCategory("Industrial");
        this.recordedDemand = recordedDemand;
        this.powerFactor = powerFactor;
    }

    public double getRecordedDemand() { return recordedDemand; }
    public void setRecordedDemand(double demand) { this.recordedDemand = demand; }
    public double getPowerFactor() { return powerFactor; }
    public void setPowerFactor(double pf) { this.powerFactor = pf; }

    /**
     * Checks sanctioned load compliance.
     * Throws custom LoadExceededException if exceeded.
     */
    public void validateSanctionedLoad() throws LoadExceededException {
        if (this.recordedDemand > this.getSanctionedLoad()) {
            throw new LoadExceededException(
                "LoadExceededException: Recorded demand (" + recordedDemand +
                " kW) exceeds sanctioned load (" + getSanctionedLoad() + " kW) for service " + getServiceNumber()
            );
        }
    }

    public double computeDemandCharges() {
        double kVA = powerFactor > 0 ? (recordedDemand / powerFactor) : recordedDemand;
        return Math.round(kVA * DEMAND_RATE_PER_KVA * 100.0) / 100.0;
    }

    public double computePowerFactorAdjustment(double baseEnergyCharge) {
        if (powerFactor < 0.90) {
            // 2% penalty per 0.01 drop below 0.90
            int drops = (int) Math.round((0.90 - powerFactor) * 100);
            return Math.round((baseEnergyCharge * (drops * 0.02)) * 100.0) / 100.0;
        } else if (powerFactor >= 0.95) {
            // 1% incentive rebate
            return -Math.round((baseEnergyCharge * 0.01) * 100.0) / 100.0;
        }
        return 0.0;
    }

    @Override
    public double computeEnergyCharge(int units) {
        // Flat industrial tariff
        return Math.round((units * BASE_RATE) * 100.0) / 100.0;
    }
}
