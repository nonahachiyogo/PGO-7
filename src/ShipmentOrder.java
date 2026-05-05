public abstract class ShipmentOrder implements SummaryPrintable{
    private String orderNumber;
    private String customerName;
    private double distanceKm;
    protected double baseFee;
    private boolean insured;
    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    //template method
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }

    //common methods

    private void printProcessingResult() {
        System.out.println("Processing " + getShipmentType() + " order:" + orderNumber);
    }



    private double applyInsurance(double price) {
        return insured ? price * 1.07 : price;
    }

    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty()) throw new IllegalArgumentException("Invalid order number");
        if (distanceKm  <= 0) throw new IllegalArgumentException("Distance must be positive");


    }


    @Override
    public String buildSummaryLine() {
        return String.format("(%s) Order: %s | Customer: %s | Price: %.2f PLN" , getShipmentType(), orderNumber, customerName, lastCalculatedPrice);
    }

    protected void validateSpecificRules() {}
    protected double applyBusinessDiscount(double price) {
        return price;
    }


    //abstract methods
    protected abstract double calculateAdditionalFee();
    protected abstract double calculateBasePrice();
    public abstract String getShipmentType();



    //getter
    public double getDistanceKm() {
        return distanceKm;
    }




}
