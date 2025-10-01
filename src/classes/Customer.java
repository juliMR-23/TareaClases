package classes;

import java.util.UUID;

public class Customer {
    private final UUID id = UUID.randomUUID();
    //final, ya que el id, será constante NUNCA CAMBIA
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
/* Op 2: usando record en vez de class
(record nunca cambia, una vez crea el objeto, se queda con los valores asignados inicialmente)
con record no se pueden hacer setters ni getters


public record Customer (UUID id, String name, String email) {
    public Customer(String name, String email) {
        this(UUID.randomUUID(), name, email);
    }
}


 */
