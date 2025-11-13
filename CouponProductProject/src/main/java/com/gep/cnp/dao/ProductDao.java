package com.gep.cnp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.gep.cnp.model.Coupon;
import com.gep.cnp.util.ConnectionUtil;

public class ProductDao {
	
	public void save(Coupon Coupon) {
		Connection connection = ConnectionUtil.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement("insert into coupon (code,discount,exp_date) values(?.?.?)");
			statement.setString(1, product.getCode());
			statement.setString(2, product.getDiscription());
			statement.setBigDecimal(3, product.getPrice());
			statement.executeUpdate();
		} catch (SQlException e) {
			e.printStackTrace();
		}
	}
}