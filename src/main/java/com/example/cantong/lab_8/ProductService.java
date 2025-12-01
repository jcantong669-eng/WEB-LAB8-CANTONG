package com.example.cantong.lab_8;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class ProductService {

    private static final List<Product> productList = new ArrayList<>();
    private static int productCountId = 0;

    static {
        productList.add(new Product(++productCountId, "Computer", 43000.00F));
        productList.add(new Product(++productCountId, "Laptop", 23999.99F));
        productList.add(new Product(++productCountId, "Desk", 1800.50F));
    }

    public List<Product> getProducts() { return productList; }

    public Product getProductById(int id) {
        Predicate <? super Product> predicate = product -> product.id() == id;
        return productList.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Product not found"));
    }

    public Product addProduct(String name, float price){
        return addProduct(++productCountId, name, price);
    }

    public Product addProduct(int id, String name, float price) {
        Product product = new Product(id, name, price);
        productList.add(product);
        return product;
    }

    public String deleteProductById(int id) {
        Predicate <? super Product> predicate = product -> product.id() == id;
        productList.remove(productList.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Product not found")));
        return "Product deleted successful";
    }

    public Product updateProductById(int id, String name, float price) {
        Predicate <? super Product> predicate = product -> product.id() == id;
        Product product = productList.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Product not found"));
        Product updatedProduct = new Product(id, name, price);
        this.deleteProductById(product.id());
        this.addProduct(updatedProduct.id(), updatedProduct.name(), updatedProduct.price());
        return updatedProduct;
    }
}
