package jdbc.boilerplat.first;

import java.sql.*;

public class CheckDriver {
	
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
			
		}
		catch(SQLException s) {
			System.out.println("Exception found : "+s.getMessage());
		}
		
		
	}
}

