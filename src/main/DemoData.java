package main;

import java.util.ArrayList;
import java.util.List;

public class DemoData {
    private DemoData() {
    }

    public static List<CustomerOrder> createOrders() {
        Customer asha = new Customer("Asha Raman", "asha.raman@example.test");
        Customer jordan = new Customer("Jordan Lee", "jordan.lee@example.test");

        List<CustomerOrder> orders = new ArrayList<>();
        orders.add(new CustomerOrder("NC-1042", asha, "NovaSound Studio Headset"));
        orders.add(new CustomerOrder("NC-1018", asha, "NovaSound Mini Speaker"));
        orders.add(new CustomerOrder("NC-0993", jordan, "NovaCharge Adapter"));
        return orders;
    }
}