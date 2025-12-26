// 2021115744 권구태
import java.util.Scanner;

public class CalculateInt {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("첫 번째 정수를 입력: ");
		int num1 = scanner.nextInt();
		scanner.nextLine();
		System.out.print("두 번째 정수를 입력: ");
		int num2 = scanner.nextInt();
		scanner.nextLine();
		System.out.print("세 번째 정수를 입력: ");
		int num3 = scanner.nextInt();
		scanner.nextLine();
		
		int sum = num1 + num2 + num3;
		System.out.println("결과: " + sum);
		
		scanner.close();
	}

}
