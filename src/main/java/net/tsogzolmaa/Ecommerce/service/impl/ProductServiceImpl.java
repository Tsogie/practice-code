package net.tsogzolmaa.Ecommerce.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.Product;
import net.tsogzolmaa.Ecommerce.mapper.ProductMapper;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import net.tsogzolmaa.Ecommerce.service.ProductsService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductsService {

    private ProductsRepository productsRepository;
    private final ObjectMapper objectMapper;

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
}
