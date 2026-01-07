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
			System.out.println(con);
			
			String sql = "insert into employeee(username,password,full_name,address,salary) values(?,?,?,?,?)";
			PreparedStatement preparedStatement = con.prepareStatement(sql);
			
			while(true) {
				System.out.println("Enter username: ");
				String user = sc.next();
				
				System.out.println("Enter password: ");
				String pass = sc.next();
				
				sc.nextLine();
				
				
				System.out.println("Enter Full Name: ");
				String fullname = sc.nextLine();
				
				
				System.out.println("Enter Address: ");
				String address = sc.nextLine();
				
				
				System.out.println("Enter Salary: ");
				int salary = sc.nextInt();
						
				preparedStatement.setString(1,user);
				preparedStatement.setString(2,pass);
				preparedStatement.setString(3,fullname);
				preparedStatement.setString(4,address);
				preparedStatement.setInt(5,salary);
			
				preparedStatement.addBatch();
				
				System.out.println("Do you want to insert more : (Y)");
				String choice = sc.next().trim().toUpperCase();
				if(!choice.equals("Y")) {
					int[] i = preparedStatement.executeBatch();
					System.out.println(i.length);
					con.commit();
					break;
				}
				
			}
			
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
