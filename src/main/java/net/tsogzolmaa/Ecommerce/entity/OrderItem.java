package net.tsogzolmaa.Ecommerce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_items")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Auto-incremented ID for order item

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;  // Reference to the Order

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;  // Reference to the Product

    private int quantity;
    private Long estimatedDeliveryTimeMs;

    public OrderItem(Long id, Product product, int quantity, Long estimatedDeliveryTimeMs) {
        this.id = id;
        this.order = null;
        this.product = product;
        this.quantity = quantity;
        this.estimatedDeliveryTimeMs = estimatedDeliveryTimeMs;
    }
}

