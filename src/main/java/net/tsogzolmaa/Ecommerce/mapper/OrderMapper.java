package net.tsogzolmaa.Ecommerce.mapper;

import net.tsogzolmaa.Ecommerce.dto.OrderDto;
import net.tsogzolmaa.Ecommerce.dto.OrderItemDto;
import net.tsogzolmaa.Ecommerce.entity.Order;
import net.tsogzolmaa.Ecommerce.entity.OrderItem;

import java.util.List;

public class OrderMapper {

    public static Order mapToOrder(OrderDto orderDto) {
        return new Order(
                orderDto.getId(),
                orderDto.getOrderTimeMs(),
                orderDto.getTotalCostCents()
        );
    }

    public static OrderDto mapToDto(Order order, String expand) {

        List<OrderItem> orderItemList = order.getProducts();
        List<OrderItemDto> orderItemDtoList = orderItemList.stream()
                .map((oneOrderItemDto)
                        -> OrderItemMapper.mapToDto(oneOrderItemDto, expand)).toList();

        return new OrderDto(
                order.getId(),
                order.getOrderTimeMs(),
                order.getTotalCostCents(),
                orderItemDtoList
        );
    }
}
