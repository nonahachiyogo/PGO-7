public class DomesticCourierShipment extends ShipmentOrder {
    private double packageWeightKg;
    private boolean weekendDelivery;

    public DomesticCourierShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured,  double packageWeightKg, boolean weekendDelivery) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.packageWeightKg = packageWeightKg;
        this.weekendDelivery = weekendDelivery;
    }

    @Override
    protected double applyBusinessDiscount(double price) {
        return (getDistanceKm() >= 300) ? price  * 0.95 : price;
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = packageWeightKg * 4.00;

        return weekendDelivery ? fee + 25.0 : fee;
    }

    @Override
    protected double calculateBasePrice() {
        return baseFee + (getDistanceKm() * 1.20);
    }

    @Override
    public String getShipmentType() {
        return "Domestic courier";
    }
}
