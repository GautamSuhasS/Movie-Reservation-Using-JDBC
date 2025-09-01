package moviereservation;

import java.util.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Booking {
    String name;
    int screenno;
    Date date;

    Booking() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the Name of the Customer: ");
        name = in.next();
        System.out.println("Enter the Screen No: ");
        screenno = in.nextInt();
        System.out.println("Enter the Date:(dd-mm-yyyy)");
        String dateinput = in.next();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date = dateFormat.parse(dateinput);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        in.close();
    }

    public boolean isAvailable() throws SQLException {
        MovieDAO moviedao = new MovieDAO();
        BookingDAO bookingdao = new BookingDAO();
        int capacity = moviedao.getCapacity(screenno);
        
        int booked = bookingdao.getBookedCount(screenno,date);

        return booked < capacity;
    }
}
