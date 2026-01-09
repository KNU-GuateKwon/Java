// 2021115744 권구태

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameDealer {
	private static final String[] suit = {"♣", "♠","◆","♥"}; // Joker: 🃟 (Joker suit)
	private static final String[] number = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
	private static final String[] joker = {"🃟", "Joker"};
	
	Player computer;
	Player human;
	
	private int gameOver = 0;
	
	List<Card> cardDeck = new ArrayList<Card>();
	List<Card> computerDeck, humanDeck;
	
	
	
	public GameDealer() {
		
		for (int i = 0; i < suit.length; i++) {
			for (int j = 0; j < number.length; j++) {
				cardDeck.add(new Card(suit[i], number[j]));
			}
		}
		cardDeck.add(new Card(joker[0], joker[1]));
		
		displayinitialCardDeck();
		
		Collections.shuffle(cardDeck);
		
		computerDeck = new ArrayList<Card>(cardDeck.subList(0, 27));
		humanDeck = new ArrayList<Card>(cardDeck.subList(27, 53));

		computer = new Player(computerDeck, "Computer");
		human = new Player(humanDeck, "Human");
		
		cardDeck.removeAll(cardDeck);
	}
	
	private void displayinitialCardDeck() {
		int count = 0;
		
		System.out.println("<< 카드 생성 >>");
		for (Card card : cardDeck) {
			System.out.print(card);
			count++;
			if (count % 13 == 0)
				System.out.println();
		}
		
		System.out.printf("\n\n");
	}
	
	private void setGameOver(int flag) {
		this.gameOver = flag;
	}
	
	public int getGameOver() {
		return gameOver;
	}
	
	public void displayCardList() {
		computer.displaPersonalCardList();
		human.displaPersonalCardList();
	}
	
	
	public void holdingToOpenAllPlayer() {
		human.holdingToOpen();
		computer.holdingToOpen();
	}
	
	public void exchangeCards() {
		Card computerToHuman;
		Card humanToComputer;
		
		if (checkRemainCardNumber() == 1) {
			setGameOver(1);
		} else {
			System.out.println("상대방의 카드 한 장 선택");
			
			int index = (int)(Math.random() * human.getHoldingCardCount());
			humanToComputer = human.giveCard(index);
			computer.inputCard(humanToComputer);
			System.out.printf("%-8s: %10s [%2d]%s 가져옴\n", "Computer", "Human 의", index, humanToComputer);

			
			index = (int)(Math.random() * computer.getHoldingCardCount());
			computerToHuman = computer.giveCard(index);
			human.inputCard(computerToHuman);
			System.out.printf("%-8s: %10s [%2d]%s 가져옴\n", "Human", "Computer 의", index, computerToHuman);
			human.displayLine();
		}
	}
	
	public int checkRemainCardNumber() {
		switch(human.getHoldingCardCount()) {
			case 0: 
				displayResult("Computer");
				return 1;
			case 1: {
				if (human.giveCard(0).getNumString().equals("Joker")) 
					displayResult("Human");
				else 
					displayResult("Computer");
				return 1;
			}
			default: 
				break;
		}
		
		switch(computer.getHoldingCardCount()) {
			case 0: 
				displayResult("Human");
				return 1;
			case 1: {
				if (computer.giveCard(0).getNumString().equals("Joker")) 
					displayResult("Computer");
				else 
					displayResult("Human");
				return 1;
			}
			default:
				break;
		}
		
		return 0;
	}
	
	public void displayResult(String name) {
		System.out.printf("경기 종료: %s이 Jocker를 가지고 있음", name);
	}
 }
