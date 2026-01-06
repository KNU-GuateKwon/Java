// 2021115744 권구태
package hw01;

import java.util.Scanner;

public class AirlineReservationApp {

	public static void main(String[] args) {
		String seatNumber;
		Airline airline = new Airline("AAA", 4, 10);
		Scanner scanner = new Scanner(System.in);
		
		while(true) {
			airline.displaySeats();
			System.out.print("좌석이름을 입력하세요: ");
			seatNumber = scanner.nextLine();
			
			if (seatNumber.equals("quit") == true) {
				System.out.println("프로그램 종료");
				break;
			}
			
			airline.reserveSeat(seatNumber);
		}
		
		scanner.close();
	}

}
