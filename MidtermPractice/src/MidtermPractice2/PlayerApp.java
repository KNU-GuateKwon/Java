package MidtermPractice2;

public class PlayerApp {

	public static void main(String[] args) {
		int first;
		int second;
		int sum;
		
		Player alice = new Player("Alice");
		Player bob = new Player("Bob");
		
		
		System.out.println("-------------------------------------------------------");
		System.out.println("				Rolling Dice Game Start");
		System.out.println("-------------------------------------------------------");

		while(true) {
			while(true) {
				first = (int)(Math.random() * 6) + 1;
				second = (int)(Math.random() * 6) + 1;
				sum = first + second;
				alice.setSum(sum);
				if (first == second) {
					System.out.printf("[Alice] (%d, %d)= %d Roll Again!\n", first, second, sum);
				} else {
					System.out.printf("[Alice] (%d, %d)= %d\n", first, second, sum);
					break;
				}
			}
			if (alice.getSum() >= 50) break; 
			
			
			while(true) {
				first = (int)(Math.random() * 6) + 1;
				second = (int)(Math.random() * 6) + 1;
				sum = first + second;
				bob.setSum(sum);
				if (first == second) {
					System.out.printf("%35s [Bob] (%d, %d)= %d Roll Again!\n", "", first, second, sum);
				} else {
					System.out.printf("%35s [Bob] (%d, %d)= %d\n", "", first, second, sum);
					break;
				}
			}
			if (bob.getSum() >= 50) break; 
		}
		System.out.println("-------------------------------------------------------");
		System.out.printf("Alice: %d / Bob: %d: --> ", alice.getSum(), bob.getSum());
		if (bob.getSum() > alice.getSum()) {
			System.out.println("Bob Win");
		} else {
			System.out.println("Alice Win");
		}
		System.out.println("-------------------------------------------------------");

		
	}

}
