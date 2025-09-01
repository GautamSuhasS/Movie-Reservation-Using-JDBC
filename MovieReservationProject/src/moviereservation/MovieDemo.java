package moviereservation;

import java.util.Scanner;

public class MovieDemo {
    public static void main(String[] args){
    	try {
	    	MovieDAO Moviedao = new MovieDAO();
	    	Moviedao.displayMovieInfo();
	        int useropt = 1;
	        Scanner in = new Scanner(System.in);
	
	        while (useropt == 1) {
	            System.out.println("Enter 1 to Book and 2 to Exit: ");
	            useropt = in.nextInt();
	            if (useropt == 1) {
	                Booking booking = new Booking();
	                if (booking.isAvailable()) {
	                	BookingDAO bookingdao = new BookingDAO();
	                	bookingdao.addBooking(booking);
	                    System.out.println("Your Booking is Confirmed!");
	                } else {
	                    System.out.println("Screens are Full, Try Again Later.");
	                }
	            }
	        }
	        in.close();
    	}
    	catch(Exception e){
    		System.out.println(e);
    	}
    }
}
