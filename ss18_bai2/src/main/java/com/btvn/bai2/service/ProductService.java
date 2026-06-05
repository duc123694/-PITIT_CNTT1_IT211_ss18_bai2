package com.btvn.bai2.service;

import com.btvn.bai2.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product addProduct(Product product);
    Product updateProduct(Product product, Long id);
    void deleteProductById(Long id);
}
