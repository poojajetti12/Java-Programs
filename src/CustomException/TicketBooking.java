package CustomException;

public class TicketBooking {
	static int availableseats=5;
	static void bookticket(int seats) throws Seatnotavailable{
		if(seats>availableseats) {
			throw new Seatnotavailable("seats are not available");
		}
		else {
			availableseats=availableseats-seats;
			System.out.println("ticket booked successfully");
			System.out.println("remaining seats:"+availableseats);
			
		}
	}
public static void main(String[]args) {
	try {
		bookticket(7);
	}catch(Seatnotavailable e){
		System.out.println(e.getMessage());
		
	}
}
}
