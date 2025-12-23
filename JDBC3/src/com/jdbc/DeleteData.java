package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteData {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		String sql="delete from Student where id=?";
		PreparedStatement ps=c.prepareStatement(sql);
		ps.setInt(1,25);
		int check=ps.executeUpdate();
		if(check >0) {
			System.out.println("data is deleted...");
		}
		else {
			System.out.println("data is not deleted...");
		}
		c.close();

	}

}
