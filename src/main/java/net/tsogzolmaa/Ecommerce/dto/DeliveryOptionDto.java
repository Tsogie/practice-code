package net.tsogzolmaa.Ecommerce.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryOptionDto {

    private Long id;
    private double priceCents;
    private int deliveryDays;
    private Long estimatedDeliveryTimeMs; // optional field

}
