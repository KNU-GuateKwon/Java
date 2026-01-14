// 2021115744 권구태
package p2;

import java.util.Scanner;

public class ControllApp {

	public static void main(String[] args) {
		Resource resource = new Resource();
		Scanner scanner = new Scanner(System.in);
		String findWord;
		
		Thread t1 = new LineReader(resource);
		Thread t2 = new LineReader(resource);

		System.out.print("검색어 입력:");
		findWord = scanner.nextLine();
		
		
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			
		}
		
		resource.findWord(scanner, findWord);
	}

}
