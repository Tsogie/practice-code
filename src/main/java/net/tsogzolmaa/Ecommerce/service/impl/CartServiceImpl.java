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
import java.util.Iterator;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemMapper cartItemMapper;
    private final CartItemRepository  cartItemRepository;

    public CartServiceImpl(CartRepository cartRepository,
                           CartItemMapper cartItemMapper, CartItemRepository  cartItemRepository) {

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

        List<CartItemDto> cartItemDtoList = cartItems.stream()
                .map((oneCartItem)
                        -> cartItemMapper.mapToDto(oneCartItem, expand)).toList();
        return cartItemDtoList;

    }

    //to add items to cart give cart id with CartItemDto lists with 3 properties
    //1. productId, 2. quantity, 3.deliveryOptionId
    @Override
    public Cart addItemsToCart(Long cartId, List<CartItemDto> cartItemDtos) {

        Cart cart = cartRepository.findById(cartId).orElse(new Cart());

        List<CartItem> cartItems = new ArrayList<>();

        for (CartItemDto cartItemDto : cartItemDtos) {

            CartItem cartItem = cartItemMapper.mapToCartItem(cartItemDto);

            cartItems.add(cartItem);
        }

        cart.setItems(cartItems);

        cart.setTotalPrice(calculateCartSummary(cart.getId()).getTotalCostCents().doubleValue());

        cartRepository.save(cart);
        cartItemRepository.saveAll(cartItems);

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

        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal deliveryTotal = BigDecimal.ZERO;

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

    @Override
    public void deleteCartItemByProdId(Long cartId, String prodId) {
        Cart cart = cartRepository.findById(cartId).orElse(new Cart());
        List<CartItem> cartItems = cart.getItems();

        cartItems.removeIf(cartItem -> cartItem.getProduct().getId().equals(prodId));

        cartRepository.save(cart);
    }


}


