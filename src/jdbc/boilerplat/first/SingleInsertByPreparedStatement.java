package jdbc.boilerplat.first;

import java.sql.*;

public class SingleInsertByPreparedStatement {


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
			String query=String.format("INSERT INTO students(name, age, marks) VALUES(?,?,?)");
			PreparedStatement ps= connection.prepareStatement(query);
			
			ps.setString(1, "Pushpa");
			ps.setInt(2, 19);
			ps.setDouble(3, 50.50);
			
			int rowsAffected=ps.executeUpdate();
			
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
		
		
	}
}
