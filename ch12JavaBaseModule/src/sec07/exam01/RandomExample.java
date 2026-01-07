package sec07.exam01;

import java.util.Arrays;
import java.util.Random;


public class RandomExample {

	public static void main(String[] args) {
		
		// 선택 번호 
		int[] selectNumber = new int[6];
		Random random = new Random(3); // 매번 동일한 번호 선택 
		System.out.print("선택번호: ");
		for (int i = 0; i < 6; i++) {
			selectNumber[i] = random.nextInt(45) + 1; // 1 ~ 45
			System.out.printf("%3d", selectNumber[i]);
		}
		
		System.out.println();
		
		
		// 당첨 번호 
		int[] winningNumber = new int[6];
		random = new Random(); // 랜덤한 값 생성 
		System.out.print("당첨번호: ");
		for(int i = 0; i < 6; i++) {
			winningNumber[i] = random.nextInt(45) + 1;
			System.out.printf("%3d", winningNumber[i]);
		}
		System.out.println();
		
		Arrays.sort(selectNumber);
		Arrays.sort(winningNumber);
		
		// 결과
		boolean result = Arrays.equals(selectNumber, winningNumber);
		System.out.print("당첨여부: ");
		
		if(result) {
			System.out.println("1등에 당첨되셨습니다.");
		} else {
			System.out.println("당첨 X");
		}

	}

}
