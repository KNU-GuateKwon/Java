

public class StopThiefApp {
	
	public static void displayResult(Person[] persons) {
		for (Person person : persons) {
			if (person.getName().substring(0, 1).equals("O") == false) {
				person.calcContinuosIndex();
				person.displayPersonBoard();
			}
		}
	}

	public static void main(String[] args) {
		Gameboard board = new Gameboard(5,5);
		System.out.println("=======================================================");
		System.out.println("					Stop Thief Game					   ");
		System.out.println("=======================================================");

		board.displayBoard();
		
		
		Person[] persons = {
			new Person("TH", board),
			new Person("P1", board),
			new Person("P2", board),
			new Person("O1", board),
			new Person("O2", board)
		};
		
		
		for(Person person : persons) {
			person.start();
		}
		
		
		for(Person person : persons) {
			try {
				person.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		
		System.out.println("===============================");
		System.out.println("[Result]");

		if (board.checkWinner() == 1) 
			System.out.println("Theif Win!");
		 else 
			System.out.println("Police Win!");
		System.out.println();

	
		displayResult(persons);
	}

}
