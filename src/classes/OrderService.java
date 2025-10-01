package classes;

import interfaces.*;

import java.math.BigDecimal;
import java.util.ArrayList;

public class OrderService implements Validator, PaymentGateway, PricingStrategy{
    private PricingStrategy pricing;
    private PaymentGateway payment;
    private ArrayList<Validator> validators;
    private Inventory inventory;

    public OrderService(PricingStrategy pricing, PaymentGateway payment, ArrayList<Validator> validators, Inventory inventory) {
        this.pricing = pricing;
        this.payment = payment;
        this.validators = validators;
        this.inventory = inventory;
    }


    @Override
    public String authorize(Order order, BigDecimal amount) {
        return "";
    }

    @Override
    public BigDecimal total(Order order) {
        return null;
    }

    @Override
    public void validate(Order order) {

    }
}
