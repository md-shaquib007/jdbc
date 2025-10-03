package jdbc.boilerplat.first;

import java.sql.*;

public class SelectDatabyPreparedStatement {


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
			String query=String.format("SELECT name from students WHERE id=? ");
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1, 3);
			ResultSet resultSet=ps.executeQuery();
			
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
