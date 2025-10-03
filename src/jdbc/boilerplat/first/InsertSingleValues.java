package jdbc.boilerplat.first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertSingleValues {

	private static final String url="jdbc:mysql://localhost:3306/mydb";
	private static final String userName="root";
	private static final String password="shaquib@0007";
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("My SQL found!");
		}
		catch(ClassNotFoundException e) {
			System.out.println("Error catched : "+e);
		}
		
		
		try {
			Connection connection=DriverManager.getConnection(url, userName, password);
			Statement statement=connection.createStatement();
			String query= String.format("INSERT INTO students(name, age, marks) VALUES('%s', %d, %f)", "Manas",20, 69.0);
			int rowsAffected=statement.executeUpdate(query);
			
			if(rowsAffected>0) {
				System.out.println("Data inserted sucessfully");
			}
			else {
				System.out.println("Data not inserted");
			}
			
		}
		catch(SQLException s) {
			System.out.println("Exception found : "+s.getMessage());
		}
		finally {
			System.out.println("Task Completed");
		}
		
	}
}
