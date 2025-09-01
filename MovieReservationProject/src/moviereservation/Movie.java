package moviereservation;

public class Movie {
	private int screenno;
	private String Moviename;
	private int capacity;
	
	Movie(int no,String moviename,int cap){
		this.screenno= no;
		this.Moviename = moviename;
		this.capacity = cap;
	}
	int getscreenno() {
		return screenno;
	}
	String getmoviename() {
		return Moviename;
	}
	void setmoviename(String moviename) {
		Moviename = moviename;
	}
	int getCapacity(){
		return capacity;
	}
	void setCapacity(int cap){
		capacity = cap;
	}

}
