// 2021115744 권구태

import java.text.Format;

public class Card {
	private String suit;
	private String numString;
	
	public Card(String suit, String numString) {
		this.suit = suit;
		this.numString = numString;
	}
	
	public String getSuit() {
		return suit;
	}
	
	public String getNumString() {
		return numString;
	}
	
	@Override
	public String toString() {
		return String.format("(%s%5s)", suit, numString);
	}
}
