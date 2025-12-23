package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDao {
	public void insertData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		PreparedStatement ps=c.prepareStatement("insert into Student (id ,name,city)values(?,?,?);");
		ps.setInt(1,24);
		ps.setString(2,"sahil");
		ps.setString(3,"bhopal");
		
		int check=ps.executeUpdate();
		if(check >0) {
			System.out.println("Data is inserted...");
		}
		else {
			System.out.println("Data is not  inserted...");
		}
		c.close();
	}
	public void getAllRecord() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		PreparedStatement s=c.prepareStatement("select * from Student");
		ResultSet rs=s.executeQuery();
		
		while(rs.next()) {
			System.out.println("Student ID:"+rs.getInt(1)+"Student Name:"+rs.getString(2)+"Student City:"+rs.getString(3));
			
		}
		c.close();
	}
	
	public void deleteData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		PreparedStatement ps=c.prepareStatement("delete from Student where id=?;");
		ps.setInt(1,23);
		
		int check=ps.executeUpdate();
		if(check >0) {
			System.out.println("Data is deleted...");
		}
		else {
			System.out.println("Data is not deleted...");
		}
		c.close();
		
	}
	public void updateData() throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
	String sql="update Student set name=?, city=? where id=?";
	PreparedStatement ps=c.prepareStatement(sql);
	ps.setString(1, "neha");
	ps.setString(2, "pune");
	ps.setInt(3,23);
	int check=ps.executeUpdate();
	if (check > 0) {
		System.out.println("data is updated...");
	}
	else {
		System.out.println("data is not updated...");
	}
	c.close();

}
	public void getSingleRecord() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
		PreparedStatement ps=c.prepareStatement("select * from Student where id=?");
		
		ps.setInt(1,23);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("Student ID:"+rs.getInt(1)+ "Student Name:"+rs.getString(2)+"Student City:"+rs.getString(3));
			
		}
		else {
			System.out.println("Record not found...");
		}
		c.close();
	}


}
