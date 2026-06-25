package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;

public class MyDatabase {

	public static Connection createConnection()
	{
		Connection con = null;		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/handloom_inventory", "root", "root123");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	
	public static List<Product> productRowMapper(ResultSet rs) throws SQLException
	{
		List<Product> list = new ArrayList();
		while(rs.next())
		{
			Product p = new Product();
			p.setProductId(rs.getInt("product_id"));
			p.setProductName(rs.getString("product_name"));
			p.setCategory(rs.getString("category"));
			p.setPrice(rs.getDouble("price"));
			p.setQuantity(rs.getInt("quantity"));
			list.add(p);
		}
		rs.close();
		return list;
	}
}
