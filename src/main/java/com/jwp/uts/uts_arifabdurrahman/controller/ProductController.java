package com.jwp.uts.uts_arifabdurrahman.controller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.jwp.uts.uts_arifabdurrahman.domain.Product;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> productList = new ArrayList<>();
    private int nextId = 1;

    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    @PostMapping
    public String addProduct(@RequestBody Product product) {
        if (product.getName() == null || product.getName().isEmpty() ||
            product.getCategory() == null || product.getCategory().isEmpty() ||
            product.getPrice() == null) {
            return "All fields (name, category, price) must be filled!";
        }

        product.setId(nextId++);
        productList.add(product);
        return "Product added successfully with ID: " + product.getId();
    }

    @GetMapping("/{id}")
    public Object getProductById(@PathVariable int id) {
        for (Product p : productList) {
            if (p.getId() == id) {
                return p;
            }
        }
        return "Product not found";
    }
}
