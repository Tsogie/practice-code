package net.tsogzolmaa.Ecommerce.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;  // Foreign Key reference to Product

    private int quantity;  // Quantity of the product in the cart

    @ManyToOne
    @JoinColumn(name = "delivery_option_id")
    private DeliveryOption deliveryOption;  // Foreign Key reference to DeliveryOption

    public CartItem(Product product, int quantity, DeliveryOption deliveryOption) {
        this.product = product;
        this.quantity = quantity;
        this.deliveryOption = deliveryOption;
    }
}

