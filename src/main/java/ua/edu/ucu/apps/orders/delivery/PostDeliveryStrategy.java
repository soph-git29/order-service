package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.UUID;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with Ukrposhta; the tracking note starts with "Ukrposhta". */
public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        String tracking = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "Ukrposhta: " + items.size() + " item(s) on the way, tracking number " + tracking;
    }
}
