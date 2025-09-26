package net.tsogzolmaa.Ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "delivery_options")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DeliveryOption {

    @Id
    private Long id;
    private double priceCents; // Shipping cost
    private int deliveryDays; // Days to deliver
}
