package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;
import com.util.MyDatabase;

public class ProductDao {

	
	// Insertion 
	public int insertProduct(Product p)
	{
		int check = 0;
		String sql = "insert into products ( product_id, product_name, category,price,quantity) values(?,?,?,?,?) ";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql);){
			pst.setInt(1, p.getProductId());
			pst.setString(2, p.getProductName());
			pst.setString(3, p.getCategory());
			pst.setDouble(4, p.getPrice());
			pst.setInt(5, p.getQuantity());
			check = pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return check;
	}
	
	//Deletion
	public int deleteProductById(int product_id)
	{
		int check = 0;
		String sql = "delete from products where product_id=?";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql);)
		{
			pst.setInt(1, product_id);
			check = pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return check;
	}
	
	// Update Product
	
	public int updateProduct(Product p)
	{
		int check = 0;
		String sql ="update products set product_name=?, category=?, price=?, quantity=? where product_id=?";
		try(Connection con =MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql)){
				pst.setString(1, p.getProductName());
				pst.setString(2, p.getCategory());
				pst.setDouble(3, p.getPrice());
				pst.setInt(4, p.getQuantity());
				pst.setInt(5, p.getProductId());
				check = pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return check;
	}
	
	// Search product
	
	public Product searchProductId(int product_id)
	{
		Product p = null;
		String sql = "select product_id,product_name,category,price,quantity from products where product_id=?";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql)){
			pst.setInt(1, product_id);
			ResultSet rs = pst.executeQuery();
			List<Product> list = MyDatabase.productRowMapper(rs);
			if(!list.isEmpty())
			{
				 p = list.get(0);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return p;
	}
	
	public Product searchProductName(String product_name)
	{
		Product p = null;
		String sql = "select product_id,product_name,category,price,quantity from products where product_name=?";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql)){
			pst.setString(1, product_name);
			ResultSet rs = pst.executeQuery();
			List<Product> list = MyDatabase.productRowMapper(rs);
			if(!list.isEmpty())
			{
				 p = list.get(0);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return p;
	}
	
	// search by category
	
	public List<Product> searchByCategory(String category)
	{
		List<Product> list = new ArrayList();
		String sql = "select product_id,product_name,category,price,quantity from products where category=?";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql);)	{
				pst.setString(1, category);
				ResultSet rs = pst.executeQuery();
				list.addAll(MyDatabase.productRowMapper(rs));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	//Search all Products
	public List<Product> searchAllProducts()
	{
		List<Product> list = new ArrayList();
		String sql = "select product_id,product_name,category,price,quantity from products";
		try(Connection con = MyDatabase.createConnection();
				PreparedStatement pst = con.prepareStatement(sql);
				ResultSet rs = pst.executeQuery())	{
				list.addAll(MyDatabase.productRowMapper(rs));		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	
}
