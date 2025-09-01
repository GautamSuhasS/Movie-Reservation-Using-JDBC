package moviereservation;
import java.sql.*;

public class MovieDAO {
	public void displayMovieInfo() throws SQLException {
		String query = "Select * from Movie";
		Connection con = dbconnection.getConnection();
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next()) {
			System.out.println("ScreenNo: "+rs.getInt(1));
			System.out.println("MovieName: "+rs.getString(2));
			System.out.println("Capacity: "+rs.getInt(3));
			System.out.println("----------------------------------------------");			
		}
	System.out.println("_____________________________________________________");
	}
	public int getCapacity(int screenno) throws SQLException {
		String query = "Select Capacity from Movie where screenno = " + screenno;
		Connection con = dbconnection.getConnection();
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		rs.next();
		return rs.getInt(1);
		
	}
}
