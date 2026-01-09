// 2021115744 권구태

import java.util.List;
import java.util.ArrayList;

public class Player {
	private String name;
	
	List<Card> openCardList = new ArrayList<Card>();
	List<Card> holdingCardList = new ArrayList<Card>();
	
	public Player(List<Card> CardList, String name) {
		this.holdingCardList = CardList;
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public int getOpenCardCount() {
		return openCardList.size();
	}
	
	public int getHoldingCardCount() {
		return holdingCardList.size();
	}
	
	
	public void displayLine() {
		System.out.println("---------------------------------------------------------------------------------");
	}
	
	public void displaPersonalCardList() {
		int count = 0;
		System.out.printf("[%s]\n", getName());
		System.out.printf("Open card list: %d\n", getOpenCardCount());
		
		for (Card card : openCardList) {
			System.out.print(card);
			count++;
			if (count % 10 == 0) 
				System.out.println();
		}
		System.out.println();

		count = 0;
		
		System.out.printf("Holding card list: %d\n", getHoldingCardCount());
		
		for (Card card : holdingCardList) {
			System.out.printf("[%2d]", count);
			System.out.print(card);
			count++;
			if (count % 10 == 0) 
				System.out.println();
		}
		System.out.println();
	
		
		displayLine();
	}
	
	public void holdingToOpen() {
		Card left, right;
		int count = 0;
		while(true) {
			if (count == holdingCardList.size())
				break;
			
			for (Card card: holdingCardList) {
				try { // bound 체크 다 되어있어서 굳이 안넣어도 되는데, 연습삼아 사용.
					if (holdingCardList.get(count).getNumString() == card.getNumString()
							&& holdingCardList.get(count).getSuit() != card.getSuit()) {
						left = holdingCardList.get(count);
						right = card;

						openCardList.add(left);
						openCardList.add(right);
						holdingCardList.remove(left);
						holdingCardList.remove(right);
						
						count--;
						break;
					}
				} catch(IndexOutOfBoundsException e) {
					e.printStackTrace();
					break;
				}
			}
			count++;
		}
	}
	
	public Card giveCard(int index) {
		return holdingCardList.remove(index);
	}
	
	public void inputCard(Card card) {
		holdingCardList.add(card);
	}
}
