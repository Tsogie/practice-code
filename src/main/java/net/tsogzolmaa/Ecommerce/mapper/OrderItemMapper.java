package net.tsogzolmaa.Ecommerce.mapper;

import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.OrderItemDto;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import net.tsogzolmaa.Ecommerce.entity.Order;
import net.tsogzolmaa.Ecommerce.entity.OrderItem;
import net.tsogzolmaa.Ecommerce.entity.Product;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import org.springframework.stereotype.Component;


@AllArgsConstructor
@Component
public class OrderItemMapper {

    private ProductsRepository productsRepository;

    public OrderItem mapToOrderItem(OrderItemDto orderItemDto, Order order) {

        String productId = String.valueOf(orderItemDto.getProductId());
        Product foundProduct = productsRepository.findById(productId).orElseThrow();

        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProduct(foundProduct);
        orderItem.setQuantity(orderItemDto.getQuantity());
        orderItem.setEstimatedDeliveryTimeMs(orderItemDto.getEstimatedDeliveryTimeMs());

        return orderItem;

    }

    public static OrderItemDto mapToDto(OrderItem orderItem, String expand) {

        String productId = String.valueOf(orderItem.getProduct().getId());
        OrderItemDto orderItemDto = new OrderItemDto(
                productId,
                orderItem.getQuantity(),
                orderItem.getEstimatedDeliveryTimeMs()
        );

        if ("product".equalsIgnoreCase(expand)) {
            ProductDto productDto = ProductMapper.mapToDto(orderItem.getProduct());
            orderItemDto.setProduct(productDto);
        }

        return orderItemDto;
    }
}
