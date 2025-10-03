package rollBack.commit;

import java.sql.*;
import java.util.Scanner;

public class DebitCreditAmount {
	private static final String url="jdbc:mysql://localhost:3306/transection";
	private static final String userName="root";
	private static final String password="shaquib@0007";
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySql found");
		}
		catch(ClassNotFoundException c) {
			System.out.println("Exception occured : "+c.getMessage());
		}
		
		
		try {
			Scanner scan=new Scanner(System.in);
			
			Connection connection = DriverManager.getConnection(url, userName, password);
			connection.setAutoCommit(false);
			
			
			System.out.print("What you want to do credit(1) or debit(2) : ");
			int n=scan.nextInt();
			
			if(n==1) {
				//credit
				String creditQuery=String.format("UPDATE accounts SET balance=balance+? WHERE accountNo=?");	
				PreparedStatement creditPrepareStatement=connection.prepareStatement(creditQuery);
				
				double balance;
				System.out.print("Enter your balance : ");
				balance=scan.nextDouble();
				
				int accountNo;
				System.out.print("Enter your acountNo : ");
				accountNo=scan.nextInt();
				
				creditPrepareStatement.setDouble(1, balance);
				creditPrepareStatement.setInt(2, accountNo);
				
				int rowAffected=creditPrepareStatement.executeUpdate();
				if(rowAffected>0) {
					connection.commit();
					System.out.println("Credit processed");
				}
				else {
					connection.rollback();
					System.out.println("Credit process interrupted");
				}
				
				creditPrepareStatement.close();
				
			}
			else if(n==2) {
				//debit
				String debitQuery=String.format("UPDATE accounts SET balance=balance-? WHERE accountNo=?");
				PreparedStatement debitPrepareStatement=connection.prepareStatement(debitQuery);
				
				double balance;
				System.out.print("Enter your balance : ");
				balance=scan.nextDouble();
				
				int accountNo;
				System.out.print("Enter your acountNo : ");
				accountNo=scan.nextInt();
				
				
				if(isSufficient(connection, balance, accountNo)) {
					
					debitPrepareStatement.setDouble(1, balance);
					debitPrepareStatement.setInt(2, accountNo);
					
					debitPrepareStatement.executeUpdate();
					
					connection.commit();
					System.out.println("debit processed");
					
					debitPrepareStatement.close();
				}
				else {
					connection.rollback();
					System.out.println("Insufficient balance");
				}
			}
			else {
				System.out.println("Invalid option you selected");
			}	
			
			connection.close();
			scan.close();
			
		}
		catch(SQLException s) {
			System.out.println("Exception occured : "+s.getMessage());
		}
		finally {
			System.out.println("Thanks, Visit again!!");
		}

	}
	
	static boolean isSufficient(Connection connection, double balance, int accountNo) {
		try {
			String query="SELECT balance FROM accounts WHERE accountNo=?";
			PreparedStatement prepareStatement=connection.prepareStatement(query);
			prepareStatement.setInt(1, accountNo);
			ResultSet resultSet=prepareStatement.executeQuery();
			
			if(resultSet.next()) {
				double currentAmount=resultSet.getDouble("balance");
				if(currentAmount>=balance) {
					return true;
				}
			}
			
		}
		catch(SQLException e) {
			System.out.println("Exception occured : "+e.getMessage());
		}
		return false;
		
	}

}

