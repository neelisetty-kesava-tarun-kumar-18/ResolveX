package main;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class SupportRequestService {
    private final List<CustomerOrder> sampleOrders;
    private final Map<String, SupportRequest> requests = new LinkedHashMap<>();
    private int nextTrackingNumber = 1001;

    public SupportRequestService(List<CustomerOrder> sampleOrders) {
        this.sampleOrders = sampleOrders;
    }

    public SupportRequest createRequest(
            String customerName,
            String customerEmail,
            String orderNumber,
            String productName,
            String summary,
            String description) {
        String cleanName = customerName.trim();
        String cleanEmail = customerEmail.trim();
        String cleanOrderNumber = orderNumber.trim();
        String cleanProduct = productName.trim();

        boolean orderMatches = sampleOrders.stream().anyMatch(order ->
                same(order.getOrderNumber(), cleanOrderNumber)
                        && same(order.getProductName(), cleanProduct)
                        && same(order.getCustomer().getName(), cleanName)
                        && same(order.getCustomer().getEmail(), cleanEmail));

        RequestStatus status = orderMatches
                ? RequestStatus.UNDER_REVIEW
                : RequestStatus.NEEDS_VERIFICATION;
        String trackingId = "RX-" + nextTrackingNumber++;

        SupportRequest request = new SupportRequest(
                trackingId,
                cleanName,
                cleanEmail,
                cleanOrderNumber,
                cleanProduct,
                summary.trim(),
                description.trim(),
                status);

        requests.put(trackingId, request);
        return request;
    }

    public Optional<SupportRequest> findRequest(String trackingId, String customerEmail) {
        SupportRequest request = requests.get(trackingId.trim().toUpperCase(Locale.ROOT));
        if (request == null || !same(request.getCustomerEmail(), customerEmail.trim())) {
            return Optional.empty();
        }
        return Optional.of(request);
    }

    private boolean same(String first, String second) {
        return first.equalsIgnoreCase(second);
    }
}
