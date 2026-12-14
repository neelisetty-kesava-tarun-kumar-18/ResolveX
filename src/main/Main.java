package main;

import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final SupportRequestService requestService = new SupportRequestService(DemoData.createOrders());

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("========================================");
        System.out.println(" ResolveX Mini | NovaCart Support Desk");
        System.out.println("========================================");
        showDemoOrders();

        boolean running = true;
        while (running) {
            System.out.println("\n1. Create a damaged-product request");
            System.out.println("2. Track a request");
            System.out.println("3. Exit");
            String choice = readRequired("Choose an option: ");

            switch (choice) {
                case "1" -> createRequest();
                case "2" -> trackRequest();
                case "3" -> running = false;
                default -> System.out.println("Please enter 1, 2, or 3.");
            }
        }

        System.out.println("Goodbye. Requests are cleared when this program closes.");
    }

    private void showDemoOrders() {
        System.out.println("\nSample orders you can use:");
        for (CustomerOrder order : DemoData.createOrders()) {
            System.out.printf("- %s | %s | %s | %s%n",
                    order.getCustomer().getName(),
                    order.getCustomer().getEmail(),
                    order.getOrderNumber(),
                    order.getProductName());
        }
    }

    private void createRequest() {
        System.out.println("\nEnter the customer and product details:");
        String name = readRequired("Full name: ");
        String email = readRequired("Email: ");
        String orderNumber = readRequired("Order number: ");
        String product = readRequired("Product name: ");
        String summary = readRequired("Short summary: ");
        String description = readRequired("Describe the issue: ");

        SupportRequest request = requestService.createRequest(
                name, email, orderNumber, product, summary, description);
        request.printDetails();

        if (request.getStatus() == RequestStatus.UNDER_REVIEW) {
            System.out.println("The order details matched. A support team member will review this request.");
        } else {
            System.out.println("The request was saved. A support team member needs to verify the details.");
        }
    }

    private void trackRequest() {
        String trackingId = readRequired("Tracking ID: ");
        String email = readRequired("Email used for the request: ");
        requestService.findRequest(trackingId, email).ifPresentOrElse(
                SupportRequest::printDetails,
                () -> System.out.println("No request was found for that tracking ID and email."));
    }

    private String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Please enter a value.");
        }
    }
}
