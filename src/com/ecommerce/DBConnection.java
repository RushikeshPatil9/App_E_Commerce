package com.ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.ecommerce.exception.DBException;

public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/ecommerce_database";
	private static final String USER_NAME = "root";
	private static final String PASSWORD = "Rushi@2248";

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new DBException("Driver Not Found");
		}
	}

	private DBConnection() {};

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER_NAME, PASSWORD);
	}

}
