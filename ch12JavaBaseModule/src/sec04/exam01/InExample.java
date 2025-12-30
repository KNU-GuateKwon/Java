package sec04.exam01;

public class InExample {

	public static void main(String[] args) throws Exception {
		int speed = 0;
		int keyCode = 0;
		
		while(true) {
			// Enter 키 입력: '\r': 13(0xd), '\n': 10(0xa) : Windows
			// 				  '\n': 10 Mac, Linux
			if (keyCode != 10) {
				if (keyCode  == 49) speed++;
				else if (keyCode == 50) speed--;
				else if (keyCode == 51) break;
				
				System.out.println("---------------------------");
				System.out.println("1. 증속 | 2. 감속 | 3. 중지");
				System.out.println("---------------------------");
				System.out.println("현재 속도 = " + speed);
				System.out.print("선택: ");
			}
			keyCode = System.in.read();
			System.out.println("keyCode: " + keyCode);
		}
		System.out.println("프로그램 종료");
	}

}
