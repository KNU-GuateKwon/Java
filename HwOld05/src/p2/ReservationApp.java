package p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class ReservationApp {
	
	public static Comparator<Person> sortBySuccess = new Comparator<Person>() {
		@Override
		public int compare(Person p1, Person p2) {
			if (p1.getSuccess() > p2.getSuccess()) {
				return -1;
			} else if (p1.getSuccess() == p2.getSuccess()) {
				if (p1.getLifeTime() > p2.getLifeTime()) {
					return -1;
				} else if (p1.getLifeTime() == p2.getLifeTime()) {
					
					return 0;
				} else {
					return 1;
				}
			} else {
				return 1;
			}
		}
	};
	
	public static void printResultTitle() {
		System.out.println("============================");
		System.out.println("[Result]");
	}
	
	public static void displayPersonResult(List<Person> personList) {
		for (int i = 0; i < personList.size(); i++) {
			System.out.printf("%d위: %2s [success: %2d, lifetime: %2d]\n", 
					i + 1,
					personList.get(i).getName(),
					personList.get(i).getSuccess(),
					personList.get(i).getLifeTime());
		}
	}
	
	public static void displayOccupiedResult(ReservationSeats seats) {
		
		if (seats instanceof Airplane airplane) {
			System.out.printf("Airplane 남은 좌석: %d, 예약된 좌석: %d\n",
					airplane.getTotalSeatsNum() - airplane.getOccupiedSeatsNum(),
					airplane.getOccupiedSeatsNum());
		}
		if (seats instanceof KTX ktx) {
			System.out.printf("KTX 남은 좌석: %d, 예약된 좌석: %d\n",
					ktx.getTotalSeatsNum() - ktx.getOccupiedSeatsNum(),
					ktx.getOccupiedSeatsNum());
		}

	}
	
	public static void main(String[] args) {
		List<Person> personList = new ArrayList<Person>();
		Airplane airplane = new Airplane(7, 20, "Airplane");
		KTX ktx = new KTX(5, 10, "KTX");
		ReserveOrCancel roc = new ReserveOrCancel();
		Person[] persons = {
				new Person("P1", airplane, ktx, roc),
				new Person("P2", airplane, ktx, roc),
				new Person("P3", airplane, ktx, roc),
				new Person("P4", airplane, ktx, roc),
				new Person("P5", airplane, ktx, roc),
				new Person("P6", airplane, ktx, roc),
				new Person("P7", airplane, ktx, roc),
				new Person("P8", airplane, ktx, roc),
				new Person("P9", airplane, ktx, roc),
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
		
		for (Person person : persons) 
			personList.add(person);
		
		Collections.sort(personList, sortBySuccess);
		
		printResultTitle();
		displayOccupiedResult(airplane);
		displayOccupiedResult(ktx);
		displayPersonResult(personList);
	}
}
