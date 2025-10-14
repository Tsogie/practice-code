package net.tsogzolmaa.Ecommerce.controller;


import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.OrderDto;
import net.tsogzolmaa.Ecommerce.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/orders")
@AllArgsConstructor
public class OrderController {

    OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> addNewOrder(@RequestBody OrderDto orderDto) {

        OrderDto newOrder = orderService.addNewOrder(orderDto);
        return ResponseEntity.ok(newOrder);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders(@RequestParam(required = false)
                                                           String expand) {
        List<OrderDto> orderDtoList = orderService.getAllOrders(expand);
        return ResponseEntity.ok(orderDtoList);
    }

    @PostMapping("/{cartId}")
    public ResponseEntity<OrderDto> createOrder(@PathVariable Long cartId){
        OrderDto dto = orderService.createOrder(cartId);
        return  ResponseEntity.ok(dto);
    }
}
