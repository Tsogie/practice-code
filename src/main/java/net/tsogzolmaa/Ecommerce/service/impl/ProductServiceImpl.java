package net.tsogzolmaa.Ecommerce.service.impl;

import lombok.AllArgsConstructor;
import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import net.tsogzolmaa.Ecommerce.entity.Product;
import net.tsogzolmaa.Ecommerce.mapper.ProductMapper;
import net.tsogzolmaa.Ecommerce.repository.ProductsRepository;
import net.tsogzolmaa.Ecommerce.service.ProductsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductsService {

    private ProductsRepository productsRepository;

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
