package classes;

import exceptions.InvalidProductExcep;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {
    private final UUID id = UUID.randomUUID();
    //se le pone final ya que el id de producto nunca debe cambiar una vez asignado
    private String name;
    private BigDecimal price;
    private boolean active=true;
    //por defecto: la cuenta está activa

    public Product(String name, BigDecimal price, boolean active) {
        if(name==null || name.isEmpty())throw
                new InvalidProductExcep("Name cannot be empty");
        if(price==null || price.signum()<=0)throw
            new InvalidProductExcep("Price cannot be empty or negative");
        this.name = name;
        this.price = price;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
