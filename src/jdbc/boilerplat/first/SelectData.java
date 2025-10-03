package jdbc.boilerplat.first;

import java.sql.*;

public class SelectData {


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
			String query=String.format("SELECT name from students WHERE id=%d ", 6);
			ResultSet resultSet=statement.executeQuery(query);
			
			if(resultSet.next()) {
				System.out.println("The name is "+resultSet.getString("name"));
			}
			else {
				System.out.println("name not found!");
			}		
			
		}
		catch(SQLException s) {
			System.out.println("Exception found : "+s.getMessage());
		}
		
	}
}
