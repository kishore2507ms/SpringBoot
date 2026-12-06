package com.learning.data.controller;

import com.learning.data.entities.Product;
import com.learning.data.repo.ProductRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.Retention;
import java.util.List;

@RestController
public class ProductController {


     private final ProductRepo productRepo;


     public ProductController(ProductRepo productRepo) {
         this.productRepo = productRepo;
     }

    @GetMapping("/products")
    public List<Product> getProducts() {

         return productRepo.findByTitleOrderByPrice("Diet Pepsi");
    }

}
