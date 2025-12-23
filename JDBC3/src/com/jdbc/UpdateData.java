package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		String sql="update Student set name=?, city=? where id=?";
		PreparedStatement ps=c.prepareStatement(sql);
		ps.setString(1, "diya");
		ps.setString(2, "Mumbai");
		ps.setInt(3,25);
		int check=ps.executeUpdate();
		if (check >0) {
			System.out.println("data is updated...");
		}
		else {
			System.out.println("data is not updated...");
		}
		c.close();

	}

}
