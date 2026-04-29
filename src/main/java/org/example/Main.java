package org.example;

public class Main {
    public static void main(String[] args) {
        StoreComponent component = DaggerStoreComponent.create();
        OnlineStoreApp app = component.getStoreApp();
        app.start();
    }
}