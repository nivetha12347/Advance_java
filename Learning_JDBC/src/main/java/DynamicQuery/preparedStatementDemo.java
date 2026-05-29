package DynamicQuery;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class preparedStatementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      try {
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
		Connection connection=DriverManager.getConnection(url);
		String sql="insert into student values(?,?,?,?,?,?)";
		PreparedStatement ps=connection.prepareStatement(sql);
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Id:");
		int id=sc.nextInt();
		ps.setInt(1, id);
		System.out.println("Enter Name:");
		ps.setString(2, sc.next());
		System.out.println("Enter Weight:");
		ps.setDouble(3, sc.nextDouble());
		System.out.println("Enter Mstatus:");
		ps.setBoolean(4, sc.nextBoolean());
		System.out.println("Enter DOB:");
		String date=sc.next();
		ps.setDate(5, Date.valueOf(date));
		System.out.println("Enter your mobile number:");
		ps.setLong(6, sc.nextLong());
		ps.execute();
		System.out.println("Data Saved Successfully");
		connection.close();
	  } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  } catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
