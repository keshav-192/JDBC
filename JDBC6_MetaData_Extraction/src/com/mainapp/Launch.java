package com.mainapp;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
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
			
			DatabaseMetaData metaData = con.getMetaData();
			
			String url1 = metaData.getURL();
			System.out.println(url1);
			
			String username1 = metaData.getUserName();
			System.out.println(username1);
			
			String databaseProductName = metaData.getDatabaseProductName();
			String databaseProductVersion = metaData.getDatabaseProductVersion();
			int databaseMajorVersion = metaData.getDatabaseMajorVersion();
			int databaseMinorVersion = metaData.getDatabaseMinorVersion();
			
			System.out.println(databaseProductName);
			System.out.println(databaseProductVersion);
			System.out.println(databaseMajorVersion);
			System.out.println(databaseMinorVersion);
			
			
			String driverName = metaData.getDriverName();
			String driverVersion = metaData.getDriverVersion();
			int driverMajorVersion = metaData.getDriverMajorVersion();
			int driverMinorVersion = metaData.getDriverMinorVersion();
			
			System.out.println(driverName);
			System.out.println(driverVersion);
			System.out.println(driverMajorVersion);
			System.out.println(driverMinorVersion);
			
			
			int maxUserNameLength = metaData.getMaxUserNameLength();
			System.out.println(maxUserNameLength);
			
			int maxColumnsInTable = metaData.getMaxColumnsInTable();
			System.out.println(maxColumnsInTable);
			
			int maxRowSize = metaData.getMaxRowSize();
			System.out.println(maxRowSize);
					
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
}
