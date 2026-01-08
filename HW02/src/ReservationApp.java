// 2021115744 권구태
import java.util.InputMismatchException;
import java.util.Scanner;


public class ReservationApp {

	public static void main(String[] args) {
		int options;
		
		Scanner scanner = new Scanner(System.in);
		ReservationSystem airlineSystem = new AirlineSystem("항공사", scanner, 4, 10);
		ReservationSystem busSystem = new BusSystem("버스", scanner, 3, 10);
		
		while(true) {
			System.out.println("-----------------------------------------------------------");
			System.out.println("K-Startup의 통합 예약 시스템을 방문해 주셔서 감사합니다.");
			System.out.println("1. 항공사 예약 시스템");
			System.out.println("2. 버스 예약 시스템");
			System.out.println("0. 통합 예약 시스템 종료");
			System.out.println("-----------------------------------------------------------");
			
			System.out.print("메뉴를 선택해주세요: ");
			
			try {
				options = scanner.nextInt();
				scanner.nextLine();
				
				if (options == 0) {
					System.out.println("K-Startup 통합 예약 시스템을 종료합니다.");
					break;
				}
				
				switch(options) {
				case 1:
					airlineSystem.enterSystem();
					break;
				case 2:
					busSystem.enterSystem();
					break;
				default:
					System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (0~2)");
					break;
				}
			} catch (InputMismatchException e) {
				scanner.nextLine();
				System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (0~2)");
			}
		}
		
		scanner.close();
	}

}
