// 2021115744 권구태
import java.util.Scanner;

public class FindingJokerApp {
	private static void displayLevel(int gameLevel) {
		System.out.printf("<< %d단계 >>", gameLevel);
	}
	
	private static void displayLine() {
		System.out.println("---------------------------------------------------------------------------------");
	}
	
	private static void playLevel1(GameDealer dealer, int gameLevel) {
		displayLevel(gameLevel);
		System.out.println();
		System.out.println("딜러가 나누어 준 카드");
		displayLine();
		
		dealer.displayCardList();
	}
	
	private static void playGame(GameDealer dealer, int gameLevel) {
		displayLevel(gameLevel);
		System.out.println(": 같은 번호를 가지는 카드 공개\n");
		
		dealer.holdingToOpenAllPlayer();
		dealer.displayCardList();
		
		dealer.exchangeCards();
		
		if (dealer.getGameOver() == 0) {
			dealer.displayCardList();
		}
	}
	
	

	public static void main(String[] args) {
		int gameLevel = 1;
		GameDealer dealer = new GameDealer();
		Scanner scanner = new Scanner(System.in);

		
		while(true) {
			if (dealer.getGameOver() == 1) break;

			System.out.println("다음 단계 게임 진행을 위해 Enter 키를 누르세요.");
			scanner.nextLine();
			
			if (gameLevel == 1) {
				playLevel1(dealer, gameLevel);
				gameLevel++;
			} else {
				playGame(dealer, gameLevel);
				gameLevel++;
			}
		}
		
		scanner.close();
	}

}
