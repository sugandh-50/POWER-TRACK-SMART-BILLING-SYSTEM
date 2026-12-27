package powertrack.model;

/**
 * Bill Data Entity
 */
public class Bill {
    private String billNo;
    private String serviceNumber;
    private String consumerName;
    private String category;
    private String month;
    private int units;
    private double energyCharges;
    private double fixedCharges;
    private double electricityDuty;
    private double powerFactorAdjustment;
    private double demandCharges;
    private double surcharge;
    private double totalAmount;
    private String dueDate;
    private boolean paid;
    private String paymentDate;

    public Bill(String billNo, String serviceNumber, String consumerName, String category,
                String month, int units, double energyCharges, double fixedCharges,
                double electricityDuty, double totalAmount, String dueDate) {
        this.billNo = billNo;
        this.serviceNumber = serviceNumber;
        this.consumerName = consumerName;
        this.category = category;
        this.month = month;
        this.units = units;
        this.energyCharges = energyCharges;
        this.fixedCharges = fixedCharges;
        this.electricityDuty = electricityDuty;
        this.totalAmount = totalAmount;
        this.dueDate = dueDate;
        this.paid = false;
        this.surcharge = 0.0;
        this.powerFactorAdjustment = 0.0;
        this.demandCharges = 0.0;
    }

    // Getters and Setters
    public String getBillNo() { return billNo; }
    public String getServiceNumber() { return serviceNumber; }
    public String getConsumerName() { return consumerName; }
    public String getCategory() { return category; }
    public String getMonth() { return month; }
    public int getUnits() { return units; }
    public double getEnergyCharges() { return energyCharges; }
    public double getFixedCharges() { return fixedCharges; }
    public double getElectricityDuty() { return electricityDuty; }
    public double getPowerFactorAdjustment() { return powerFactorAdjustment; }
    public void setPowerFactorAdjustment(double adj) { this.powerFactorAdjustment = adj; }
    public double getDemandCharges() { return demandCharges; }
    public void setDemandCharges(double dc) { this.demandCharges = dc; }
    public double getSurcharge() { return surcharge; }
    public void setSurcharge(double sc) { this.surcharge = sc; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double total) { this.totalAmount = total; }
    public String getDueDate() { return dueDate; }
    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }
    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String date) { this.paymentDate = date; }

    public String formatInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append("----- ELECTRICITY BILL -----\n");
        sb.append("Bill No:        ").append(billNo).append("\n");
        sb.append("Service No:     ").append(serviceNumber).append("\n");
        sb.append("Consumer:       ").append(consumerName).append(" (").append(category).append(")\n");
        sb.append("Month:          ").append(month).append("\n");
        sb.append("Units:          ").append(units).append("\n");
        sb.append(String.format("Energy Charges: Rs. %,.2f\n", energyCharges));
        sb.append(String.format("Fixed Charges:  Rs. %,.2f\n", fixedCharges));
        sb.append(String.format("Electricity Duty: Rs. %,.2f\n", electricityDuty));
        if (demandCharges > 0) {
            sb.append(String.format("Demand Charges: Rs. %,.2f\n", demandCharges));
        }
        if (surcharge > 0) {
            sb.append(String.format("Late Surcharge: Rs. %,.2f\n", surcharge));
        }
        sb.append("-----------------------------\n");
        sb.append(String.format("Total:          Rs. %,.2f\n", totalAmount));
        sb.append("Due Date:       ").append(dueDate).append("\n");
        sb.append("Status:         ").append(paid ? "PAID (" + paymentDate + ")" : "UNPAID").append("\n");
        return sb.toString();
    }
}
