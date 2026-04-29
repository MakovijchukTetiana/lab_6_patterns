package org.example;

import javax.inject.Inject;
import java.util.List;
import java.util.ArrayList;

public class StoreDatabase {
    @Inject
    public StoreDatabase() {}

    public List<Product> fetchProducts() {
        List<Product> list = new ArrayList<>();
        list.add(new Product("Laptop", 1200.00));
        list.add(new Product("Smartphone", 800.50));
        list.add(new Product("Headphone", 150.99));
        return list;
    }
}