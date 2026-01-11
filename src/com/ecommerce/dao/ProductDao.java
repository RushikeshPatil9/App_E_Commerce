package com.ecommerce.dao;

import java.util.List;

import com.ecommerce.model.Product;

public interface ProductDao {

	List<Product> getAllProducts();

	public Product getProductById(int productId);

	public void updateQuantity(int productId, int quantity);

}
