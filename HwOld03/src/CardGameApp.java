import java.util.Scanner;

public class CardGameApp {
	
	public static void printLevel(GameDealer dealer, int level) {
		System.out.printf("<< %d단계 >> Dealer 가 가진 카드 수: %d\n", 
				level,
				dealer.dealerDeck.size());
		System.out.println();
	}
	
	public static void openSameTwoCard(GameDealer dealer) {
		System.out.println("숫자가 같은 카드 공개(2장씩 허용)");
		System.out.println();
		
		dealer.holdingToOpen();
		dealer.displayAllPlayerDeck();	
	}
	
	public static void Level1(GameDealer dealer, int level) {
		printLevel(dealer, level);
		openSameTwoCard(dealer);
	}
	
	public static void LevelNormal(GameDealer dealer, int level) {
		printLevel(dealer, level);
		System.out.println("딜러로부터 2장씩 새로운 카드를 받습니다.");
		
		dealer.distributeTwoCard();
		dealer.displayAllPlayerDeck();
		
		openSameTwoCard(dealer);
	}

	public static void main(String[] args) {
		int level = 1;
		GameDealer dealer = new GameDealer();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("<<딜러가 처음 나누어 준 카드>>");
		dealer.displayAllPlayerDeck();
		
		
		
		while(true) {
			if (dealer.checkQuit() == 1) break;
			System.out.println("다음 단계 진행을 위해 Enter 키를 누르세요!");
			scanner.nextLine();

			if (level == 1) {
				Level1(dealer, level);
				level++;
			} else {
				LevelNormal(dealer, level);
				level++;
			}
		}
		
		dealer.gameOver();
		dealer.displayOpenListAll();
		scanner.close();
	}

}
