package logic;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class Launch {
	
	public static void main(String[] args) {
				
		try {
			while(true) {
				
				//when config file is in the same folder
				//FileInputStream fis = new FileInputStream("config.properties");
				
				FileInputStream fis = new FileInputStream("C:/Users/kesha/OneDrive/Desktop/config/config.properties");
				Properties properties = new Properties();
				
				properties.load(fis);
				
				String url = (String) properties.get("mysql.url");
				String username = (String) properties.get("mysql.username");
				String password = (String) properties.get("mysql.password");
				
				System.out.println("url :" + url);
				System.out.println("username :" + username);
				System.out.println("password :" + password);
				
				Connection connection = DriverManager.getConnection(url,username,password);
				System.out.println(connection + " -> " + connection.getCatalog());
				Thread.sleep(2000);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
