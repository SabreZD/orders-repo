package za.ac.cput.ordersystem.domain;

public class OrderRequestDTO {
    public String type;

    public String status;

    // instore
    public double immediatePayment;
    public String cashierName;

    // online
    public String deliveryAddress;
    public String shippingCode;

    public String customerId;
}
