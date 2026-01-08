// 2021115744 권구태

import java.util.InputMismatchException;
import java.util.Scanner;

public class ReservationSystem implements ReservationInterface {
	private final static int MAX_ROW = 8;
	private final static int MAX_COL = 80;
	
	private String title;
	private int row;
	private int col;
	private int reservedCount;
	Scanner scanner;

	private int[][] seats = new int[MAX_ROW][MAX_COL];
	private char[] seatsRowChar = new char[MAX_ROW];

	
	public ReservationSystem(String title, Scanner scanner, int row, int col) {
		this.title = title;
		this.row = row;
		this.col = col;
		this.scanner = scanner;
		this.reservedCount = 0;
		makeSeats(row, col);
	};

	@Override
	public void makeSeats(int row, int col) {
		for(int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				seats[i][j] = 0;
			}
			seatsRowChar[row - (i + 1)] = (char)('A' + i);
		}
	}
	
	private void updateSeat(int row, int col, int OX) {
		seats[row][col] = OX;
		// System.out.printf("[%d][%d] -> Reservation Success\n", row, col);
	}
	
	/*
	private void displayRowColValue(char rowChar, String colString) {
		System.out.printf("rowChar: %c, colString %s\n", rowChar, colString);
	}
	 */

	
	private int checkIndexBound(int rowNum, int colNum) {
		
		if (colNum > col - 1 || colNum < 0) return 0;
		if (rowNum > row - 1 || rowNum < 0) return 0;
			
		return 1;
	}
	
	private int checkReserveAlready(int rowNum, int colNum) {
		if (getSeatValue(rowNum, colNum ) == 1)
			return 1;
		else			
			return 0;
	}
	
	private int calculateRow(char rowChar) {
		return row - (rowChar - 'A' + 1);
	}
	
	public int getReservedCount() {
		return reservedCount;
	}
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
	
	public int getSeatValue(int row, int col) {
		return seats[row][col];
	}
	
	public void printInvalidSeatBound(String seatName) {
		System.out.printf("%s: 좌석의 범위를 넘은 잘못된 좌석 이름입니다.\n", seatName);

	}
	
	public void printReserveFailed() {
		System.out.println("[예약 실패]: 잘못된 좌석 이름입니다.");
	}
	
	public int[] parseString(String seatName) {
		String colString;
		char rowChar;
		int colNum, rowNum;
		int[] rowColArray = {-1, -1};
		int sitNumberLen = seatName.length();
		
		try {
			switch(sitNumberLen) {
				case 2: {
					colString = seatName.substring(0, 1);
					rowChar = seatName.charAt(1);
	
					colNum = Integer.parseInt(colString) - 1;
					rowNum = calculateRow(rowChar);
					
					if (checkIndexBound(rowNum, colNum) == 1) {
						rowColArray[0] = rowNum;
						rowColArray[1] = colNum;
						return rowColArray;
					} else {
						printInvalidSeatBound(seatName);
						printReserveFailed();
					}
					break;
				}
				case 3: {
					colString = seatName.substring(0, 2);
					rowChar = seatName.charAt(2);
					
					colNum = Integer.parseInt(colString) - 1;
					rowNum = calculateRow(rowChar);
					
					if (checkIndexBound(rowNum, colNum) == 1) {
						rowColArray[0] = rowNum;
						rowColArray[1] = colNum;
						return rowColArray;
					} else {
						printInvalidSeatBound(seatName);
						printReserveFailed();
					}
						
					break;
				}
				default: {
					printReserveFailed();
					return rowColArray;
				}
			}
		} catch (NumberFormatException e) {
			System.out.printf("%s 숫자가 아닌 잘못된 좌석 이름입니다.\n", seatName);
			printReserveFailed();
			return rowColArray;
		}
		return rowColArray;
	}

	@Override
	public int reserveSeat(String seatName) {
		int[] rowColArray = parseString(seatName);
		int row = rowColArray[0];
		int col = rowColArray[1];
		
		if (row != -1 && col != -1) {
			if (checkReserveAlready(row, col) == 0) {
				updateSeat(row, col, 1);
				reservedCount++;
				System.out.printf("[예약 성공] %s\n", seatName);
				return 1;
			} else {
				System.out.printf("[예약 실패] %s: 이미 예약된 좌석입니다.\n", seatName);
				return 0;
			}
		}
		return 0;
	}

	@Override
	public int cancelSeat(String seatName) {
		int[] rowColArray = parseString(seatName);
		int row = rowColArray[0];
		int col = rowColArray[1];
		
		if (row != -1 && col != -1) {
			if (checkReserveAlready(row, col) == 1) {
				updateSeat(row, col, 0);
				reservedCount--;
				System.out.printf("[예약 취소 성공] %s\n", seatName);
				return 1;
			} else {
				System.out.printf("[예약 취소 실패] %s: 예약 되지 않은 좌석입니다.\n", seatName);
				return 0;
			}
		}
		return 0;
	}

	@Override
	public void displaySeat(String systemTitle) {
		
		System.out.printf("[%s 예약 시스템 예약 현황] 예약 좌석: %d/ 총 좌석: %d\n\n",
				systemTitle, 
				getReservedCount(),
				getRow() * getCol()
			);
		
		for (int i = 0; i < getRow(); i++) {
			for (int j = 0; j < getCol(); j++) {
				System.out.printf("[%2d%s] ", j + 1, seatsRowChar[i]);
			}
			System.out.println();
			
			for (int j = 0; j < getCol(); j++) {
				if (getSeatValue(i, j) == 0) {
					System.out.printf("   O  ");
				} else {
					System.out.printf("   X  ");
				}
			}
			System.out.println();
			
			if (getRow() / 2 - 1 == i) {
				System.out.println("-----------------------------------------------------------");
				System.out.printf("%3s%25s%25s\n", "앞", "통로", "뒤");
				System.out.println("-----------------------------------------------------------");
			}
		}

	}
	
	public void enterSystem() {
		int options;
		String seatName;
		
		while(true) {
			System.out.println("-------------------------");
			System.out.printf("%s 예약 시스템\n", title);
			System.out.println("1. 좌석 예약");
			System.out.println("2. 예약 취소");
			System.out.println("3. 예약 현황 확인");
			System.out.println("4. 메인 메뉴로 돌아가기");
			System.out.println("-------------------------");
			
			System.out.print("번호를 입력해주세요: ");
			
			try {
				options = scanner.nextInt();
				scanner.nextLine();
				
				if (options == 4) {
					System.out.println("항공사 예약 시스템을 종료하고 메인 메뉴로 돌아갑니다.");
					return;
				}
				
				switch(options) {
					case 1: 
						System.out.print("예약할 좌석 이름을 입력하세요: ");
						seatName = scanner.nextLine();
						if (reserveSeat(seatName) == 1) {
							displaySeat(title);
						}
						
						break;
					case 2: 
						System.out.print("취소할 좌석 이름을 입력하세요: ");
						seatName = scanner.nextLine();
						if (cancelSeat(seatName) == 1) {
							displaySeat(title);
						}
						break;
					case 3: 
						displaySeat(title);
						break;
					default:
						System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (1~4)");
						break;
				}
			} catch (InputMismatchException e) {
				scanner.nextLine();
				System.out.println("잘못된 메뉴 선택입니다. 숫자를 다시 입력해주세요 (1~4)");
			}
		}
	}

}
