package crud_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnectionFactory {
	
	private static final String url = "jdbc:mysql://localhost:3306/crud_java";
	private static final String username = "root";
	private static final String password = "";
	
	public static Connection getConnection() {
		
		Connection connection = null;
		
		try {
			connection = DriverManager.getConnection(url,username,password);
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		return connection;
	}
	
	public static void close(Connection connection) {
		try {
			if(connection!=null) {
				connection.close();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void close(Statement statement) {
		try {
			if(statement!=null) {
				statement.close();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
}
