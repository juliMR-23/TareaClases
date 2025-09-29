package classes;

import enums.OrderStatus;
import interfaces.PricingStrategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class Order implements PricingStrategy {
    private UUID id = UUID.randomUUID();
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<OrderItem>();
    private OrderStatus status = OrderStatus.CREATED;

    public Order(Customer customer, OrderStatus status) {
        this.customer = customer;
        this.status = status;
    }

    public void addItem(Product p, int qty) {
        OrderItem item = new OrderItem(p, qty);
        items.add(item);
    }

    @Override
    public BigDecimal total(Order order) {
        return null;
    }
}
