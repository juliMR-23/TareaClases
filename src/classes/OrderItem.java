package classes;

import exceptions.InvalidProductExcep;

import java.math.BigDecimal;

public class OrderItem {
    private Product product;
    private final int quantity;

    public OrderItem(Product p, int q) {
        if(q<0 || q>20)throw
                new InvalidProductExcep("Quantity must be between 0 and 20");
        product = p;
        quantity = q;
    }

    BigDecimal getSubtotal(){
        return product.getPrice().multiply(new BigDecimal(quantity));
    }
}
