package org.example;

import javax.inject.Inject;

public class CheckoutService {
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    @Inject
    public CheckoutService(ProductRepository productRepo, CustomerRepository customerRepo) {
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
    }
}