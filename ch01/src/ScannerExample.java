import java.util.Scanner;

public class ScannerExample {

	public static void main(String[] args) {
		int x, y, result;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("X 값 입력: ");
		x = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Y 값 입력: ");
		y = scanner.nextInt();
		scanner.nextLine();

		
		result = x + y;
		System.out.println("x + y: " + result);
		System.out.println();
		
		
		
		while(true) {
			System.out.print("입력 문자열: ");
			String data = scanner.nextLine();
			if (data.equals("q")) {
				break;
			}
			
			System.out.println("출력 문자열: " + data);
			System.out.println();
		}
		
		System.out.println("종료");
		scanner.close();
	}

}
