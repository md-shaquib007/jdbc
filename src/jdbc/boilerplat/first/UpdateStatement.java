package jdbc.boilerplat.first;

import java.sql.*;

public class UpdateStatement {
	private static final String url="jdbc:mysql://localhost:3306/mydb";
	private static final String userName="root";
	private static final String password="shaquib@0007";


	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MYSQL Found!");
		}
		catch(ClassNotFoundException c) {
			System.out.println("Exception occured : "+c.getMessage());
		}
		
		
		try {
			Connection connection=DriverManager.getConnection(url, userName, password);
			Statement statement=connection.createStatement();
			String query=String.format("UPDATE students SET id=%d where name='%s'", 3, "Jasmine");
			int rowsAffected=statement.executeUpdate(query);
			
			if(rowsAffected>0) {
				System.out.println("Table updated sucessfully!");
			}
			else {
				System.out.println("Table not updated");
			}
			
		}
		catch(SQLException s) {
			System.out.println("Exception occured : "+s.getMessage());
		}
		
	}

}
