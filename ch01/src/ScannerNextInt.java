import java.util.Scanner;

public class ScannerNextInt {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter a word: ");
		String str1 = scanner.next();
		System.out.println(str1);
		
		// 마지막 개행 문자 제거
		// scanner.nextLine(); == getchar();
		
		System.out.print("Enter a single line of string: ");
		String lineString = scanner.nextLine();
		System.out.println(lineString); // \n을 읽는데, print를 사용해도 줄바꿈이 일어나야 하지 않나? -> nextLine()은 애
		
		scanner.close();
		System.out.println("Exit Program");
	}
}
