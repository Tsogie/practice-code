package net.tsogzolmaa.Ecommerce.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {

    private String productId;
    private int quantity;
    private Long estimatedDeliveryTimeMs;
    private ProductDto product;

    public OrderItemDto(String productId, int quantity, Long estimatedDeliveryTimeMs) {
        this.productId = productId;
        this.quantity = quantity;
        this.estimatedDeliveryTimeMs = estimatedDeliveryTimeMs;
    }


}
