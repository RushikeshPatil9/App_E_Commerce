package com.ecommerce.dao;

public interface CartService {
    void addToCart(int productId, int qty);
    void viewCart();
    double purchase();
}
