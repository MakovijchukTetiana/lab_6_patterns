package org.example;

import javax.inject.Inject;

public class CartService {
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    @Inject
    public CartService(ProductRepository productRepo, CustomerRepository customerRepo) {
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
    }

    public void printCatalog() {
        System.out.println("Catalog of goods");
        productRepo.getAllProducts().forEach(System.out::println);
    }
}