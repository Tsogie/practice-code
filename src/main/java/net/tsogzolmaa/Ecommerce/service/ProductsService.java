package net.tsogzolmaa.Ecommerce.service;

import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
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

    List<CartItemDto> addCartFromFile() throws IOException;

    Cart addItemsToCart(Long cartId, List<CartItemDto> cartItemDtos);

    Cart addNewCartById(Long cartId);

    Cart getAllCart(Long cartId);

    DeliveryOption addNewDeliveryOption(DeliveryOption deliveryOption);

    void deleteCartById(Long cartId);

    List<CartItemDto> getItemsInCart(Long cartId, String expand);

    List<DeliveryOption> getAllDeliveryOptions();

    //List<EmployeeDto> getAllEmployees();
    //EmployeeDto createEmployee(EmployeeDto employeeDto);
}
