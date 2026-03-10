/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import java.util.ArrayList;
import java.util.List;
import models.Product;

/**
 *
 * @author PC
 */
public class ProductService {
    private static final List<Product> products = new ArrayList<>();

    static {
        products.add(new Product("p01", "iPhone 15 Pro", 25000000));
        products.add(new Product("p02", "Samsung Galaxy S24 Ultra", 28000000));
        products.add(new Product("p03", "Macbook Pro M3", 45000000));
        products.add(new Product("p04", "Dell XPS 15", 40000000));
    }

    public static List<Product> getProducts() {
        return products;
    }

    public static Product getProductById(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        return null;
    }
}
