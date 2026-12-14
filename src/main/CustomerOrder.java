package main;


public class CustomerOrder {
    private final String orderNumber;
    private final Customer customer;
    private final String productName;

    public CustomerOrder(String orderNumber, Customer customer, String productName) {
        this.orderNumber = orderNumber;
        this.customer = customer;
        this.productName = productName;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getProductName() {
        return productName;
    }
}
