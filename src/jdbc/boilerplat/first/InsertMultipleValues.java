package jdbc.boilerplat.first;

import java.sql.*;
import java.util.Scanner;

public class InsertMultipleValues {

	private static final String url="jdbc:mysql://localhost:3306/mydb";
	private static final String userName="root";
	private static final String password="shaquib@0007";
	
	public static void main(String[] args) {
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("My SQL found!");
		}
		catch(ClassNotFoundException e) {
			System.out.println("Error catched : "+e.getMessage());
		}
		
		
		try {
			Connection connection=DriverManager.getConnection(url, userName, password);
			Statement statement=connection.createStatement();
			Scanner scan = new Scanner(System.in);
			
			while(true) {
				String name;
				System.out.print("Enter your name : ");
				name=scan.next();
				
				int age;
				System.out.print("Enter your age : ");
				age=scan.nextInt();
				
				double marks;
				System.out.print("Enter your marks : ");
				marks=scan.nextDouble();
				
				String query=String.format("INSERT INTO STUDENTS(name, age, marks) values('%s', %d, %f)",name, age, marks);
				statement.addBatch(query);
				
				System.out.print("To DisContinue entering the data choose ('N') else anyString value : ");
				String choice=scan.next();
				if(choice.equalsIgnoreCase("N")) {
					System.out.println("Operation performed, Data inserted sucessfully");
					break;
				}
				
			}
			
			int[] arrUser=statement.executeBatch();
			
			for(int i=0; i<arrUser.length; i++) {
				if(arrUser[i]==Statement.EXECUTE_FAILED) {
					System.out.println("Data not inserted sucessfully in "+ i+ "th row");
				}
			}
			
			connection.close();
			statement.close();
			scan.close();
		}
		catch(SQLException s) {
			System.out.println("Exception found : "+s.getMessage());
		}
		
		
	}

}
