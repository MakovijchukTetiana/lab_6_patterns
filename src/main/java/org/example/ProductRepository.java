package org.example;

import javax.inject.Inject;
import java.util.List;

public class ProductRepository {
    private final StoreDatabase db;

    @Inject
    public ProductRepository(StoreDatabase db) {
        this.db = db;
    }

    public List<Product> getAllProducts() {
        return db.fetchProducts();
    }
}