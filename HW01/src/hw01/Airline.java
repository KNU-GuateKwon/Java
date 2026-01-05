// 2021115744 권구태
package hw01;

public class Airline {
	private static final int ROW = 4;
	private static final int COL = 10;
	private int[][] seatsArray = new int[ROW][COL];
	private char[] seatsRowChar = { 'D', 'C', 'B', 'A' };
	
	public Airline() {
		initSeatArray();
	}
	
	private void initSeatArray() {
		for (int i = 0; i < ROW; i++) {
			for (int j = 0; j < COL; j++) {
				seatsArray[i][j] = 0;
			}
		}
	}
	
	private void updateSeat(int row, int col, int OX) {
		seatsArray[row][col] = OX;
		System.out.printf("[%d][%d] -> Reservation Success\n", row, col);
	}
	
	
	private int checkIndex(int rowNum, int colNum) {
		
		if (colNum > 9 || colNum < 0) {
			System.out.printf("Invalid column index: [%d]\n", colNum);
			return 0;
		}
		
		if (rowNum > 3 || rowNum < 0) {
			System.out.printf("Invalid row index: [%d]\n", rowNum);
			return 0;
		}
		
		if (getSeatValue(rowNum, colNum ) == 1) {
			System.out.printf("[%d][%d] -> Reservation Fail(Reserved Seat)\n", rowNum, colNum);
			return 0;
		}
			
		return 1;
	}
	
	private void displayRowColValue(char rowChar, String colString) {
		System.out.printf("rowChar: %c, colString %s\n", rowChar, colString);
	}
	
	public int getSeatValue(int row, int col) {
		return seatsArray[row][col];
	}
 	
	
	public int reserveSeat(String sitNumber) {
		String colString;
		char rowChar;
		int colNum, rowNum;
		int sitNumberLen = sitNumber.length();
		
		switch(sitNumberLen) {
			case 2: {
				colString = sitNumber.substring(0, 1);
				rowChar = sitNumber.charAt(1);
				displayRowColValue(rowChar, colString);
				
				colNum = Integer.parseInt(colString) - 1;
				rowNum = 68 - rowChar; // D == 0 -> C -> B -> A 순으로
				
				if (checkIndex(rowNum, colNum) == 1) 
					updateSeat(rowNum, colNum, 1);
				break;
			}
			case 3: {
				colString = sitNumber.substring(0, 2);
				rowChar = sitNumber.charAt(2);
				displayRowColValue(rowChar, colString);
				
				colNum = Integer.parseInt(colString) - 1;
				rowNum = 68 - rowChar;
				
				if (checkIndex(rowNum, colNum) == 1) 
					updateSeat(rowNum, colNum, 1);
					
				break;
			}
			default: {
				System.out.println("Wrong seat name. Type again");
				break;
			}
		}
		return 0;
	}
	
	public void displaySeats() {
		System.out.println("+-----------------------------------------------------------+");
		System.out.println(" AAA 항공사 예약 현황");

		for (int i = 0; i < ROW; i++) {
			System.out.println("+-----------------------------------------------------------+");
			System.out.print("|");
			for (int j = 0; j < COL; j++) {
				System.out.printf("%3d%c |", j + 1, seatsRowChar[i]);
			}
			System.out.println();
			System.out.println("+-----------------------------------------------------------+");
			System.out.print("|");
			for (int j = 0; j < COL; j++) {
				if (getSeatValue(i, j) == 1)
					System.out.printf("%4c |", 'O');
				else 
					System.out.printf("%4c |", 'X');
			}
			System.out.println();
		}
		System.out.println("+-----------------------------------------------------------+");
	}
}
