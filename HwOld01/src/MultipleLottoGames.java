import java.util.Arrays;
import java.util.Scanner;

public class MultipleLottoGames {

	public static void main(String[] args) {
		int LOTTO_NUM = 6;
		int[][] randomLotto;
		int[] hitLotto;
		int gameCount;
		char x = 'X', o = 'O';
		
		
		Scanner scanner = new Scanner(System.in);
		while(true) {
			System.out.print("구입할 Lotto 게임 수를 입력하세요 (1~5): ");
			gameCount = scanner.nextInt();
			scanner.nextLine();
			
			if (gameCount <= 5 && gameCount >= 1) break;
		}

		
		randomLotto = new int[gameCount][LOTTO_NUM];
		hitLotto = new int[LOTTO_NUM];
		
		System.out.println("-------------------------------------------");
		
		for (int row = 0; row < gameCount; row++) {
			int col = 0;
			while(true) {
				int randNum = (int)(Math.random() * 45) + 1;
				if (col == 0) {
					randomLotto[row][col++] = randNum;
				} else {
					for (int i = 0; i < col; i++) {
						if (randomLotto[row][i] == randNum) break;
						if (i == col - 1) randomLotto[row][col++] = randNum;
					}
				}
				if (col == LOTTO_NUM) {
					Arrays.sort(randomLotto[row]);
					break;
				}
			}
		}
		
		System.out.println("자동 생성 번호: ");
		for (int row = 0; row < gameCount; row++) {
			System.out.printf("[%2d] ", row + 1);
			for (int col = 0; col < LOTTO_NUM; col++) {
				System.out.printf("%4d ", randomLotto[row][col]);
			}
			System.out.println();
		}
		
		System.out.println("-------------------------------------------");
		
		int col = 0;
		while(true) {
			int randNum = (int)(Math.random() * 45) + 1;
			
			if (col == 0) {
				hitLotto[col++] = randNum;
			} else {
				for (int i = 0; i < col; i++) {
					if (hitLotto[i] == randNum) break;
					if (i == col - 1) hitLotto[col++] = randNum;
				}
			}
			if (col == LOTTO_NUM) {
				Arrays.sort(hitLotto);
				break;
			}			
		}
		
		System.out.print("당첨 번호");
		for (col = 0; col < LOTTO_NUM; col++) {
			System.out.printf("%4d ", hitLotto[col]);
		}
		System.out.println();
		
		System.out.println("-------------------------------------------");

		for (int i = 0; i < gameCount; i++) {
			System.out.printf("Result[%d]: ", i + 1);
			for (int j = 0; j < LOTTO_NUM; j++) {
				System.out.printf("%4d", randomLotto[i][j]);
			}
			System.out.println();
			
			System.out.printf("           ");
			for (int j = 0; j < LOTTO_NUM; j++) {
				int flag = 0;
				for (int k = 0; k < LOTTO_NUM; k++) {
					if (randomLotto[i][j] == hitLotto[k]) {
						System.out.printf("%4c", o);
						flag = 1;
						break;
					}
				}
				if (flag == 0) {
					System.out.printf("%4c", x);
				}
			}
			System.out.println();
			System.out.println("-------------------------------------------");
		}
		
		System.out.println("Lotto 게임 종료 ");
		
		scanner.close();
	}

}
