package net.tsogzolmaa.Ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class OrderDto {


    private String id;
    private Long orderTimeMs;
    private double totalCostCents;
    private List<OrderItemDto> products;

}
