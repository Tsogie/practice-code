package net.tsogzolmaa.Ecommerce.controller;


import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
import net.tsogzolmaa.Ecommerce.entity.CartSummary;
import net.tsogzolmaa.Ecommerce.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RequestMapping("/api")
@CrossOrigin("*")
@RestController
public class CartController {

    private CartService cartService;

    //code for cart service, by sending cart items getting back cart summary
    @GetMapping("{cartId}")
    public ResponseEntity<CartSummary> getCartSummary(@PathVariable Long cartId) {
        CartSummary cartSummary = cartService.calculateCartSummary(cartId);
        return new ResponseEntity<>(cartSummary, HttpStatus.OK);
    }

    //creating a new cart
    //http://localhost:3000/api/cart/{id}
    @PostMapping("/cart/{cartId}")
    public ResponseEntity<Cart> addNewCart(@PathVariable Long cartId){
        Cart newCart = cartService.addNewCartById(cartId);
        return new ResponseEntity<>(newCart, HttpStatus.OK);
    }

    //??????
    //GET API to get cart by id
    //response is Cart object, if no such cart exists, it will create new cart(id: null, items:null, tp: 0.0)
    //but detail endees garna ghdee neg object, make it array of object cart items bolgoh
    //http://localhost:3000/api/carts/{cartId}
    @GetMapping("/carts/{cartId}")
    public ResponseEntity<Cart>  getCartById(@PathVariable Long cartId) {
        Cart cart = cartService.getCartById(cartId);
        return new ResponseEntity<>(cart, HttpStatus.OK);
    }


    //adding items to cart with cart id, list of items which are CartItemDto
    //http://localhost:3000/api/{cartId}/cart-items
    @PostMapping("{cartId}/cart-items")
    public ResponseEntity<Cart> addItemsToCart(@PathVariable Long cartId,
                                               @RequestBody List<CartItemDto> cartItemDtos) {
        Cart savedCart = cartService.addItemsToCart(cartId, cartItemDtos);
        return new ResponseEntity<>(savedCart, HttpStatus.OK);
    }

    //adding one item to cart
    @PostMapping("{cartId}/cart-item")
    public ResponseEntity<Cart> addItemToCart(@PathVariable Long cartId,
                                               @RequestBody CartItemDto cartItemDto) {
        Cart savedCart = cartService.addItemToCart(cartId, cartItemDto);
        return new ResponseEntity<>(savedCart, HttpStatus.OK);
    }

    //to delete cart by id

    @DeleteMapping("carts/{cartId}")
    public void deleteCartById(@PathVariable Long cartId) {
        cartService.deleteCartById(cartId);
    }

    //getting only items in cart (as an array of items) by cart id

    //http://localhost:3000/api/cart-items
    //http://localhost:3000/api/cart-items?expand=product

    @GetMapping("/cart-items")
    public ResponseEntity<List<CartItemDto>> getAllCartItems(@RequestParam(required = false)
                                                             String expand) {
        List <CartItemDto> cartItemDtoList = cartService.getItemsInCart(Long.parseLong("4"), expand);
        return new ResponseEntity<>(cartItemDtoList, HttpStatus.OK);

    }

    //delet cart item by product id

    @DeleteMapping("{cartId}/{prodId}")
    public void deleteCartItemByProdId(@PathVariable Long cartId, @PathVariable String prodId) {

        cartService.deleteCartItemByProdId(cartId, prodId);

    }

}//class
