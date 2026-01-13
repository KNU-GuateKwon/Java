
public class Person extends Thread {
	private static final int MAX_BOARD_SIZE = 5;
	Gameboard board;
	private int success;
	private int catchCount;
	private int[][] personBoard = new int[MAX_BOARD_SIZE][MAX_BOARD_SIZE];
	
	
	public Person(String name, Gameboard board) {
		super(name);
		this.board = board;
		this.success = 0;
	}
	
	@Override
	public void run() {
		while(true) {
			if (board.selectBoard(this) == 0) break;
			
			try {
				sleep(0);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}
	
	public void updateCatchList() {
		this.catchCount++;
	}
	
	public void increaseSuccessTheif() {
		this.success++;
	}
	
	public void calcContinuosIndex() {
		for (int i = 0; i < board.getRow(); i++) {
			for (int j = 0; j < board.getCol(); j++) {
				if (board.getBoardIndex(i, j).equals(getName())) {
					// 1, 4
					int flag = 0;
					if (j - 1 >= 0 && board.getBoardIndex(i, j - 1).equals(getName())) 
						flag = 1;
					
					if (j + 1 < board.getCol() && board.getBoardIndex(i, j + 1).equals(getName())) 
						flag = 1;
					
					if (i - 1 >= 0 && board.getBoardIndex(i - 1, j).equals(getName())) 
						flag = 1;
					
					if (i + 1 < board.getRow() && board.getBoardIndex(i + 1, j).equals(getName())) 
						flag = 1;
					
					
					if (flag == 1) {
						personBoard[i][j] = 1;
						success++;
					}
				}
			}
		}
	}
	
	public void displayPersonBoard() {
		System.out.printf("\n[%s: %d개]\n", getName(), success);
		for (int i = 0; i < board.getRow(); i++) {
			board.printLine();
			for (int j = 0; j < board.getCol(); j++) {
				if (personBoard[i][j] == 1) {
					System.out.printf("|%4s ", getName());
				} else {
					System.out.printf("|%4s ", "");
				}
			}
			System.out.printf("|\n");
		}
		board.printLine();
	}
	
	
	public void initPersonBoard() {
		for (int i = 0; i < board.getRow(); i++) {
			for (int j = 0; j < board.getCol(); j++) {
				personBoard[i][j] = 0;
			}
		}
	}
	
	
}
