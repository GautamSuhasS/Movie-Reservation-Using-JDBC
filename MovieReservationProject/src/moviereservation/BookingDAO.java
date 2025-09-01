package moviereservation;
import java.util.Date;
import java.sql.*;
public class BookingDAO {
	public int getBookedCount(int screenno,Date date) throws SQLException {
		
		String query ="Select count(name) from Booking where screenno = ? and Date = ?";
		Connection con = dbconnection.getConnection();
		PreparedStatement pst = con.prepareStatement(query);
		java.sql.Date sqldate = new java.sql.Date(date.getTime());
		pst.setInt(1, screenno);
		pst.setDate(2, sqldate);
		
		ResultSet rs = pst.executeQuery();
		rs.next();
		return rs.getInt(1);
	}
	
	public void addBooking(Booking booking) throws SQLException {
		String query="Insert into Booking values(?,?,?)";
		Connection con = dbconnection.getConnection();
		PreparedStatement pst = con.prepareStatement(query);
		pst.setString(1, booking.name);
		pst.setInt(2,booking.screenno);
		java.sql.Date sqldate = new java.sql.Date(booking.date.getTime());
		pst.setDate(3, sqldate);
		pst.executeUpdate();

	}
}
