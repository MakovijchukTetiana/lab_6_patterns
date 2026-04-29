package org.example;

import javax.inject.Inject;

public class CustomerRepository {
    private final StoreDatabase db;

    @Inject
    public CustomerRepository(StoreDatabase db) {
        this.db = db;
    }
}