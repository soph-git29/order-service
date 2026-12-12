package ua.edu.ucu.apps.orders.order;

/** An observer of our own: prints a log line for every status change. Order did not change to add it. */
public class LoggingOrderObserver implements OrderObserver {
    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("[log] order #" + order.getId() + " -> " + status);
    }
}
