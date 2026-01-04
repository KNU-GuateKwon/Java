// 2021115744 권구태

package q1;

import java.util.Arrays;

public class SequentialSearch {

	public static void main(String[] args) {
		char O = 'O';
		char X = 'X';
		
		int[] winningArray = new int[6]; // 당첨 번호 저장 배열
		int[] randomArray = new int[6]; // 자동 생성 로또 번호 저장 배열
		
		for (int i = 0; i < 6; i++) {
			winningArray[i] = (int)(Math.random() * 45) + 1;
			randomArray[i] = (int)(Math.random() * 45) + 1;
		}
		
		Arrays.sort(winningArray);
		Arrays.sort(randomArray);
		
		System.out.println("----------------------------------------");
		System.out.printf("자동 생성 번호:");
		for (int i = 0; i < 6; i++) {
			System.out.printf("%4d", randomArray[i]);
		}
		System.out.println("");

		
		System.out.println("----------------------------------------");
		System.out.printf("당첨 번호:     ");
		for (int i = 0; i < 6; i++) {
			System.out.printf("%4d", winningArray[i]);
		}
		System.out.println("");
		System.out.println("----------------------------------------");
		System.out.printf("당첨 결과:     ");
		for (int i = 0; i < 6; i++) {
			System.out.printf("%4d", randomArray[i]);
		}
		
	
		System.out.println();
		
		System.out.printf("               ");
		for (int j = 0; j < 6; j++) {
			int flag = 0;
			for (int k = 0; k < 6; k++) {
				if (randomArray[j] == winningArray[k]) {
					System.out.printf("%4c", O);
					flag = 1;
					break;
				}
			}
			if (flag == 0) {
				System.out.printf("%4c", X);
			}
		}
		
		System.out.println("");
		System.out.println("----------------------------------------");

	}

}
