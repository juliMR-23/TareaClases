package interfaces;

import classes.Order;

import java.math.BigDecimal;

public interface PaymentGateway {
    String authorize(Order order, BigDecimal amount);
}
