package InsertData;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Read {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 try {

	            // Load Driver
	            Class.forName("org.postgresql.Driver");

	            // Database URL
	            String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
	            // Username & Password
	            String user = "root";
	            String pass = "root";

	            // Create Connection
	            Connection connection = DriverManager.getConnection(url, user, pass);

	            // SQL Query
	            String sql = "select * from student";

	            // Create Statement
	            Statement statement = connection.createStatement();

	            // Execute Query
	            statement.execute(sql);

	            // Store Result
	            ResultSet rs = statement.getResultSet();

	            // Print Heading
	            System.out.println("id\tname\tweight\tstatus\tDOB\tmobile");

	            // Fetch Records
	            while (rs.next()) {

	                System.out.println(
	                        rs.getInt(1) + "\t" +
	                        rs.getString(2) + "\t" +
	                        rs.getDouble(3) + "\t" +
	                        rs.getBoolean(4) + "\t" +
	                        rs.getDate(5) + "\t" +
	                        rs.getLong(6)
	                );
	            }

	            // Close Connections
	            rs.close();
	            statement.close();
	            connection.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

}
