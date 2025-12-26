// 2021115744 권구태
import java.util.Scanner;

public class SalaryCalculator {

	public static void main(String[] args) {
		int workingHours = 0;
		int basicPay = 9860;
		int basicWorkingHours = 160;
		
		Scanner scanner = new Scanner(System.in);
		while(true) {
			basicWorkingHours = 160;
			System.out.print("한달 동안 근무한 시간을 입력하세요: ");
			workingHours = scanner.nextInt();
			scanner.nextLine();
			if (workingHours == -1) break;
			
			int overWorkingHours = workingHours - basicWorkingHours;
			if (overWorkingHours < 0)  {
				overWorkingHours = 0;
				basicWorkingHours = workingHours;
			}
			
			System.out.printf("총 근무시간: %d시간, 초과 근무시간: %d시간, 월급: %,d원\n", 
					workingHours, overWorkingHours, basicWorkingHours * basicPay + (int)(overWorkingHours * basicPay  * 1.5));

		}
		System.out.println("프로그램 종료");
		
		scanner.close();
	}

}
