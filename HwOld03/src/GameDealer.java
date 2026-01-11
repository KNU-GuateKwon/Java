import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameDealer {
	private static final String[] suit = {"♣","♠","◆","♥"};
	private static final String[] number = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
	private static final int initDistributeCardNum = 8;
	private static final int distributeCardNum = 2;

	
	List<Card> dealerDeck = new ArrayList<Card>();
	Player alice = new Player("alice");
	Player bob = new Player("bob");
	Player charlie = new Player("charlie");
	
	public GameDealer() {
		makeDeck();
		Collections.shuffle(dealerDeck);
		displayInitDeck();

		initDistributeCard();
	}
	
	public void initDistributeCard() {
		for (int i = 0; i < initDistributeCardNum; i++) {
			alice.addToHolingList(dealerDeck.remove(0));
			bob.addToHolingList(dealerDeck.remove(0));
			charlie.addToHolingList(dealerDeck.remove(0));
		}
	}
	
	public void makeDeck() {
		for (int i = 0; i < suit.length; i++) {
			for (int j = 0; j < number.length; j++) {
				dealerDeck.add(new Card(suit[i], number[j]));
			}
		}
	}
	
	public void holdingToOpen() {
		alice.holdingToOpen();
		bob.holdingToOpen();
		charlie.holdingToOpen();
	}
	
	public void distributeTwoCard() {
		for (int i = 0; i < distributeCardNum; i++) {
			if (dealerDeck.isEmpty() == false) {
				alice.addToHolingList(dealerDeck.remove(0));
			}
			if (dealerDeck.isEmpty() == false) {
				bob.addToHolingList(dealerDeck.remove(0));
			}
			if (dealerDeck.isEmpty() == false) {
				charlie.addToHolingList(dealerDeck.remove(0));
			}
		}
	}
	
	public void displayInitDeck() {
		int count = 0;
		System.out.println("<< 카드 생성 및 섞기>>");
		
		for (Card card : dealerDeck) {
			System.out.print(card);
			count++;
			if (count % 13 == 0)
				System.out.println();
		}
		System.out.println();
	}
	
	public void displayAllPlayerDeck() {
		displayPlayerDeck(alice);
		displayPlayerDeck(bob);
		displayPlayerDeck(charlie);
	}
	
	public void displayPlayerDeck(Player player) {
		int count = 0;
		System.out.printf("[%s]\n", player.getName());
		System.out.printf("짝이 맞는 카드: %d장\n", player.openList.size());
		for (Card card : player.openList) {
			System.out.print(card + " ");
			count++;
			if (count % 10 == 0)
				System.out.println();
		}
		System.out.println();

		count = 0;
		
		System.out.printf("가지고 있는 카드: %d장\n", player.holdingList.size());
		for (Card card : player.holdingList) {
			System.out.print(card + " ");
			count++;
			if (count % 10 == 0)
				System.out.println();
		}
		System.out.println();

		displayLine();
	}
	
	public void displayOpenListAll() {
		System.out.printf("(Alice: %d) (Bob: %d) (Charlie: %d)\n", 
			alice.openList.size(),
			bob.openList.size(),
			charlie.openList.size());
	}
	
	public void displayLine() {
		System.out.println("---------------------------------------------------------------------------------");
	}
	
	public int checkQuit() {
		if (dealerDeck.size() < 6 
			|| alice.holdingList.size() == 0
			|| bob.holdingList.size() == 0
			|| charlie.holdingList.size() == 0) {
			return 1;
		} else return 0;
	}
	
	public void gameOver() {
		System.out.printf("경기 종료 (Dealer가 가진 카드 수: %d)\n", dealerDeck.size());
	}
}
