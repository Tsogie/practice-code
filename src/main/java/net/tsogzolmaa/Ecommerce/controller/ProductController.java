package net.tsogzolmaa.Ecommerce.controller;

import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
import net.tsogzolmaa.Ecommerce.entity.CartItem;
import net.tsogzolmaa.Ecommerce.entity.DeliveryOption;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.service.ProductsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class ProductController {

    private ProductsService productsService;

    //http://localhost:3000/api
    @PostMapping
    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto) {
        ProductDto addedProductDto = productsService.addProduct(productDto);
        return new ResponseEntity<>(addedProductDto, HttpStatus.CREATED);
    }


    //http://localhost:3000/api/products
    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> productDtoList = productsService.getAllProducts();
        return new ResponseEntity<>(productDtoList, HttpStatus.OK);
    }

    // This endpoint will return the image for a given product URL
    @GetMapping("/images/{imageName}")
    public ResponseEntity<Resource> getImage(@PathVariable String imageName) throws Exception {
        // Define the directory where images are stored
        Path path = Paths.get("src/main/resources/static/images/products/" + imageName);

        // Create a URL resource for the image
        Resource resource = new UrlResource(path.toUri());

        // If the resource doesn't exist, return 404
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        // Return the image resource with proper content type
        return ResponseEntity.ok().body(resource);
    }

    //to save all product to database at once

    //http://localhost:3000/api/products/bulk
    @PostMapping("products/bulk")
    public ResponseEntity<List<ProductDto>> addProductsFromJson() {
        try {
            List<ProductDto> addedProducts = productsService.addProductsFromFile();
            return new ResponseEntity<>(addedProducts, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //creating a new cart
    //http://localhost:3000/api/cart/{id}
    @PostMapping("/cart/{cartId}")
    public ResponseEntity<Cart> addNewCartById(@PathVariable Long cartId){
        Cart newCart = productsService.addNewCartById(cartId);
        return new ResponseEntity<>(newCart, HttpStatus.OK);
    }

    //??????
    //GET API to get all carts
    //but detail endees garna ghdee neg object, make it array of object cart items bolgoh
    //http://localhost:3000/api/carts/{cartId}
    @GetMapping("/carts/{cartId}")
    public ResponseEntity<Cart>  getAllCart(@PathVariable Long cartId) {
        Cart cart = productsService.getAllCart(cartId);
        return new ResponseEntity<>(cart, HttpStatus.OK);
    }


    //adding items to cart with cart id, list of items which are CartItemDto
    //http://localhost:3000/api/{cartId}/cart-items
    @PostMapping("{cartId}/cart-items")
    public ResponseEntity<Cart> addItemsToCart(@PathVariable Long cartId,
                                               @RequestBody List<CartItemDto> cartItemDtos) {
        Cart savedCart = productsService.addItemsToCart(cartId, cartItemDtos);
        return new ResponseEntity<>(savedCart, HttpStatus.OK);
    }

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

    //to delete cart by id

    @DeleteMapping("carts/{cartId}")
    public void deleteCartById(@PathVariable Long cartId) {
        productsService.deleteCartById(cartId);
    }

    //getting only items in cart by cart id

    //http://localhost:3000/api/products/cart-items
    //http://localhost:3000/api/products/cart-items?expand=product

    @GetMapping("/cart-items")
    public ResponseEntity<List<CartItemDto>> getAllCartItems(@RequestParam(required = false)
                                                                 String expand) {
        List <CartItemDto> cartItemDtoList = productsService.getItemsInCart(Long.parseLong("3"), expand);
        return new ResponseEntity<>(cartItemDtoList, HttpStatus.OK);

    }

}
