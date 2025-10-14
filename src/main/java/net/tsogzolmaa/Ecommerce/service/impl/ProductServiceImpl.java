package net.tsogzolmaa.Ecommerce.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.dto.DeliveryOptionDto;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
import net.tsogzolmaa.Ecommerce.entity.CartItem;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import net.tsogzolmaa.Ecommerce.entity.Product;
import net.tsogzolmaa.Ecommerce.mapper.CartItemMapper;
import net.tsogzolmaa.Ecommerce.mapper.ProductMapper;
import net.tsogzolmaa.Ecommerce.repository.CartItemRepository;
import net.tsogzolmaa.Ecommerce.repository.CartRepository;
import net.tsogzolmaa.Ecommerce.repository.DeliveryOptionRepository;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import net.tsogzolmaa.Ecommerce.service.ProductsService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductsService {

    private ProductsRepository productsRepository;
    private CartItemRepository cartItemRepository;
    private CartRepository cartRepository;
    private DeliveryOptionRepository deliveryOptionRepository;
    private final ObjectMapper objectMapper;
    private final CartItemMapper cartItemMapper;

    @Transactional
    @Override
    public List<ProductDto> addProductsFromFile() throws IOException {
        // Path to your products.json file
        File file = new File("src/main/resources/products.json");

        // Read the JSON file into a list of ProductDto objects
        List<ProductDto> productDtoList = objectMapper.readValue(file, new TypeReference<List<ProductDto>>(){});

        // Convert ProductDto list to Product entity list
        List<Product> productList = productDtoList.stream()
                .map(ProductMapper::mapToProduct)  // Convert DTOs to entities
                .toList();

        // Save all products to the database
        productsRepository.saveAll(productList);

        return productDtoList;  // Return the original ProductDto list for confirmation

    }

    //adding one product json to productRepository
    @Override
    public ProductDto addProduct(ProductDto productDto) {

        Product product = ProductMapper.mapToProduct(productDto);
        Product savedProduct = productsRepository.save(product);
        return ProductMapper.mapToDto(savedProduct);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> productList = productsRepository.findAll();
        List<ProductDto> productDtoList = productList.stream().map((oneProduct)
                -> ProductMapper.mapToDto(oneProduct)).collect(Collectors.toList());

        return productDtoList;
    }

    //addCartFromFile is not working atm

    public List<CartItemDto> addCartFromFile() throws IOException {
        // Path to your products.json file
        File file = new File("src/main/resources/cart.json");

        // Read the JSON file into a list of ProductDto objects
        List<CartItemDto> cartItemDtoList = objectMapper.readValue(file, new TypeReference<List<CartItemDto>>(){});

        // Convert ProductDto list to Product entity list
        List<CartItem> cartItemList = cartItemDtoList.stream().map((oneCartItemDto)
                ->cartItemMapper.mapToCartItem(oneCartItemDto)).collect(Collectors.toList());

        // Save all products to the database
        cartItemRepository.saveAll(cartItemList);

        return cartItemDtoList;  // Return the original ProductDto list for confirmation

    }

    @Override
    public List<DeliveryOptionDto> getAllDeliveryOptions(String expand) {

        List<DeliveryOption> deliveryOptions = deliveryOptionRepository.findAll();
        boolean includeEstimatedTime = "estimatedDeliveryTime".equalsIgnoreCase(expand);


        List<DeliveryOptionDto> deliveryOptionDtoList = deliveryOptions.stream()
                .map(option -> {
                    DeliveryOptionDto dto = new DeliveryOptionDto();
                    dto.setId(option.getId());
                    dto.setPriceCents(option.getPriceCents());
                    dto.setDeliveryDays(option.getDeliveryDays());

                    if (includeEstimatedTime) {
                        long estimatedTimeMs = System.currentTimeMillis() +
                                option.getDeliveryDays() * 24L * 60 * 60 * 1000;
                        dto.setEstimatedDeliveryTimeMs(estimatedTimeMs);

                    }

                    return dto;
                })
                .collect(Collectors.toList());

        return deliveryOptionDtoList;
    }

    @Override
    public DeliveryOption addNewDeliveryOption(DeliveryOption deliveryOption) {

        DeliveryOption savedDeliveryOption = deliveryOptionRepository.save(deliveryOption);
        return savedDeliveryOption;
    }



}
