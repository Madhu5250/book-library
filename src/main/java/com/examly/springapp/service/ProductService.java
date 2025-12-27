package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product updateProduct(Long id, Product product);
    List<Product> getProductsByCategoryName(String categoryName);
    List<Product> getProductByName(String name);
}
