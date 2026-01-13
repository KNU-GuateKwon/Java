
public class Gameboard {
	private static final int ROW = 7;
	private static final int COL = 7;
	public static String[][] board = new String[ROW][COL];
	private int occupied;
	private int total;
	private int row;
	private int col;
	
	
	public Gameboard(int row, int col) {
		this.row = row;
		this.col = col;
		this.occupied = 0;
		this.total = row * col;
		
		initBoard();
	}
	
	public void initBoard() {
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				board[i][j] = "";
			}
		}
	}
	
	synchronized int selectBoard(Person person) {
		if (occupied == total) {
			return 0;
		}
		
		int row = (int) (Math.random() * this.row);
		int col = (int) (Math.random() * this.col);

		
		if (person.getName() == "O1" || person.getName() == "O2") { // 경찰이라면, 
			if (board[row][col].equals("TH")) {
				cancelIndex(row, col);
				person.updateCatchList();
				System.out.printf("Police[%d][%d]: TH 잡음\n", row, col);
			} else if (board[row][col].equals("P1")) {
				System.out.printf("Police[%d][%d]: P1\n", row, col);
			} else if (board[row][col].equals("P2")) {
				System.out.printf("Police[%d][%d]: P2\n", row, col);
			} else {
				System.out.printf("Police[%d][%d]: 아무도 없음\n", row, col);
			}
			
		} else { 
			if (board[row][col].equals("")) {
				reserveIndex(row, col, person);
				System.out.printf("%s[%d][%d]: 예약 완료\n", person.getName(), row, col);
			} else {
				System.out.printf("%s[%d][%d]: 이미 누가 예약함\n", person.getName(), row, col);
			}
		}
		
		displayBoard();
		return 1;
	}
	
	
	public void cancelIndex(int row, int col) {
		board[row][col] = "";
		occupied--;
	}
	
	public void reserveIndex(int row, int col, Person person) {
		board[row][col] = person.getName();
		occupied++;
	}
	
	public void displayBoard() {
		for (int i = 0; i < row; i++) {
			printLine();
			for (int j = 0; j < col; j++) {
				System.out.printf("|%4s ", board[i][j]);
			}
			System.out.printf("|\n");
		}
		printLine();
	}
	
	public void printLine() {
		System.out.println("+-----------------------------+");
	}
	
	public int checkWinner() {
		int flag = 0;
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				if (board[i][j].equals("TH")) flag = 1;
			}
		}
		
		if (flag == 1) 
			return 1;
		 else 
			return 0;
	}
	
	public int getRow() {
		return this.row;
	}
	
	public int getCol() {
		return this.col;
	}
	
	public String getBoardIndex(int row, int col) {
		return board[row][col];
	}
}
