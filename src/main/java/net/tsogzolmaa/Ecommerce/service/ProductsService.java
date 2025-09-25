package net.tsogzolmaa.Ecommerce.service;

import net.tsogzolmaa.Ecommerce.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public interface ProductsService {

    ProductDto addProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    List<ProductDto> addProductsFromFile() throws IOException;
    //List<EmployeeDto> getAllEmployees();
    //EmployeeDto createEmployee(EmployeeDto employeeDto);
}
