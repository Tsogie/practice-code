package net.tsogzolmaa.Ecommerce.service;


import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.*;
import net.tsogzolmaa.Ecommerce.entity.*;
import net.tsogzolmaa.Ecommerce.mapper.OrderItemMapper;
import net.tsogzolmaa.Ecommerce.mapper.OrderMapper;
import net.tsogzolmaa.Ecommerce.repository.*;
import net.tsogzolmaa.Ecommerce.service.impl.CartServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class OrderService {


    private final OrderRepository orderRepository;
    private final DeliveryOptionRepository deliveryOptionRepository;
    private final OrderItemMapper orderItemMapper;
    private final CartRepository cartRepository;
    private final CartService cartService;


    public OrderService(
                        OrderRepository orderRepository,
                        OrderItemMapper orderItemMapper,
                        CartRepository cartRepository,
                        DeliveryOptionRepository deliveryOptionRepository,
                        CartService cartService) {
        this.orderRepository = orderRepository;
        this.orderItemMapper = orderItemMapper;
        this.cartRepository = cartRepository;
        this.deliveryOptionRepository = deliveryOptionRepository;
        this.cartService = cartService;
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

    //create order by cart id

    public OrderDto createOrder(Long cartId){
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setOrderTimeMs(System.currentTimeMillis());

        List<OrderItem> orderItems = new ArrayList<>();
        CartSummary summary = cartService.calculateCartSummary(cartId);
        BigDecimal total = summary.getTotalCostCents();
        double priceCents = total.doubleValue();
        order.setTotalCostCents(priceCents);
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());

            int deliveryDays = cartItem.getDeliveryOption().getDeliveryDays();
            long estimatedDeliveryTimeMs = System.currentTimeMillis() + deliveryDays * 24L * 60 * 60 * 1000;

            orderItem.setEstimatedDeliveryTimeMs(estimatedDeliveryTimeMs);

            orderItems.add(orderItem);
        }

        order.setProducts(orderItems);
        orderRepository.save(order);

        cart.setItems(null);
        cartRepository.save(cart);
        //cartRepository.delete(cart);
        String expand = "hi";
        return OrderMapper.mapToDto(order, expand);
    }
}
