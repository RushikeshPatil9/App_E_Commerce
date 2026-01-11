package com.ecommerce.dao.impl;

import com.ecommerce.dao.CartService;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;


import java.util.ArrayList;
import java.util.List;

public class CartServiceImpl implements CartService {

    private List<CartItem> cart = new ArrayList<>();
    private ProductDao productDao = new ProductDaoImpl();

    public void addToCart(int productId, int qty) {
        Product p = productDao.getProductById(productId);

        if (p == null) {
            System.out.println("Product not found");
            return;
        }

        if (qty > p.getQuantity()) {
            System.out.println("Insufficient quantity");
            return;
        }

        cart.add(new CartItem(p, qty));
        System.out.println("Product added to cart");
    }

    public void viewCart() {
        for (CartItem c : cart) {
            System.out.println(c.getProduct().getName() +
                    " | Qty: " + c.getQuantity() +
                    " | Amount: " + c.getTotalAmount());
        }
    }

    public double purchase() {
        double total = 0;
        for (CartItem c : cart) {
            total += c.getTotalAmount();
            productDao.updateQuantity(
                    c.getProduct().getProductId(),
                    c.getQuantity());
        }
        return total;
    }
}
