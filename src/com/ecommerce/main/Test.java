package com.ecommerce.main;

import java.util.Scanner;

import com.ecommerce.dao.CartService;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.dao.UserDao;
import com.ecommerce.dao.impl.CartServiceImpl;
import com.ecommerce.dao.impl.ProductDaoImpl;
import com.ecommerce.dao.impl.UserDaoImpl;
import com.ecommerce.model.User;

public class Test {
	
	public static void UserInterface() {
		
	Scanner sc = new Scanner(System.in);
	UserDao userDAO = new UserDaoImpl();
	CartService cartService = new CartServiceImpl();
	ProductDao productDAO = new ProductDaoImpl();

	while(true)
	{
		System.out.println("\n1.Register 2.Login 3.View Products 4.Buy 5.Cart 6.Purchase 7.Exit");
		int choice = sc.nextInt();

		switch (choice) {

		case 1:
			User u = new User();
			System.out.print("First name>> ");
			u.firstName = sc.next();
			System.out.print("Last name>> ");
			u.lastName = sc.next();
			System.out.print("Username>> ");
			u.username = sc.next();
			System.out.print("Password>> ");
			u.password = sc.next();
			System.out.print("City>> ");
			u.city = sc.next();
			System.out.print("Email>> ");
			u.email = sc.next();
			System.out.print("Mobile>> ");
			u.mobile = sc.next();
			u.role = "USER";

			System.out.println(userDAO.register(u) ? "Registered Successfully" : "Registration Failed");
			break;

		case 2:
			System.out.print("Username>> ");
			String un = sc.next();
			System.out.print("Password>> ");
			String pw = sc.next();

			User user = userDAO.login(un, pw);
			System.out.println(user != null ? "Login Success (" + user.role + ")" : "Invalid Credentials");
			break;

		case 3:
			productDAO.getAllProducts().forEach(p -> {
				System.out
						.println(p.getProductId() + " " + p.getName() + " " + p.getPrice() + " Qty:" + p.getQuantity());
			});
			break;

		case 4:
			System.out.print("Product Id>> ");
			cartService.addToCart(sc.nextInt(), sc.nextInt());
			break;

		case 5:
			cartService.viewCart();
			break;

		case 6:
			System.out.println("Total Bill Amount>> " + cartService.purchase());
			break;

		case 7:
			System.out.println("Thats For Visit Our App...");
			System.exit(0);
			
		} 
	}

}}