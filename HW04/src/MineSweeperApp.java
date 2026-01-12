// 2021115744 권구태
import java.util.Scanner;

public class MineSweeperApp {
	
	public static void displayResultAll(Thread[] players) {
		System.out.println();
		System.out.println("[Game Result]");
		System.out.println("===================================================");
		for (Thread playerT : players) {
			if (playerT instanceof Player player) {
				player.displayResult();
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {

		GameBoard board = new GameBoard(5, 5);	
		Scanner scanner = new Scanner(System.in);

		Thread[] player = new Player[3];
		player[0] = new Player("P1", board);
		player[1] = new Player("P2", board);
		player[2] = new Player("P3", board);

		System.out.println("===================================================");
		System.out.println("                 Mine Sweeper Game                 ");
		System.out.println("===================================================");
		System.out.println();
		
		board.displayBoard();
		
		System.out.println();
		System.out.println("Enter 키를 누르면 게임이 시작됩니다.");
		scanner.nextLine();
		

		player[0].start();
		player[1].start();
		player[2].start();

		player[0].join();
		player[1].join();
		player[2].join();
		
		displayResultAll(player);
		
		scanner.close();
	}
}
