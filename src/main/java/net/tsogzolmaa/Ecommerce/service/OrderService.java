package net.tsogzolmaa.Ecommerce.service;


import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.*;
import net.tsogzolmaa.Ecommerce.entity.*;
import net.tsogzolmaa.Ecommerce.mapper.OrderItemMapper;
import net.tsogzolmaa.Ecommerce.mapper.OrderMapper;
import net.tsogzolmaa.Ecommerce.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class OrderService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final ProductsRepository productsRepository;
    private final DeliveryOptionRepository deliveryOptionRepository;
    private OrderItemMapper orderItemMapper;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;


    public OrderService(OrderItemRepository orderItemRepository,
                        OrderRepository orderRepository,
                        ProductsRepository productsRepository,
                        OrderItemMapper orderItemMapper,
                        CartRepository cartRepository,
                        DeliveryOptionRepository deliveryOptionRepository,
                        CartItemRepository cartItemRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.productsRepository = productsRepository;
        this.orderItemMapper = orderItemMapper;
        this.cartRepository = cartRepository;
        this.deliveryOptionRepository = deliveryOptionRepository;
        this.cartItemRepository = cartItemRepository;
    }



    public OrderDto addNewOrder(OrderDto orderDto) {

        //order but not with list of order items
        Order inOrder = OrderMapper.mapToOrder(orderDto);
        orderRepository.save(inOrder);

        List<OrderItemDto> orderItemDtoList = orderDto.getProducts();

        List<OrderItem> orderItemList = orderItemDtoList.stream()
                .map((oneOrderDtoItem)
                        -> orderItemMapper.mapToOrderItem(oneOrderDtoItem, inOrder)).toList();

        inOrder.setProducts(orderItemList);

        //orderItemRepository.saveAll(orderItemList);

        orderRepository.save(inOrder);

        return orderDto;
    }


    @Transactional
    public List<OrderDto> getAllOrders(String expand) {
        List<OrderDto> orderDtoList = new ArrayList<>();
        List<Order> orderList = orderRepository.findAll();
        orderDtoList = orderList.stream()
                .map((oneOrder)
                        -> OrderMapper.mapToDto(oneOrder, expand)).toList();
        return orderDtoList;
    }


    //update delivery option when radio button changes

    public void updateDeliveryOption(Long cartId, RequestToChangeDelivery request) {

        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        String prodId = request.getProductId();
        Long  deliveryOptionId = request.getDeliveryOptionId();

        DeliveryOption deliveryOption = deliveryOptionRepository.findById(deliveryOptionId).orElse(null);

        cart.getItems().forEach((item) -> {
            if (item.getProduct().getId().equals(prodId)){

                item.setDeliveryOption( deliveryOption );

            }
        });

        cartRepository.save(cart);

    }
}
