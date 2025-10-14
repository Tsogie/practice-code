package net.tsogzolmaa.Ecommerce.service;

import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
import net.tsogzolmaa.Ecommerce.entity.CartSummary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CartService {

    Cart addNewCartById(Long cartId);

    Cart getCartById(Long cartId);

    void deleteCartById(Long cartId);

    Cart addItemsToCart(Long cartId, List<CartItemDto> cartItemDtos);

    Cart addItemToCart(Long cartId, CartItemDto cartItemDto);

    List<CartItemDto> getItemsInCart(Long cartId, String expand);

    CartSummary calculateCartSummary(Long cartId);

    void deleteCartItemByProdId(Long cartId, String prodId);
}
