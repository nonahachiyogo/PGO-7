public class PickupPointShipment extends ShipmentOrder {
    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String lockerSize, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = lockerSize;
        this.fragile = fragile;
    }


    @Override
    protected double calculateAdditionalFee() {
        double sizeFee = switch
                (lockerSize) {
            case "S" -> 5.0;
            case "M" -> 10.0;
            case "L" -> 18.0;
            default -> 0.0;
        };
        return fragile ? sizeFee + 12.0 : sizeFee;
    }

    @Override
    protected double calculateBasePrice() {
        return baseFee + (getDistanceKm() * 0.75);
    }

    @Override
    public String getShipmentType() {
        return "Pickup Point";
    }

    @Override
    protected void validateSpecificRules() {
        if(!lockerSize.matches("[SML]")){
            throw new IllegalArgumentException("Locker size must be S, M, or L");
        }
    }
}
