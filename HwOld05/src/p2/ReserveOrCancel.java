package p2;

public class ReserveOrCancel {
	
	synchronized public int reserveOrCancel(ReservationSeats seats, String seatName, Person person, int option) {		
		System.out.println(seatName);
		if (option == 0) {
			return seats.reserveSeat(seatName, person);
		} else {
			return seats.cancelSeat(seatName, person);
		}
	}
}
