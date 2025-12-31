package MidtermPractice2;

public class PlayerApp {

	public static void main(String[] args) {
		int first;
		int second;
		int sum;
		
		Player alice = new Player("Alice");
		Player bob = new Player("Bob");
		
		
		System.out.println("-------------------------------------------------------");
		System.out.println("		Rolling Dice Game Start");
		System.out.println("-------------------------------------------------------");

		while(true) {
			while(true) {
				first = (int)(Math.random() * 6) + 1;
				second = (int)(Math.random() * 6) + 1;
				sum = first + second;

				if (first == second) {
					if (first == 2 && second == 2 ||
						first == 4 && second == 4 ||
						first == 6 && second == 6 ) {
						alice.subSum(sum);
						System.out.printf("[Alice] (%d, %d)= %d OOPS!\n", first, second, alice.getSum());
					} else {
						alice.addSum(sum);
						System.out.printf("[Alice] (%d, %d)= %d Roll Again!\n", first, second, alice.getSum());
						if (alice.getSum() >= 50) break; 
					}
				} else {
					alice.addSum(sum);
					System.out.printf("[Alice] (%d, %d)= %d\n", first, second, alice.getSum());
					break;
				}
			}
			if (alice.getSum() >= 50) break; 
			
			
			while(true) {
				first = (int)(Math.random() * 6) + 1;
				second = (int)(Math.random() * 6) + 1;
				sum = first + second;

				if (first == second) {
					if (first == 2 && second == 2 ||
						first == 4 && second == 4 ||
						first == 6 && second == 6 ) {
						bob.subSum(sum);
						System.out.printf("%35s [Bob] (%d, %d)= %d OOPS! \n", "", first, second, bob.getSum());
					} else {
						bob.addSum(sum);
						System.out.printf("%35s [Bob] (%d, %d)= %d Roll Again!\n", "", first, second, bob.getSum());
						if (bob.getSum() >= 50) break; 
					}
				} else {
					bob.addSum(sum);
					System.out.printf("%35s [Bob] (%d, %d)= %d\n", "", first, second, bob.getSum());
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
