package interfaces;

import classes.Order;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal total(Order order);
}
