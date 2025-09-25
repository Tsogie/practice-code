package net.tsogzolmaa.Ecommerce.mapper;

import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.Product;

public class ProductMapper {
    public static ProductDto mapToDto(Product product) {
        return new ProductDto(
                product.getId(),
                product.getImage(),
                product.getName(),
                product.getRating(),
                product.getPriceCents(),
                product.getKeywords()
        );

    }
    public static Product mapToProduct(ProductDto productDto) {

        return new Product(
                productDto.getId(),
                productDto.getImage(),
                productDto.getName(),
                productDto.getRating(),
                productDto.getPriceCents(),
                productDto.getKeywords()
        );
    }
}
