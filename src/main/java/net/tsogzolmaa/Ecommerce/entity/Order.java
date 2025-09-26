package net.tsogzolmaa.Ecommerce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  // Use GenerationType.AUTO or manually set the UUID
    private String id;  // Use UUID as the ID type

    private Long orderTimeMs;  // Order timestamp in milliseconds
    private int totalCostCents;  // Total cost of the order in cents

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> products;  // List of order items (products in the order)

    @PrePersist
    public void generateId() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();  // Generate UUID before persisting
        }
    }
}


