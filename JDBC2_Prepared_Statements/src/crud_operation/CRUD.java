package crud_operation;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
			String sql = "create table if not exists employeee(s_no int auto_increment primary key,"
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
		PreparedStatement preparedStatement = null;
		
		
		try {
			String sql = "insert into employeee(username,password,full_name,address,salary) values(?,?,?,?,?)";
			
			connection = ConnectionFactory.getConnection();
			preparedStatement = connection.prepareStatement(sql);
			
			
			int count = 1;
			while(count<=5) {
				preparedStatement.setString(1, employee_DTO.getUsername());
				preparedStatement.setString(2, employee_DTO.getPassword());
				preparedStatement.setString(3, employee_DTO.getFullname());
				preparedStatement.setString(4, employee_DTO.getAddress());
				preparedStatement.setInt(5, employee_DTO.getSalary());
				
				preparedStatement.executeUpdate();
				
				System.out.println("DATA INSERTED");
				count++;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(preparedStatement);
			ConnectionFactory.close(connection);
		}
	}
	
	public void read(String username, String password) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			
			String sql = "select * from employeee where username = ? and password = ? ";
			
			connection = ConnectionFactory.getConnection();
			preparedStatement = connection.prepareStatement(sql);
			
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			
			ResultSet resultset = preparedStatement.executeQuery();
			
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
			ConnectionFactory.close(preparedStatement);
			ConnectionFactory.close(connection);
		}
	}
	
	
	public void update(String username,int salary) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			
			String sql = "update employeee set salary = "+salary+" where username = '"+username+"'";
			
			connection = ConnectionFactory.getConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.executeUpdate();
			
			preparedStatement.setInt(1, salary);
			preparedStatement.setString(2, username);
			
			System.out.println("Data Updated");			
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(preparedStatement);
			ConnectionFactory.close(connection);
		}
	}
	
	public void delete(String username) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			
			String sql = "delete from employeee where username = ?";
			
			connection = ConnectionFactory.getConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, username);
			
			int executeUpdate = preparedStatement.executeUpdate();
			
			if(executeUpdate > 0) {
				System.out.println("Data Deleted");	
			}else {
				System.out.println("User Not Found");
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(preparedStatement);
			ConnectionFactory.close(connection);
		}
	}
	
}
