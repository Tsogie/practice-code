package net.tsogzolmaa.Ecommerce.controller;

import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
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
    public ResponseEntity<List<DeliveryOption>> getAllDeliveryOptions() {
        List<DeliveryOption> deliveryOptions = productsService.getAllDeliveryOptions();
        return new ResponseEntity<>(deliveryOptions, HttpStatus.OK);
    }

}

