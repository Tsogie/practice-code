package net.tsogzolmaa.Ecommerce.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RequestToChangeDelivery {

    private String productId;
    private Long deliveryOptionId;
}
