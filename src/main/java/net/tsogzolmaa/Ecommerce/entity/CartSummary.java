package net.tsogzolmaa.Ecommerce.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartSummary {

    //return new CartSummary(subtotal, tax, deliveryTotal, total);
    private BigDecimal subtotal;
    private BigDecimal tax;
    private BigDecimal deliveryTotal;
    private BigDecimal total;
}
