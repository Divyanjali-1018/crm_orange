package com.comcast.hrm.generic.databaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	Connection conn;
	public void getDbConnection(String url,String username,String password) throws SQLException {
		try {
		conn=DriverManager.getConnection(url, username, password);	
		}catch(Exception e) {System.out.print(e);}
	}
	
	public void getDbConnection() throws SQLException {
		try {
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/hrm_test", "root", "root");
		}catch(Exception e) {System.out.print(e);}
	}
	
	public ResultSet executeSelectQuery(String query) throws SQLException {
			
			Statement stat=conn.createStatement();
			ResultSet resultset = stat.executeQuery(query);
			return resultset;
	}
	public int executeNonSelectQuery(String query) throws SQLException {
		Statement stat=conn.createStatement();
		int resultset = stat.executeUpdate(query);
		return resultset;
	}

	public void closeDbConnection() throws SQLException {
		if (conn != null) {
			conn.close();
		}
	}
}
