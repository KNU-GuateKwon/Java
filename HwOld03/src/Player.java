import java.util.ArrayList;
import java.util.List;

public class Player {
	private String name;
	
	List<Card> holdingList = new ArrayList<Card>();
	List<Card> openList = new ArrayList<Card>();

	
	public Player(String name) {this.name = name;};
	
	public String getName() {
		return name;
	}
	
	public void addToHolingList(Card card) {
		holdingList.add(card);
	}
	
	public void addToOpenList(Card card) {
		openList.add(card);
	}
	
	public int getHoldingListLength() {
		return holdingList.size();
	}
	
	public void holdingToOpen() {
		int count = 0;
		Card left, right;
		while(true) {
			if (count >= getHoldingListLength()) break;
			
			left = holdingList.get(count);
			for (Card card: holdingList) {
				if (left.getNumString() == card.getNumString()) {
					right = card;
					if (left.getSuit() != right.getSuit()) {
						openList.add(left);
						openList.add(right);
						holdingList.remove(left);
						holdingList.remove(right);
						count--;
						break;
					}
				}
			}
			
			count++;
		}
	}
}
