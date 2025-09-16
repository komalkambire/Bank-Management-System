package anudeep;
import java.sql.*;
import java.util.*;
public class bankApplication {
	private static final String url="jdbc:mysql://localhost:3306/bankdb";
	private static final String Username="root";
	private static final String Password="root";
	

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);


	try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con = DriverManager.getConnection(url,Username,Password); 
	Statement stmt = con.createStatement();

	while (true) {
	System.out.println("\n====== BANK MANAGEMENT SYSTEM ======");
	System.out.println("1. Create Account"); 
	System.out.println("2. View Accounts"); 
	System.out.println("3. Deposit Money"); 
	System.out.println("4. Withdraw Money");
	System.out.println("5. Delete Account");
	 
	
	System.out.println("6. Exit");
	System.out.print("Enter choice: "); 
	int choice = sc.nextInt();

	switch (choice) {
	case 1:
	System.out.print("Enter Account No: ");
	int acc = sc.nextInt(); sc.nextLine();
	System.out.print("Enter Name: "); String name = sc.nextLine();
	System.out.print("Enter Balance: ");
	double bal = sc.nextDouble();


	stmt.executeUpdate("INSERT INTO Accounts VALUES(" + acc + ",'" + name + "',"
	+ bal + ")");
	System.out.println("Account Created Successfully!");
	break;


	case 2:
	ResultSet rs = stmt.executeQuery("SELECT * FROM Accounts"); 
	System.out.println("\n--- Account Details ---");
	while (rs.next()) {
	System.out.println("Acc No: " + rs.getInt(1) + " | Name: " + rs.getString(2) +
	" | Balance: " + rs.getDouble(3));
	}
	break;
	 
	case 3:
	System.out.print("Enter Account No: ");
	int accDeposit = sc.nextInt();
	System.out.print("Enter Amount to Deposit: ");
	double amtDeposit = sc.nextDouble();


	stmt.executeUpdate("UPDATE Accounts SET balance = balance + " + amtDeposit + " WHERE accNo=" + accDeposit);
	System.out.println("Money Deposited Susscessfully!");
	break;


	case 4:
	System.out.print("Enter Account No: ");
	int accWithdraw = sc.nextInt();
	System.out.print("Enter Amount to Withdraw: ");
	double amtWithdraw = sc.nextDouble();


	stmt.executeUpdate("UPDATE Accounts SET balance = balance - " + amtWithdraw + " WHERE accNo=" + accWithdraw);
	System.out.println("Money Withdrawal!");
	break;


	case 5:
	System.out.print("Enter Account No to Delete: ");
	int accDelete = sc.nextInt();


	stmt.executeUpdate("DELETE FROM Accounts WHERE accNo=" + accDelete); System.out.println("Account Deleted Susscessfully!");
	break;
	 
	case 6:
	System.out.println("Thank you	Exiting!");
	con.close();
	sc.close(); System.exit(0); break;

	default:
	System.out.println("Invalid Choice, Try Again!");
	}
	}
	} catch (Exception e) { e.printStackTrace();
	}
	}


}
