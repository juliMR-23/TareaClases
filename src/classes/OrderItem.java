package classes;

import java.math.BigDecimal;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product p, int q) {
        product = p;
        quantity = q;
    }

    BigDecimal subtotal(){
        return product.getPrice().multiply(new BigDecimal(quantity));
    }
}
