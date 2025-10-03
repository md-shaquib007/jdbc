package jdbc.boilerplat.first;

import java.sql.*;
import java.util.Scanner;

public class InsertMultipleValuesPrepareStatement {
	private static final String url="jdbc:mysql://localhost:3306/mydb";
	private static final String userName="root";
	private static final String password="shaquib@0007";
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySql found !");
		}
		catch(ClassNotFoundException c) {
			System.out.println("Exception occured : "+c.getMessage());
		}
		
		try {
			Connection connection=DriverManager.getConnection(url, userName, password);
			String query=String.format("INSERT INTO students(name, age, marks) VALUES(?, ?, ?)");
			PreparedStatement prepareStatement=connection.prepareStatement(query);
			Scanner scan=new Scanner(System.in);
			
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
				
				prepareStatement.setString(1, name);
				prepareStatement.setInt(2, age);
				prepareStatement.setDouble(3, marks);
				
				prepareStatement.addBatch();
				
				String choice;
				System.out.print("To discontinue entering data ('N') else anyString value : ");
				choice=scan.next();
				if(choice.equalsIgnoreCase("N")) {
					System.out.println("Operation performed sucessfully");
					break;
				}
				
			}
			
			int[] arrUser=prepareStatement.executeBatch();
			
			for(int i=0; i<arrUser.length; i++) {
				if(arrUser[i] == Statement.EXECUTE_FAILED) {
					System.out.println("Data not inserted in "+ i+"th position");
				}
			}
			
			connection.close();
			prepareStatement.close();
			scan.close();
			
		}
		catch(SQLException s) {
			System.out.println("Exception occured : "+s.getMessage());
		}
		finally {
			System.out.println("Task Completed");
		}
		
		
	}

}
