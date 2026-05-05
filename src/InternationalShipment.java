public class InternationalShipment extends ShipmentOrder {
    private  String destinationCountry;
    private boolean customsDocumentsRequired;
    private boolean expressDelivery;

    public InternationalShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String destinationCountry, boolean customsDocumentsRequired, boolean expressDelivery) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.destinationCountry = destinationCountry;
        this.customsDocumentsRequired = customsDocumentsRequired;
        this.expressDelivery = expressDelivery;
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = customsDocumentsRequired ? 45.0 : 0.0;
        return expressDelivery ? fee + 80.0 : fee;
    }

    @Override
    protected double calculateBasePrice() {
        return baseFee + (getDistanceKm() * 2.10);
    }

    @Override
    public String getShipmentType() {
        return "International";
    }

    @Override
    protected void validateSpecificRules() {
        if (destinationCountry == null || destinationCountry.isEmpty()) throw new IllegalArgumentException("Country must be specified ");
    }

    @Override
    protected double applyBusinessDiscount(double price) {
        if (!expressDelivery && getDistanceKm() > 1000){
            return price * 0.97;
        }
        return price;
    }
}
