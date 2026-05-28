package InsertData;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class InsertDataUsingProperties {
	public static void main(String[] args) {
	try {
	    
	    FileInputStream fis = new FileInputStream("src/main/java/InsertData/jdbcInfo.properties");
	    
	    Properties properties = new Properties();
	    properties.load(fis);

	    String driver = properties.getProperty("driver");
	    Class.forName(driver);

	    String url = properties.getProperty("url");

	    Connection connection = DriverManager
	            .getConnection(url, properties);

	    // Step-3
	    String sql = "insert into student values(106,'Dinga',45.2,false,'2001-01-01',420)";

	    Statement statement = connection.createStatement();

	    // Step-4
	    statement.execute(sql);

	    // Step-5
	    connection.close();

	    System.out.println("Data Saved Successfully");

	} 
	catch (FileNotFoundException e) {
	    e.printStackTrace();
	} 
	catch (IOException e) {
	    e.printStackTrace();
	} 
	catch (ClassNotFoundException e) {
	    e.printStackTrace();
	} 
	catch (SQLException e) {
	    e.printStackTrace();
	}
}
}
