package com.hcl.spring_demo.controller;


import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

//dependency is object another class need
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Product>> saveAll(
            @RequestBody List<Product> products) {

        for (Product product : products) {
            product.setId(null);
        }

        List<Product> savedProducts =
                productRepository.saveAll(products);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedProducts);
    }


    //getall the data
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    //get by id
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    //update
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {

        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return null;
        }
        existingProduct.setTitle(product.getTitle());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setImage(product.getImage());
        existingProduct.setRating(product.getRating());
        return productRepository.save(existingProduct);
    }

    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Integer id) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if(existingProduct == null) {
            return "product not found";
        }
        productRepository.delete(existingProduct);
        return "product deleted";

    }



}