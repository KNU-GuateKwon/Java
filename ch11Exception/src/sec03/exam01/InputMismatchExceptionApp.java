package sec03.exam01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputMismatchExceptionApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int num = 0;
		while(true) {
			try {
				System.out.println("1. Start");
				System.out.println("2. Stop");
				System.out.println("0. Exit");
				System.out.println("Enter a number (0~2): ");
				num = scanner.nextInt();
				scanner.nextLine();
				
				if(num == 0) break;
			} catch (InputMismatchException e) {
				System.out.println("InputMismatchException 발생");
				scanner.nextLine();
			}
		}
		System.out.println("Exit Program");
		scanner.close();
	}
}
