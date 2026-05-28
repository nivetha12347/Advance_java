package InsertData;

import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class CreateTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    try {
		Class.forName("org.postgresql.Driver");
		String url="jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
		Connection connection=DriverManager.getConnection(url);
		String sql="create table student1(id integer primary key,name character varying,mobile bigint)";
		Statement statement=connection.createStatement();
		statement.execute(sql);
		System.out.println("Table has been created");
		connection.close();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
