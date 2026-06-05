package com.hms.admin.servlet;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: DBConnection.java
 * Package: com.hms.admin.servlet
 */


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static Connection conn;
	
	public static Connection getConn() {
		
		try {
			
			//step:1 for connection - load the driver class 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step:2- create a connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","wasim");
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		
		return conn;
	}
}
