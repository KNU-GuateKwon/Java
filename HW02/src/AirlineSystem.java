// 2021115744 권구태
import java.util.InputMismatchException;
import java.util.Scanner;

public class AirlineSystem extends ReservationSystem {

	public AirlineSystem(int row, int col) {
		super(row, col);
	}
	
	public void enterAirlineSystem(Scanner scanner) {
		int options;
		String seatName;
		
		while(true) {
			System.out.println("-------------------------");
			System.out.println("항공기 예약 시스템");
			System.out.println("1. 좌석 예약");
			System.out.println("2. 예약 취소");
			System.out.println("3. 예약 현황 확인");
			System.out.println("4. 메인 메뉴로 돌아가기");
			System.out.println("-------------------------");
			
			System.out.print("번호를 입력해주세요: ");
			
			try {
				options = scanner.nextInt();
				scanner.nextLine();
				
				if (options == 4) {
					System.out.println("항공사 예약 시스템을 종료하고 메인 메뉴로 돌아갑니다.");
					return;
				}
				
				switch(options) {
					case 1: 
						System.out.print("예약할 좌석 이름을 입력하세요: ");
						seatName = scanner.nextLine();
						if (reserveSeat(seatName) == 1) {
							displaySeat("항공사");
						}
						
						break;
					case 2: 
						System.out.print("취소할 좌석 이름을 입력하세요: ");
						seatName = scanner.nextLine();
						if (cancelSeat(seatName) == 1) {
							displaySeat("항공사");
						}
						break;
					case 3: 
						displaySeat("항공사");
						break;
					default:
						System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (1~4)");
						break;
				}
			} catch (InputMismatchException e) {
				scanner.nextLine();
				System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (1~4)");
			}
		}
	}
}
