package p2;

public class ReservationSeats implements ReservationInterface {
	private static final int MAX_ROW = 10;
	private static final int MAX_COL = 50;
	private int row;
	private int col;
	private int totalSeatsNum;
	private int occupiedSeats;
	private String name;
	public String[][] seats = new String[MAX_ROW][MAX_COL];

	
	public ReservationSeats(int row, int col, String name) {
		this.row = row;
		this.col = col;
		this.name = name;
		this.occupiedSeats = 0;
		this.totalSeatsNum = row * col;
		makeSeats(this.row, this.col);
	}
	
	public int getCol() {
		return this.col;
	}

	public int getRow() {
		return this.row;
	}
	
	@Override
	public void makeSeats(int row, int col) {
		// TODO Auto-generated method stub
		for (int i = 0; i < this.row; i++) {
			for (int j = 0; j < this.col; j++) 
				seats[i][j] = "";
		}
	}

	@Override
	synchronized public int reserveSeat(String seatName, Person person) {
		int[] seatNum = parseString(seatName);
		int row = seatNum[0];
		int col = seatNum[1];
		
		if (occupiedSeats == totalSeatsNum) return -1;
		if (seatNum[0] == -1 || seatNum[1] == -1) return 0;
		
		String reserveSeat = seats[row][col];
		if (reserveSeat.equals("")) {
			seats[row][col] = person.getName();
			occupiedSeats++;
			System.out.printf("%s[%d][%d]: [예약] -> 예약 성공\n",
					person.getName(), row, col);
			displaySeat(name);
			return 1;
		} else if (reserveSeat.equals(person.getName())) 
			System.out.printf("%s[%d][%d]: [예약] -> 내가 이미 예약한 좌석입니다.\n", 
					person.getName(), row, col);
		 else 
			System.out.printf("%s[%d][%d]: [예약] -> 다른 사람이 이미 예약한 좌석입니다.\n", 
					person.getName(), row, col);
		
		displaySeat(name);
		return 0;
	}

	@Override
	synchronized public int cancelSeat(String seatName, Person person) {
		int[] seatNum = parseString(seatName);
		int row = seatNum[0];
		int col = seatNum[1];
		
		if (occupiedSeats == totalSeatsNum) return -1;
		if (row == -1 || col == -1) return 0;
	
		
		String reserveSeat = seats[row][col];
		if (reserveSeat.equals("")) {
			System.out.printf("%s[%d][%d]: [예약 취소] -> 예약하지 않은 좌석\n", 
					person.getName(), row, col);
			
		} else if (reserveSeat.equals(person.getName())) {
			seats[row][col] = "";
			occupiedSeats--;
			System.out.printf("%s[%d][%d]: [예약 취소] -> 예약 취소 성공\n", 
					person.getName(), row, col);
			displaySeat(name);
			return 1;
			
		} else 
			System.out.printf("%s[%d][%d]: [예약 취소] -> 다른 사람이 예약한 좌석입니다.\n", 
					person.getName(), row, col);
		
		
		displaySeat(name);
		return 0;
	}

	@Override
	public void displaySeat(String systemTitle) {
		System.out.printf("\n[%s 예약 시스템]\n", systemTitle);
		for (int i = 0; i < row; i++) {
			printLine();
			for (int j = 0; j < col; j++) 
				System.out.printf("|%3d%c ", j + 1, row + 'A' - (i + 1));
			System.out.println("|");
			
			
			printLine();
			for (int j = 0; j < col; j++) 
				System.out.printf("|%4s ", seats[i][j]);
			System.out.println("|");
		}
		
		printLine();
		System.out.printf("\n\n\n");
	}
	
	public void printLine() {
		for (int j = 0; j < col; j++) 
			System.out.print("------");
		System.out.println();
	}
	
	
	synchronized public int[] parseString(String seatName) {
		int seatNumberLen = seatName.length();
		int[] seatNum = {-1, -1};
		
		try {
			if (seatNumberLen == 2) {
				int number = Integer.parseInt(seatName.substring(0, 1)) - 1;
				char alphabet = seatName.charAt(1);
				int conversedAlpha = conversionAlpha(alphabet);

				if (checkIndexBound(conversedAlpha, number)) {
					seatNum[0] = conversedAlpha;
					seatNum[1] = number;
					return seatNum;
				} 
			} else if (seatNumberLen == 3) {
				int number = Integer.parseInt(seatName.substring(0, 2)) - 1;
				char alphabet = seatName.charAt(2);
				int conversedAlpha = conversionAlpha(alphabet);

				if (checkIndexBound(conversedAlpha, number)) {
					seatNum[0] = conversedAlpha;
					seatNum[1] = number;
					return seatNum;
				} 
			} else {
				System.out.println("잘못된 값");
				return seatNum;
			}
		} catch(NumberFormatException e) {
			e.printStackTrace();
		}
		return seatNum; 
	}
	
	public boolean checkIndexBound(int row, int col) {
		if (this.row > row && this.col > col) 
			return true;
		 else 
			return false;
		
	}
	
	public int conversionAlpha(char alphabet) {
		return this.row - (alphabet - 'A' + 1);
	}
	
	public int getOccupiedSeatsNum() {
		return occupiedSeats;
	}
	
	public int getTotalSeatsNum() {
		return totalSeatsNum;
	}
}
