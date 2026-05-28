package com.bai3.controller;

import com.bai3.entity.Product;
import com.bai3.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // GET tất cả sản phẩm
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }


    // GET theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Long id) {

        Product product = repository.findById(id)
                .orElse(null);

        if(product == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }


    // POST thêm sản phẩm
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Valid @RequestBody Product product) {

        Product saved = repository.save(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

}
