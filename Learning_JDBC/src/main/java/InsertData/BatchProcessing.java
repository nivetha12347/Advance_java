package InsertData;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchProcessing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			String url= "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
			Connection connection=DriverManager.getConnection(url);
			System.out.println("Connection Established");
			String sql="Insert into student values(?,?,?,?,?,?)";
			PreparedStatement ps=connection.prepareStatement(sql);
			ps.setInt(1, 115);
			ps.setString(2, "Mehta");
			ps.setDouble(3, 55.5);
			ps.setBoolean(4, false);
			ps.setDate(5, Date.valueOf("2001-05-01"));
			ps.setLong(6, 877654321);
			ps.addBatch();
			ps.setInt(1, 116);
			ps.setString(2, "kamali");
			ps.setDouble(3, 42.5);
			ps.setBoolean(4, true);
			ps.setDate(5, Date.valueOf("2001-05-05"));
			ps.setLong(6, 965743528);
			ps.addBatch();
			ps.setInt(1, 117);
			ps.setString(2, "Nisha");
			ps.setDouble(3, 50.5);
			ps.setBoolean(4, false);
			ps.setDate(5, Date.valueOf("2003-07-22"));
			ps.setLong(6, 875624275);
			ps.addBatch();
			ps.executeBatch();
			System.out.println("Connection closed");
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
