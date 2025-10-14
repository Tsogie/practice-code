package net.tsogzolmaa.Ecommerce.mapper;

import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.CartItem;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import net.tsogzolmaa.Ecommerce.entity.Product;
import net.tsogzolmaa.Ecommerce.repository.DeliveryOptionRepository;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CartItemMapper {


    private ProductsRepository productsRepository;
    private DeliveryOptionRepository deliveryOptionRepository;

    public CartItemDto mapToDto(CartItem cartItem, String expand) {

            CartItemDto dto = new CartItemDto(
                    cartItem.getId(),
                    cartItem.getProduct() != null ? cartItem.getProduct().getId() : null,  // Extract productId from Product entity
                    cartItem.getQuantity(),
                    cartItem.getDeliveryOption() != null ? cartItem.getDeliveryOption().getId() : null // Extract deliveryOptionId from DeliveryOption entity
            );

            // Expand product details if requested
            if ("product".equalsIgnoreCase(expand)) {
                Product product = cartItem.getProduct();
                if (product != null) {
                    // Set the full product object in the DTO
                    dto.setProduct(product);
                }
                DeliveryOption deliveryOption = cartItem.getDeliveryOption();
                if (deliveryOption != null) {
                    // Set the full deliveryOption object in the DTO
                    dto.setDeliveryOption(deliveryOption);
                }
            }

            // Expand delivery option details if requested
//            if ("deliveryOption".equalsIgnoreCase(expand)) {
//
//            }

            return dto;
    }

    public CartItem mapToCartItem(CartItemDto cartItemDto) {

        Product product = productsRepository.findById(cartItemDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Fetch the DeliveryOption entity using deliveryOptionId from DTO
        DeliveryOption deliveryOption = deliveryOptionRepository.findById(cartItemDto.getDeliveryOptionId())
                .orElseThrow(() -> new RuntimeException("DeliveryOption not found"));

        return new CartItem(
            cartItemDto.getId(),
            product,  // Set the actual Product entity
            cartItemDto.getQuantity(),
            deliveryOption  // Set the actual DeliveryOption entity
        );
    }
}
