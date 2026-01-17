// 2021115744 권구태

import java.util.Scanner;

public class LoadFileSystemApp {

	public static void main(String[] args) {
		int option;
		LoadFileSystem system = new LoadFileSystem();
		Scanner scanner = new Scanner(System.in);
		
		while(true) {
			System.out.println("-----------------------------------------------------------");
			System.out.println("	1. 모든 데이터 출력");
			System.out.println("	2. 모든 데이터 출력 (Name 기준 오름 차순 정렬)");
			System.out.println("	3. 모든 데이터 출력 (Change 기준 내림 차순 정렬)");
			System.out.println("	4. Share 업데이트 및 Share 기준 내림 차순 정렬");
			System.out.println("	5. 프로그램 종료");
			System.out.println("-----------------------------------------------------------");

			System.out.print("=> ");
			
			try {
				option = scanner.nextInt();
				scanner.nextLine();
				
				if (option == 5) {
					System.out.println("Exit Program!");
					break;
				}
				switch(option) {
				case 1: 
					System.out.println("[HashMap] 데이터");
					system.displayAllData();
					break;
				case 2: 
					System.out.println("[Name 오름차순 정렬]");
					system.displayNameAsc();
					system.displayAllData();
					break;
				case 3: 
					System.out.println("[Change 내림 차순 정렬]");
					system.displayChangeDesc();
					system.displayAllData();
					break;
				case 4: 
					System.out.println("[Share 내림 차순 정렬]");
					system.updateShare(scanner);
					system.displayShareDesc();
					system.displayAllData();
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("0~4 입력");
			}			
		}
	}
}
