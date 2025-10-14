package net.tsogzolmaa.Ecommerce.controller;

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
}
