package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
        Class.forName("com.mysql.cj.jdbc.Driver");
//        System.out.println("class loaded..");
       Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC","root","harsh18");
       Statement s=c.createStatement();
       int check=s.executeUpdate("insert into Student (id ,name,city)values(25,'diya','pune');" );
       if (check>0) {
    	   System.out.println("data is inserted..");
       }
       else {
    	   System.out.println("data is not inserted..");
       }
       c.close();
	}

}
