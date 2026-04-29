package org.example;

import javax.inject.Inject;

public class NotificationService {
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    @Inject
    public NotificationService(ProductRepository productRepo, CustomerRepository customerRepo) {
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
    }
}