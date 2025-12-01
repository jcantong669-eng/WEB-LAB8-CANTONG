package com.example.cantong.lab_8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @QueryMapping
    public List<Product> getProducts() { return this.productService.getProducts(); }

    @QueryMapping
    public Product getProductById(@Argument int id) { return this.productService.getProductById(id); }

    @MutationMapping
    public Product addProduct(@Argument String name, @Argument float price) { return this.productService.addProduct(name, price); }

    @MutationMapping
    public String deleteProductById(@Argument int id) { return this.productService.deleteProductById(id); }

    @MutationMapping
    public Product updateProductById(@Argument int id, @Argument String name, @Argument float price) { return this.productService.updateProductById(id, name, price); }
}

