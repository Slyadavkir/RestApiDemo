package com.wipro.RestApiDemo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.RestApiDemo.entity.Product;
import com.wipro.RestApiDemo.repository.ProductRepository;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductRepository repo;

    // Save Product
    @PostMapping("/product")
    public ResponseEntity<Product> saveProduct(@RequestBody Product product) {

        Product newProduct = repo.save(product);

        return ResponseEntity.ok(newProduct);
    }

    // Get All Products
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        return ResponseEntity.ok(repo.findAll());
    }

    // Get Product By ID
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {

        Optional<Product> product = repo.findById(id);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Update Product
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @RequestBody Product product) {

        Optional<Product> obj = repo.findById(id);

        if (obj.isPresent()) {

            Product existingProduct = obj.get();

            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setQuantity(product.getQuantity());

            repo.save(existingProduct);

            return ResponseEntity.ok(existingProduct);
        } else {

            return ResponseEntity.notFound().build();
        }
    }
}