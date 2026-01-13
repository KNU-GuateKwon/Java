// 2021115744 권구태
public class GameBoard {
	// 전체 일어날 경우의 수를 모두 정의하고 시작하자.
	private static final int MAX_BOARD_SIZE = 20;
	private static final int MINE_SIZE = 5;
	public static String[][] board = new String[MAX_BOARD_SIZE][MAX_BOARD_SIZE];
	int row, col;
	private int mineCount = 0;
	private int remainResources;
	
	
	public GameBoard(int row, int col) {
		this.row = row;
		this.col = col;
		
		initBoard();
		generateRandomWine();
	}
	
	public void initBoard() {
		for(int i = 0; i < row; i++) {
			for(int j = 0; j < col; j++) 
				board[i][j] = "";
		}
	}
	
	public void generateRandomWine() {
		while(true) {
			if (mineCount == MINE_SIZE) break;

			int randRow = (int)(Math.random() * row);
			int randCol = (int)(Math.random() * col);

			if (!board[randRow][randCol].equals("B")) {
				board[randRow][randCol] = "B";
				mineCount++;
			}
		}
		remainResources = (row * col) - MINE_SIZE;
	}
	
	public void updateBoard(int row, int col, String name) {
		board[row][col] = name;
	}
	
	public String getBoardValue(int row, int col) {
		return board[row][col];
	}
	
	public int getRemainResources() {
		return remainResources;
	}
	
	public void decreaseRemainResources() {
		remainResources--;
	}
	
	
	public void displayBoard() {
		for (int i = 0; i < row; i++) {
			displayLine();
			for (int j = 0; j < col; j++) {
				System.out.printf("|%3s ", board[i][j]);
			}
			System.out.println("|");
		}
		displayLine();
	}
	
	public void displayLine() {
		System.out.println("+------------------------+");

	}
	
	synchronized public int findMine(int size, Player player) {
		int row = (int)(Math.random() * size);
		int col = (int)(Math.random() * size);
		String indexName = getBoardValue(row, col);
		
		if (player.getLifeTime() == 0 || getRemainResources() == 0) {
			System.out.printf("%s thread finished! (lifetime: %d)\n", 
					player.getName(), 
					player.getLifeTime());
			return 0;
		}

		
		if (indexName.equals("B")) {
			updateBoard(row, col, "B" + Thread.currentThread().getName().charAt(1));
			player.decreaseLifeTime();
			System.out.printf("%s: [%d][%d] select => Mine Found\n",
					Thread.currentThread().getName(), row, col);
			
			System.out.printf("%s: lifetime: %d\n", 
					Thread.currentThread().getName(), 
					player.getLifeTime());
			
		} else {
			if (indexName.equals("")) {
				updateBoard(row, col, Thread.currentThread().getName());
				System.out.printf("%s: [%d][%d] select => SUCCESS\n", 
						Thread.currentThread().getName(), row, col);
				
				player.increaseSuccess();
				decreaseRemainResources();
			} else {
				System.out.printf("%s: [%d][%d] select => Another thread already chose.\n", 
						Thread.currentThread().getName(), row, col);
			}
		}

		displayBoard();
		
		return 1;
	}
}
