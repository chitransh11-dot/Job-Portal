package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_Connect {
private static Connection conn;
public  static Connection getConn() {
	if(conn==null) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/job_portal_1","root","pass123");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	return conn;
}
}
