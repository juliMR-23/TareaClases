package classes;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {
    private UUID id = UUID.randomUUID();
    private String name;
    private BigDecimal price;
    private boolean active;

    public Product(String name, BigDecimal price, boolean active) {
        this.name = name;
        this.price = price;
        this.active = active;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
