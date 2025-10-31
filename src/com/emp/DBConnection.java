package com.emp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/employee";
	private static final String USER = "root";
	private static final String PASSWORD = "root";
	
	public static Connection getConnection() {
		Connection conn = null;
		try {
		    conn = DriverManager.getConnection(URL, USER, PASSWORD);
		    System.out.println("Database connected succesfully!");
		}catch(SQLException e) {
			System.out.println("Database conection failed!");
			e.printStackTrace();
		}
		return conn;
	}
}
