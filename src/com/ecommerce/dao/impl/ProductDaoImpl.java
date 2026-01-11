package com.ecommerce.dao.impl;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.dao.ProductDao;
import com.ecommerce.model.Product;

public class ProductDaoImpl implements ProductDao {
	private static List<Product> products = new ArrayList<>();

    static {
    	products.add(new Product(301, "Basmati Rice", "5 Kg Premium Basmati Rice", 650, 20));
    	products.add(new Product(302, "Wheat Flour", "10 Kg Whole Wheat Atta", 480, 25));
    	products.add(new Product(303, "Sugar", "5 Kg Refined Sugar", 230, 30));
    	products.add(new Product(304, "Cooking Oil", "5 Litre Sunflower Oil", 920, 15));
    	products.add(new Product(305, "Toor Dal", "2 Kg Premium Toor Dal", 360, 18));
    	products.add(new Product(306, "Tea Powder","1 Kg Assam Tea", 520, 22));
    	products.add(new Product(307, "Coffee Powder", "500 gm Filter Coffee", 450, 16));
    	products.add(new Product(308, "Salt", "2 Kg Iodized Salt", 60, 40));
    	products.add(new Product(309, "Milk Powder","1 Kg Dairy Milk Powder", 390, 12));
    	products.add(new Product(310, "Spices Combo", "Masala Pack (5 Items)", 280, 14));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(int id) {
        for (Product p : products) {
            if (p.getProductId() == id)
                return p;
        }
        return null;
    }

    public void updateQuantity(int id, int qty) {
        Product p = getProductById(id);
        if (p != null)
            p.setQuantity(p.getQuantity() - qty);
    }

}
