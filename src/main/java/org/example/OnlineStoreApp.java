package org.example;

import javax.inject.Inject;

public class OnlineStoreApp {
    private final CartService cartService;
    private final CheckoutService checkoutService;
    private final NotificationService notificationService;

    @Inject
    public OnlineStoreApp(CartService cartService, CheckoutService checkoutService, NotificationService notificationService) {
        this.cartService = cartService;
        this.checkoutService = checkoutService;
        this.notificationService = notificationService;
    }

    public void start() {
        cartService.printCatalog();
    }
}