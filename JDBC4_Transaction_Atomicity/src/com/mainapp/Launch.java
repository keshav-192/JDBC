package com.mainapp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Launch {
	
	
	public static void main(String args[]) {
		Connection con = null;		
		Scanner sc = new Scanner(System.in);
		
		try {
			
			
			String url = "jdbc:mysql://localhost:3306/crud_java";
			String username = "root";
			String password = "";
			
			// Factory Design
			con = DriverManager.getConnection(url,username,password);
			con.setAutoCommit(false);
			
			String sql = "update employeee set salary = ? where username = 'Keshav_192'";
			PreparedStatement preparedStatement = con.prepareStatement(sql);
			
			System.out.println("Enter New Salary");
			preparedStatement.setInt(1, sc.nextInt());
			int executeUpdate1 = preparedStatement.executeUpdate();
			System.out.println(executeUpdate1);
			
			System.out.println("Enter New Salary");
			preparedStatement.setInt(1, sc.nextInt());
			int executeUpdate2 = preparedStatement.executeUpdate();
			System.out.println(executeUpdate2);
			
			System.out.println("Enter New Salary");
			preparedStatement.setInt(1, sc.nextInt());
			int executeUpdate3 = preparedStatement.executeUpdate();
			System.out.println(executeUpdate3);
			
			con.commit();
					
		} catch (Exception e) {
			try {
				con.rollback();
			}catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		
	}
}
