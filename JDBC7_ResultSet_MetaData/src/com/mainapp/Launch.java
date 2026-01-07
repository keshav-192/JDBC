package com.mainapp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class Launch {
	
	
	public static void main(String args[]) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306/crud_java";
			String username = "root";
			String password = "";
			
			// Factory Design
			Connection con = DriverManager.getConnection(url,username,password);
			
			String sql = "select * from employee";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet resultSet = ps.executeQuery();
			
			ResultSetMetaData metaData = resultSet.getMetaData();
					
			int columnCount = metaData.getColumnCount();
			System.out.println(columnCount);
			
			for(int i = 1;i<=columnCount;i++) {
				String columnName = metaData.getColumnName(i);
				System.out.println(columnName);
			}
			
			for(int i = 1;i<=columnCount;i++) {
				String columnName = metaData.getColumnClassName(i);
				System.out.println(columnName);
			}
			
			for(int i = 1;i<=columnCount;i++) {
				int size = metaData.getColumnDisplaySize(i);
				System.out.println(size);
			}
			
			String dbName = metaData.getCatalogName(1);
			System.out.println(dbName);
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
}
