package classes;

import enums.OrderStatus;
import interfaces.PricingStrategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class Order implements PricingStrategy {
    private final UUID id = UUID.randomUUID();
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<OrderItem>();
    private OrderStatus status = OrderStatus.CREATED;

    public Order(Customer customer) {
        this.customer = customer;
    }



    public void addItem(Product p, int qty) {
        items.add(new OrderItem(p, qty));
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public BigDecimal total(Order order) {
        BigDecimal total = BigDecimal.ZERO;//inicia en cero
        for (OrderItem item : items) {
            total= total.add(item.getSubtotal());// va aumentando, suma todos los subtotales
        }
        return total;
    }
}
