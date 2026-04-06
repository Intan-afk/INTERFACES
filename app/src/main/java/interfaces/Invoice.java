package interfaces;

public class Invoice implements Payable {
    private final String partNumber;
    private final int quantity;
    private final double pricePerItem;

    public Invoice(String part, int qty, double price) {
        this.partNumber = part;
        this.quantity = qty;
        this.pricePerItem = price;
    }
    @Override
    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }
    public String getPartNumber() {
        return partNumber;
    }

}