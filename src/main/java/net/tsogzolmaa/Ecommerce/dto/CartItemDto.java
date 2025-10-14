package net.tsogzolmaa.Ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import net.tsogzolmaa.Ecommerce.entity.Product;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {


    private Long id;
    private String productId;
    private int quantity;  // Quantity of the product in the cart
    private Long deliveryOptionId;  // Foreign Key reference to DeliveryOption

    private Product product;  // Optional - Will hold full Product object when expanded
    private DeliveryOption deliveryOption;

    public CartItemDto(Long id, String productId, int quantity, Long deliveryOptionId) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.deliveryOptionId = deliveryOptionId;
    }


}
