package net.tsogzolmaa.Ecommerce.controller;

import net.tsogzolmaa.Ecommerce.dto.CartItemDto;
import net.tsogzolmaa.Ecommerce.entity.Cart;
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
@RequestMapping("/api/products")
public class ProductController {

    private ProductsService productsService;

    //http://localhost:3000/api/products
    @PostMapping
    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto) {
        ProductDto addedProductDto = productsService.addProduct(productDto);
        return new ResponseEntity<>(addedProductDto, HttpStatus.CREATED);
    }

    //http://localhost:3000/api/products
    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> productDtoList = productsService.getAllProducts();
        return new ResponseEntity<>(productDtoList, HttpStatus.OK);
    }

    // This endpoint will return the image for a given product URL
    @GetMapping("/images/products/{imageName}")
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
    @PostMapping("/bulk")
    public ResponseEntity<List<ProductDto>> addProductsFromJson() {
        try {
            List<ProductDto> addedProducts = productsService.addProductsFromFile();
            return new ResponseEntity<>(addedProducts, HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //creating a new cart
    //http://localhost:3000/api/products/cart/{id}
    @PostMapping("/cart/{cartId}")
    public ResponseEntity<Cart> addNewCartById(@PathVariable Long cartId){
        Cart newCart = productsService.addNewCartById(cartId);
        return new ResponseEntity<>(newCart, HttpStatus.OK);
    }

    //GET API to get all carts
    //http://localhost:3000/api/products/carts
    @GetMapping("/carts")
    public ResponseEntity<List<Cart>>  getAllCart() {
        List<Cart> cartList = productsService.getAllCart();
        return new ResponseEntity<>(cartList, HttpStatus.OK);
    }

    //adding items to cart with cart id, list of items which are CartItemDto
    //http://localhost:3000/api/products/{cartId}/cart-items
    @PostMapping("{cartId}/cart-items")
    public ResponseEntity<Cart> addItemsToCart(@PathVariable Long cartId,
                                               @RequestBody List<CartItemDto> cartItemDtos) {
        Cart savedCart = productsService.addItemsToCart(cartId, cartItemDtos);
        return new ResponseEntity<>(savedCart, HttpStatus.OK);
    }

    //adding delivery options which, passing one delivery object one at a time
    //currently all delivery 3 options are saved in database
    //http://localhost:3000/api/products/delivery
    @PostMapping("/delivery")
    public ResponseEntity<DeliveryOption> addNewDeliveryOption(
            @RequestBody DeliveryOption deliveryOption)
    {
        DeliveryOption savedDeliveryOption = productsService.addNewDeliveryOption(deliveryOption);
       return new ResponseEntity<>(savedDeliveryOption, HttpStatus.OK);
    }

    //to delete cart by id

    @DeleteMapping("carts/{cartId}")
    public void deleteCartById(@PathVariable Long cartId) {
        productsService.deleteCartById(cartId);
    }


}
