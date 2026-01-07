package logic;
import java.util.*;

import crud_operation.CRUD;
import dto.Employee_DTO;
public class Logic {
	
	private final int INSERT_DATA = 1;
	private final int READ_DATA = 2;
	private final int UPDATE_DATA = 3;
	private final int DELETE_DATA = 4;
	private final int EXIT = 5;
	private static final int MAX_ATTEMPTS=3;
	
	private String username;
	private String password;
	private String fullname;
	private String address;
	private int salary;
	
	private CRUD crud;
	public Logic() {
		crud = new CRUD();
	}
	
	public void doStart() {
		
		Scanner sc = new Scanner(System.in);
		int attempt = 0;
		
		
		
		while(true) {
			System.out.println("=====MENU=====");
			System.out.println("1. Insert Data");
			System.out.println("2. Read Data");
			System.out.println("3. Update Data");
			System.out.println("4. Delete Data");
			System.out.println("5. Exit");
			
			System.out.println("Enter you choice: ");
			int choice = 0;
			
			try {
				choice = sc.nextInt();
			}catch(Exception e) {
				System.out.println("Invalid Input! Please take a number from 1 to 5. ");
				
				attempt++;
				if(attempt >= MAX_ATTEMPTS) {
					System.out.println("Maximum Limit Reached");
					sc.close();
					return;
				}
				continue;
			}
			
			if(choice<1 || choice>5) {
				System.out.println("Invalid Input! Please take a value from 1 to 5. \n");
			}
			
			switch(choice) {
				case INSERT_DATA:
					System.out.println("INSERT DATA");
					
					System.out.println("Enter username: ");
					username = sc.next();
					
					System.out.println("Enter password: ");
					password = sc.next();
					
					sc.nextLine();
					
					
					System.out.println("Enter Full Name: ");
					fullname = sc.nextLine();
					
					
					System.out.println("Enter Address: ");
					address = sc.nextLine();
					
					
					System.out.println("Enter Salary: ");
					salary = sc.nextInt();
					
					
					
					// Data Binding for insert
					
					Employee_DTO employee_DTO = new Employee_DTO(username, password, fullname, address, salary);
					crud.insert(employee_DTO);
					
					break;
			
				case READ_DATA:
					System.out.println("READ DATA");
					
					System.out.println("Enter Username : ");
					username = sc.next();
					
					System.out.println("Enter Password : ");
					password = sc.next();
					
					crud.read(username, password);
					
					
					break;
				
				case UPDATE_DATA:
					System.out.println("UPDATE DATA");
					
					System.out.println("Enter Username : ");
					username = sc.next();
					
					System.out.println("Enter Salary: ");
					salary = sc.nextInt();
					
					crud.update(username, salary);
					
					break;
				
				case DELETE_DATA:
					System.out.println("DELETE DATA");
					
					System.out.println("Enter Username : ");
					username = sc.next();
					
					crud.delete(username);
					break;
					
				case EXIT:
					System.out.println("EXIT");
					sc.close();
					return;
			}
			
		}
		
	}
}
