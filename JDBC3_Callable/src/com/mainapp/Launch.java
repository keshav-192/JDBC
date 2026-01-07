package com.mainapp;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class Launch {
	
	
	public static void main(String args[]) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/crud_java";
			String username = "root";
			String password = "";
			
			// Factory Design
			Connection con = DriverManager.getConnection(url,username,password);
			
			CallableStatement callableStatement = con.prepareCall("{CALL abc(?,?)}");
			
			callableStatement.setString(1,"k%");
			callableStatement.setInt(2,1000);
			
			ResultSet rs = callableStatement.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString("full_name"));
				System.out.println(rs.getInt("salary"));
			}			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
}
