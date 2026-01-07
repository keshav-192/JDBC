package crud_operation;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import dto.Employee_DTO;

public class CRUD {
	
	public CRUD() {
		createTable();
	}
	
	public void createTable() {
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			connection = ConnectionFactory.getConnection();
			String sql = "create table if not exists employee(s_no int auto_increment primary key,"
					+ "username varchar(30) not null unique,"
					+ "password varchar(30),"
					+ "full_name varchar(50),"
					+ "address varchar(200),"
					+ "salary int);";
			statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("Table Created");
		}
		catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				statement.close();
				connection.close();
			}catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	public void insert(Employee_DTO employee_DTO) {
		
		Connection connection = null;
		Statement statement = null;
		
		
		try {
			String sql = "insert into employee(username,password,full_name,address,salary)"
					+ "values ('"+employee_DTO.getUsername()+"','"+employee_DTO.getPassword()+"','"+employee_DTO.getFullname()+"','"+employee_DTO.getAddress()+"',"+employee_DTO.getSalary()+")";
			
			connection = ConnectionFactory.getConnection();
			statement = connection.createStatement();
			statement.executeUpdate(sql);
			System.out.println("DATA INSERTED");
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
	}
	
	public void read(String username, String password) {
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			
			String sql = "select * from employee where username = '"+username+"' and password = '"+password+"'";
			
			connection = ConnectionFactory.getConnection();
			statement = connection.createStatement();
			ResultSet resultset = statement.executeQuery(sql);
			
			if(resultset.next()) { 
				int sn = resultset.getInt("s_no");
				String getUsername = resultset.getString("username");
				String getPassword = resultset.getString("password");
				String getFullname = resultset.getString("full_name");
				String getAddress = resultset.getString("address");
				int getSalary = resultset.getInt("salary");
				
				System.out.println("Serial No. :" + sn);
				System.out.println("Username :" + getUsername);
				System.out.println("Password :" + getPassword);
				System.out.println("Full Name :" + getFullname);
				System.out.println("Address :" + getAddress);
				System.out.println("Salary :" + getSalary);
			}
			else {
				System.out.println("User not found");
			}
			
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
	}
	
	
	public void update(String username,int salary) {
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			
			String sql = "update employee set salary = "+salary+" where username = '"+username+"'";
			
			connection = ConnectionFactory.getConnection();
			statement = connection.createStatement();
			statement.executeUpdate(sql);
			
			System.out.println("Data Updated");			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
	}
	
	public void delete(String username) {
		Connection connection = null;
		Statement statement = null;
		
		try {
			
			String sql = "delete from employee where username = '"+username+"'";
			
			connection = ConnectionFactory.getConnection();
			statement = connection.createStatement();
			int executeUpdate = statement.executeUpdate(sql);
			
			if(executeUpdate > 0) {
				System.out.println("Data Deleted");	
			}else {
				System.out.println("User Not Found");
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(statement);
			ConnectionFactory.close(connection);
		}
	}
	
}
