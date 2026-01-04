package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	static Connection connection;
	public static Connection getConnection() throws SQLException, ClassNotFoundException { 
		if(connection==null) {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection("jdbc:postgresql://127.0.0.1:5432/expensetracker?user=postgres&password=postgres");
			return connection;
		}
		else {
			return connection;
		}
	}

}
