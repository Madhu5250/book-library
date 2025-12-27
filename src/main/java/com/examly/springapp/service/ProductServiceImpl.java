package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return productRepo.findById(id).map(existing -> {
            existing.setProductName(product.getProductName());
            existing.setDescription(product.getDescription());
            existing.setCategory(product.getCategory());
            return productRepo.save(existing);
        }).orElse(null);
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findByCategoryCategoryName(categoryName);
    }

    @Override
    public List<Product> getProductByName(String name) {
        return productRepo.findByProductName(name);
    }
}
