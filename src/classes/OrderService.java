package classes;

import interfaces.*;

import java.util.ArrayList;

public class OrderService {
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
}
