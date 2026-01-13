package p2;

public class Person extends Thread {
	private static final int LIFE_TIME = 20;
	ReservationSeats airplaneSeats;
	ReservationSeats ktxSeats;
	ReserveOrCancel roc;
	private int lifeTime;
	private int success;

	
	public Person(String name, Airplane airplaneSeats, KTX ktxSeats, ReserveOrCancel roc) {
		super(name);
		this.airplaneSeats = airplaneSeats;
		this.ktxSeats = ktxSeats;
		this.roc = roc;
		this.lifeTime = LIFE_TIME;
		this.success = 0;
	}

	@Override
	public void run() {
		while(true) {
			if (lifeTime == 0) {
				System.out.printf("%s is done. lifeTime left %d\n", getName(), lifeTime);
				break;
			}
			
			int randNum = (int) (Math.random() * 4);
			int result = -1;
			
			switch(randNum) {
				case 0:			
					result = roc.reserveOrCancel(
							airplaneSeats, 
							generateSeatName(airplaneSeats), 
							this, 
							0);
					break;
				case 1:
					result = roc.reserveOrCancel(
							ktxSeats, 
							generateSeatName(ktxSeats), 
							this, 
							0);
					break;
				case 2:
					result = roc.reserveOrCancel(
							airplaneSeats, 
							generateSeatName(airplaneSeats), 
							this, 
							1);
					break;
				case 3:
					result = roc.reserveOrCancel(
							ktxSeats, 
							generateSeatName(ktxSeats), 
							this, 
							1);
					break;
				}
			
			if (result == 1) 
				success++;
			else if (result == 0)
				lifeTime--;
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public String generateSeatName(ReservationSeats seats) {
		int colNum, rowNum;
		
		if (seats instanceof Airplane) {
			colNum = (int) (Math.random() * airplaneSeats.getCol()) + 1;
			rowNum = (int) (Math.random() * airplaneSeats.getRow()) + 'A';
		} else {
			// ktx
			colNum = (int) (Math.random() * ktxSeats.getCol()) + 1;
			rowNum = (int) (Math.random() * ktxSeats.getRow()) + 'A';
		}

		char rowChar = (char) rowNum;
		
		String seatName = "" + colNum + rowChar;
		
		return seatName;
	}
	
	public void decreaseLifeTime() {
		lifeTime--;
	}
	
	public void increaseSuccess() {
		success++;
	}
	
	public int getLifeTime() {
		return lifeTime;
	}
	
	public int getSuccess() {
		return success;
	}
}
