package moviereservation;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconnection {
	private static final String url = "jdbc:mysql://localhost:3306/movieresv";
	private static final String userName = "root";
	private static final String passWord = "gautamsuhas2004";
	
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(url,userName,passWord);
	}
}
