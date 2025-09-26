package net.tsogzolmaa.Ecommerce.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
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
import java.util.UUID;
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
    @Override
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

    //to add items to cart give cart id with CartItemDto lists with 3 properties
    //1. productId, 2. quantity, 3.deliveryOptionId
    public Cart addItemsToCart(Long cartId, List<CartItemDto> cartItemDtos) {
        // Retrieve the cart by its ID (or create a new one if it doesn't exist)
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        // Loop through each CartItemDto
        List<CartItem> cartItems = new ArrayList<>();

        for (CartItemDto cartItemDto : cartItemDtos) {

            // Convert UUID from String
            String productId = cartItemDto.getProductId();
            Long deliveryOptionId = cartItemDto.getDeliveryOptionId();

            CartItem cartItem = cartItemMapper.mapToCartItem(cartItemDto);
            // Fetch Product and DeliveryOption from DB using their IDs
//            Product product = productsRepository.findById(productId)
//                    .orElseThrow(() -> new RuntimeException("Product not found"));
//
//            DeliveryOption deliveryOption = deliveryOptionRepository.findById(deliveryOptionId)
//                    .orElseThrow(() -> new RuntimeException("Delivery Option not found"));

            // Create CartItem and set its properties
//            CartItem cartItem = new CartItem();
//            cartItem.setProduct(product);
//            cartItem.setQuantity(cartItemDto.getQuantity());
//            cartItem.setDeliveryOption(deliveryOption);

            // Add the CartItem to the list
            cartItems.add(cartItem);
        }

        // Add all CartItems to the Cart
        cart.setItems(cartItems);

        // Save Cart and CartItems to the database
        cartRepository.save(cart);
        cartItemRepository.saveAll(cartItems);  // Saves the list of CartItems

        // Calculate total price for the cart
        //cart.calculateTotalPrice();

        return cart;
    }

    @Override
    public Cart addNewCartById(Long cartId) {
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        return cartRepository.save(cart);
    }

    @Override
    public Cart getAllCart(Long cartId){
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        return cart;
    }

    @Override
    public List<CartItemDto> getItemsInCart(Long cartId, String expand) {
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        List<CartItem> cartItems = cart.getItems();

//        List<CartItem> cartItemList = cartItemDtoList.stream().map((oneCartItemDto)
//                ->cartItemMapper.mapToCartItem(oneCartItemDto)).collect(Collectors.toList());


        List<CartItemDto> cartItemDtoList = cartItems.stream()
                .map((oneCartItem)
                        -> cartItemMapper.mapToDto(oneCartItem, expand)).toList();
        return cartItemDtoList;

    }

    @Override
    public List<DeliveryOption> getAllDeliveryOptions() {
        List<DeliveryOption> deliveryOptions = deliveryOptionRepository.findAll();
        return deliveryOptions;
    }

    @Override
    public DeliveryOption addNewDeliveryOption(DeliveryOption deliveryOption) {

        DeliveryOption savedDeliveryOption = deliveryOptionRepository.save(deliveryOption);
        return savedDeliveryOption;
    }

    @Override
    public void deleteCartById(Long cartId) {
        cartRepository.deleteById(cartId);
    }



}
