package org.example;

import dagger.Component;

@Component
public interface StoreComponent {
    OnlineStoreApp getStoreApp();
}