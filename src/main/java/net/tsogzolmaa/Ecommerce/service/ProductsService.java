package net.tsogzolmaa.Ecommerce.service;

import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.dto.DeliveryOptionDto;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public interface ProductsService {

    ProductDto addProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    List<ProductDto> addProductsFromFile() throws IOException;

    DeliveryOption addNewDeliveryOption(DeliveryOption deliveryOption);

    List<DeliveryOptionDto> getAllDeliveryOptions(String expand);

}
