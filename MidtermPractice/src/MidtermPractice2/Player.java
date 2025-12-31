package MidtermPractice2;

public class Player {
	private int sum;
	private String name;
	
	public Player(String name) {
		this.name = name;
		this.sum = 0;
	}
	
	public int getSum() {
		return sum;
	}
	
	public String getName() {
		return name;
	}
	
	public void addSum(int sum) {
		this.sum += sum;
	}
	
	public void subSum(int sum) {
		this.sum -= sum;
	}
	
}
