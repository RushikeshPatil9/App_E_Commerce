package com.ecommerce.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.DBConnection;
import com.ecommerce.dao.UserDao;
import com.ecommerce.exception.DBException;
import com.ecommerce.model.User;

public class UserDaoImpl implements UserDao {

	private static final String register_sql = "INSERT INTO users VALUES (NULL,?,?,?,?,?,?,?,?)";

	@Override
	public boolean register(User user) {
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(register_sql)) {

			ps.setString(1, user.firstName);
			ps.setString(2, user.lastName);
			ps.setString(3, user.username);
			ps.setString(4, user.password);
			ps.setString(5, user.city);
			ps.setString(6, user.email);
			ps.setString(7, user.mobile);
			ps.setString(8, user.role);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			throw new DBException("Error to Register User" + e.getMessage());
		}
	}

	private static final String login_user = "SELECT * FROM users WHERE username=? AND password=?";

	@Override
	public User login(String username, String password) {
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(login_user)) {
			ps.setString(1, username);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				User user = new User();
				user.userId = rs.getInt("user_id");
				user.username = rs.getString("username");
				user.role = rs.getString("role");
				return user;
			}

		} catch (Exception e) {

			throw new DBException("Error for login User" + e.getMessage());
		}
		return null;

	}

	private static final String getall_users = "SELECT * FROM users WHERE role='USER'";

	@Override
	public List<User> getAllUsers() {
		List<User> list = new ArrayList<>();
		try (Connection con = com.ecommerce.DBConnection.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(getall_users)) {

			while (rs.next()) {
				User u = new User();
				u.firstName = rs.getString("first_name");
				u.lastName = rs.getString("last_name");
				u.username = rs.getString("username");
				list.add(u);
			}
		} catch (Exception e) {
			throw new DBException("Error for Getting User List" + e.getMessage());
		}
		return list;

	}
}
