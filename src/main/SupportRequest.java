package main;

public class SupportRequest {
    private final String trackingId;
    private final String customerName;
    private final String customerEmail;
    private final String orderNumber;
    private final String productName;
    private final String summary;
    private final String description;
    private final RequestStatus status;

    public SupportRequest(
            String trackingId,
            String customerName,
            String customerEmail,
            String orderNumber,
            String productName,
            String summary,
            String description,
            RequestStatus status) {
        this.trackingId = trackingId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.orderNumber = orderNumber;
        this.productName = productName;
        this.summary = summary;
        this.description = description;
        this.status = status;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void printDetails() {
        System.out.println("\n--- Request details ---");
        System.out.println("Tracking ID: " + trackingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Order: " + orderNumber);
        System.out.println("Product: " + productName);
        System.out.println("Summary: " + summary);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status.getLabel());
    }
}
