package p2;

public class ReservationApp {
	
	public static void main(String[] args) {
		Airplane airplane = new Airplane(7, 20, "Airplane");
		KTX ktx = new KTX(5, 10, "KTX");
		ReserveOrCancel roc = new ReserveOrCancel();
		Person[] persons = {
				new Person("P1", airplane, ktx, roc),
				new Person("P2", airplane, ktx, roc),
				new Person("P3", airplane, ktx, roc),
				new Person("P4", airplane, ktx, roc),
		};
		
		airplane.displaySeat("Airplane");
		
		for (Person person : persons) 
			person.start();

		try {
			for (Person person : persons) 
				person.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
