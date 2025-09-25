package net.tsogzolmaa.Ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.tsogzolmaa.Ecommerce.entity.Rating;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    private String id;

    private String image;
    private String name;
    private Rating rating;
    private double priceCents;
    private List<String> keywords;
}
