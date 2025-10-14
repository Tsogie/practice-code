package net.tsogzolmaa.Ecommerce.controller;

import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.DeliveryOptionDto;
import net.tsogzolmaa.Ecommerce.dto.RequestToChangeDelivery;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import net.tsogzolmaa.Ecommerce.service.OrderService;
import net.tsogzolmaa.Ecommerce.service.ProductsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api")
@RestController
public class DeliveryController {

    private ProductsService productsService;
    private OrderService orderService;

    //adding delivery options which, passing one delivery object one at a time
    //currently all delivery 3 options are saved in database
    //http://localhost:3000/api/delivery
    @PostMapping("/delivery")
    public ResponseEntity<DeliveryOption> addNewDeliveryOption(
            @RequestBody DeliveryOption deliveryOption)
    {
        DeliveryOption savedDeliveryOption = productsService.addNewDeliveryOption(deliveryOption);
        return new ResponseEntity<>(savedDeliveryOption, HttpStatus.OK);
    }

    //getting all delivery options
    //http://localhost:3000/api/delivery-options
    @GetMapping("/delivery-options")
    public ResponseEntity<List<DeliveryOptionDto>> getAllDeliveryOptions(@RequestParam(required = false)
                                                                          String expand) {
        List<DeliveryOptionDto> deliveryOptionDtos = productsService.getAllDeliveryOptions(expand);
        return new ResponseEntity<>(deliveryOptionDtos, HttpStatus.OK);
    }

    @PostMapping("/{cartId}/update-delivery-option")
    public void updateDeliveryOption(@PathVariable Long cartId, @RequestBody RequestToChangeDelivery request){
        orderService.updateDeliveryOption(cartId, request);
    }

}

