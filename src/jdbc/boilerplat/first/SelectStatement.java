package jdbc.boilerplat.first;

import java.sql.*;

public class SelectStatement {
	private static final String url="jdbc:mysql://localhost:3306/mydb";
	private static final String userName="root";
	private static final String password="shaquib@0007";

	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySql found!");
		}
		catch(ClassNotFoundException s) {
			System.out.println("Exception occured : "+s.getMessage());
		}
		
		try {
			Connection connection=DriverManager.getConnection(url, userName, password);
			Statement statement=connection.createStatement();
			String query=String.format("SELECT * FROM students");
			ResultSet resultSet=statement.executeQuery(query);
			
			while(resultSet.next()) {
				int id=resultSet.getInt("id");
				String name=resultSet.getString("name");
				int age=resultSet.getInt("age");
				double marks=resultSet.getDouble("marks");
				
				System.out.println("id : "+id);
				System.out.println("name : "+name);
				System.out.println("age : "+age);
				System.out.println("marks : "+marks);
			}
			
		}
		catch(SQLException s) {
			System.out.println("Exception occured : "+s.getMessage());
		}
		finally {
			System.out.println("Task Completed");
		}

	}

}
