package classes;

import java.util.UUID;

public class Customer {
    private UUID id = UUID.randomUUID();
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
