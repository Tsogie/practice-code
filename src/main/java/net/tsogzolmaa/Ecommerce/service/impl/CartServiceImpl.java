package net.tsogzolmaa.Ecommerce.service.impl;

import jakarta.persistence.EntityNotFoundException;
import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.*;
import net.tsogzolmaa.Ecommerce.mapper.CartItemMapper;
import net.tsogzolmaa.Ecommerce.repository.CartItemRepository;
import net.tsogzolmaa.Ecommerce.repository.CartRepository;
import net.tsogzolmaa.Ecommerce.repository.DeliveryOptionRepository;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import net.tsogzolmaa.Ecommerce.service.CartService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductsRepository productRepo;
    private final DeliveryOptionRepository deliveryRepo;
    private final CartItemMapper cartItemMapper;
    private final CartItemRepository  cartItemRepository;

    public CartServiceImpl(ProductsRepository productRepo,
                           DeliveryOptionRepository deliveryRepo, CartRepository cartRepository,
                           CartItemMapper cartItemMapper, CartItemRepository  cartItemRepository) {
        this.productRepo = productRepo;
        this.deliveryRepo = deliveryRepo;
        this.cartRepository = cartRepository;
        this.cartItemMapper = cartItemMapper;
        this.cartItemRepository = cartItemRepository;

    }

    @Override
    public Cart addNewCartById(Long cartId) {
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        return cartRepository.save(cart);
    }

    @Override
    public Cart getCartById(Long cartId){
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        return cart;
    }

    @Override
    public void deleteCartById(Long cartId) {
        cartRepository.deleteById(cartId);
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

    //to add items to cart give cart id with CartItemDto lists with 3 properties
    //1. productId, 2. quantity, 3.deliveryOptionId
    @Override
    public Cart addItemsToCart(Long cartId, List<CartItemDto> cartItemDtos) {
        // Retrieve the cart by its ID (or create a new one if it doesn't exist)
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        // Loop through each CartItemDto
        List<CartItem> cartItems = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal deliveryTotal = BigDecimal.ZERO;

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

            BigDecimal qty = BigDecimal.valueOf(cartItem.getQuantity());
            BigDecimal productPrice = BigDecimal.valueOf(cartItem.getProduct().getPriceCents());
            subtotal = subtotal.add(productPrice.multiply(qty));

            BigDecimal deliveryPrice = BigDecimal.valueOf(cartItem.getDeliveryOption().getPriceCents());
            deliveryTotal = deliveryTotal.add(deliveryPrice);
            // Add the CartItem to the list
            cartItems.add(cartItem);
        }

        BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.20)); // example VAT
        BigDecimal total = subtotal.add(tax).add(deliveryTotal);

        // Add all CartItems to the Cart
        cart.setItems(cartItems);
        //CartSummary calculatedCartSummary = calculateCartSummary(cartId);
        //double totalPrice = Double.parseDouble(String.valueOf(calculatedCartSummary.getTotal()));
        double totalPrice = Double.parseDouble(String.valueOf(total));
        cart.setTotalPrice(totalPrice);
        // Save Cart and CartItems to the database
        cartRepository.save(cart);
        cartItemRepository.saveAll(cartItems);  // Saves the list of CartItems

        return cart;
    }


    //add one item to cart

    @Override
    public Cart addItemToCart(Long cartId, CartItemDto cartItemDto) {
        // Retrieve the cart by its ID
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        cart.getItems().forEach(cartItem -> {

            if(cartItem.getProduct().getId().equals(cartItemDto.getProductId()) ) {
                cart.getItems().remove(cartItem);
                cartItemDto.setQuantity(cartItem.getQuantity() + cartItemDto.getQuantity());
            }
        });

        CartItem foundCartItem = cartItemMapper.mapToCartItem(cartItemDto);
        List<CartItem> itemsInCart = cart.getItems();
        itemsInCart.add(foundCartItem);
        cart.setItems(itemsInCart);
        cartRepository.save(cart);

        return cart;
    }

    @Override
    public CartSummary calculateCartSummary(Long cartId) {
        // gather ids
        //cartId
        //1.cart repo
        //2.get items
        
        Cart cartById = cartRepository.findById(cartId).
                orElseThrow( () -> new EntityNotFoundException("Cart not found"));
        List<CartItem> cartItemsIn = cartById.getItems();

//        Set<String> productIds = cartItems.stream()
//                .map(CartItemDto::getProductId)
//                .collect(Collectors.toSet());
//
//        Set<Long> deliveryIds = cartItems.stream()
//                .map(CartItemDto::getDeliveryOptionId)
//                .collect(Collectors.toSet());

        // bulk fetch
//        Map<String, Product> products = productRepo.findAllById(productIds)
//                .stream().collect(Collectors.toMap(Product::getId, p -> p));
//        Map<Long, DeliveryOption> deliveries = deliveryRepo.findAllById(deliveryIds)
//                .stream().collect(Collectors.toMap(DeliveryOption::getId, d -> d));

        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal deliveryTotal = BigDecimal.ZERO;

//        for (var item : cartItems) {
//            Product p = products.get(item.getProductId());
//            if (p == null) throw new EntityNotFoundException("Product not found: " + item.getProductId());
//
//            DeliveryOption d = deliveries.get(item.getDeliveryOptionId());
//            if (d == null) throw new EntityNotFoundException("Delivery option not found: " + item.getDeliveryOptionId());
//
//            BigDecimal qty = BigDecimal.valueOf(item.getQuantity());
//
//            // product price (assuming p.getPriceCents() returns long or double)
//            BigDecimal productPrice = BigDecimal.valueOf(p.getPriceCents());
//            subtotal = subtotal.add(productPrice.multiply(qty));
//
//            // delivery price (assuming d.getPriceCents() returns long or double)
//            BigDecimal deliveryPrice = BigDecimal.valueOf(d.getPriceCents());
//            deliveryTotal = deliveryTotal.add(deliveryPrice);
//
//        }

        int totalItems = 0;
        for (var item : cartItemsIn) {
            totalItems = totalItems + item.getQuantity();
            //getting quantity of each product in this loop
            BigDecimal qty = BigDecimal.valueOf(item.getQuantity());
            BigDecimal productPrice = BigDecimal.valueOf(item.getProduct().getPriceCents());
            subtotal = subtotal.add(productPrice.multiply(qty));

            BigDecimal deliveryPrice = BigDecimal.valueOf(item.getDeliveryOption().getPriceCents());
            deliveryTotal = deliveryTotal.add(deliveryPrice);

        }

        BigDecimal costBeforeTax = subtotal.add(deliveryTotal);
        BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.10)); // example VAT
        BigDecimal total = costBeforeTax.add(tax);


        return new CartSummary(totalItems, subtotal, deliveryTotal, costBeforeTax, tax, total);

    }

}


