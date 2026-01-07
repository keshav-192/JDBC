package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Launch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Connection con = null;
		
		try {
			
			String url = "jdbc:mysql://localhost:3306/crud_java";
			String username = "root";
			String password = "";
			
			con = DriverManager.getConnection(url,username,password);
			System.out.println(con);
			
			PreparedStatement ps = con.prepareStatement("select * from employee", ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				int sn = rs.getInt("s_no");
				String fullname = rs.getString("full_name");
				
				if(fullname.equals("Keshav")) {
					rs.deleteRow();
				}else {
					System.out.println(sn);
					System.out.println(fullname);					
				}
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}

	}

}
